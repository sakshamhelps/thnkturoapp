package com.example.viewmodel

import android.content.Context
import android.util.Log
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.R
import com.example.data.AchievementRecord
import com.example.data.CertificateRecord
import com.example.data.CurriculumData
import com.example.data.DateUtils
import com.example.data.FounderRegistry
import com.example.data.LevelUtils
import com.example.data.LocalPlayerStore
import com.example.data.PlayerProfile
import com.example.data.QuestMetric
import com.example.data.QuestProgressRecord
import com.example.data.QuestsAndRewardsCatalog
import com.example.firebase.FirestoreRepository
import com.example.firebase.LeaderboardEntryDoc
import com.example.firebase.authStateFlow
import com.example.firebase.signOutFromGoogle
import com.example.utils.SoundFxManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import java.util.UUID

sealed interface SyncBannerState {
    data object SignedOut : SyncBannerState
    data object Syncing : SyncBannerState
    data class CloudSynced(val email: String?) : SyncBannerState
    data class SyncError(val message: String) : SyncBannerState
}

data class RewardCelebrationEvent(
    val title: String,
    val xpGained: Int,
    val stardustGained: Int,
    val leveledUpTo: Int? = null
)

class ThinkTuroViewModel(
    private val localStore: LocalPlayerStore,
    private val firestoreRepo: FirestoreRepository,
    private val auth: FirebaseAuth = Firebase.auth
) : ViewModel() {

    private val _player = MutableStateFlow(PlayerProfile())
    val player: StateFlow<PlayerProfile> = _player.asStateFlow()

    private val _isLoaded = MutableStateFlow(false)
    val isLoaded: StateFlow<Boolean> = _isLoaded.asStateFlow()

    private val _firebaseUser = MutableStateFlow<FirebaseUser?>(auth.currentUser)
    val firebaseUser: StateFlow<FirebaseUser?> = _firebaseUser.asStateFlow()

    private val _syncState = MutableStateFlow<SyncBannerState>(SyncBannerState.SignedOut)
    val syncState: StateFlow<SyncBannerState> = _syncState.asStateFlow()

    private val _leaderboard = MutableStateFlow<List<LeaderboardEntryDoc>>(emptyList())
    val leaderboard: StateFlow<List<LeaderboardEntryDoc>> = _leaderboard.asStateFlow()

    private val _celebrationEvent = MutableStateFlow<RewardCelebrationEvent?>(null)
    val celebrationEvent: StateFlow<RewardCelebrationEvent?> = _celebrationEvent.asStateFlow()

    private val _uiNotice = MutableStateFlow<String?>(null)
    val uiNotice: StateFlow<String?> = _uiNotice.asStateFlow()

    private var cloudListenersJob: Job? = null

    init {
        viewModelScope.launch {
            val initial = localStore.getSnapshot()
            val curUser = auth.currentUser
            if (curUser != null && initial.userId == curUser.uid) {
                _player.value = refreshDailyWeeklyQuests(initial)
            } else {
                _player.value = PlayerProfile()
            }
            _isLoaded.value = true
        }

        viewModelScope.launch {
            auth.authStateFlow().collect { user ->
                _firebaseUser.value = user
                if (user == null) {
                    cloudListenersJob?.cancel()
                    cloudListenersJob = null
                    _leaderboard.value = emptyList()
                    _player.value = PlayerProfile()
                    _syncState.value = SyncBannerState.SignedOut
                } else {
                    startCloudSync(user)
                }
            }
        }
    }

    private fun startCloudSync(user: FirebaseUser) {
        cloudListenersJob?.cancel()
        val uid = user.uid
        val isFounder = FounderRegistry.isFounderEmail(user.email)
        cloudListenersJob = viewModelScope.launch {
            _syncState.value = SyncBannerState.Syncing
            val localSnap = localStore.getSnapshot().let { snap ->
                if (snap.userId == uid) snap else PlayerProfile(
                    userId = uid,
                    displayName = user.displayName?.trim()?.ifBlank { "Explorer" }?.take(30) ?: "Explorer"
                )
            }

            val syncResult = firestoreRepo.syncGuestOrEnsureProfile(uid, localSnap)
            syncResult.onFailure { err ->
                _syncState.value = SyncBannerState.SyncError(err.localizedMessage ?: "Cloud sync issue")
            }.onSuccess { merged ->
                val refreshed = refreshDailyWeeklyQuests(merged.copy(userId = uid))
                _player.value = refreshed
                localStore.saveProfile(refreshed)
                firestoreRepo.syncLeaderboardEntry(uid, refreshed, isFounder)
                _syncState.value = SyncBannerState.CloudSynced(user.email)
            }

            launch {
                firestoreRepo.observeUserProfile(uid)
                    .catch { error ->
                        val fsErr = generateSequence(error) { it.cause }
                            .filterIsInstance<FirebaseFirestoreException>()
                            .firstOrNull()
                        if (fsErr == null && error is CancellationException) throw error
                        Log.w("ThinkTuroVM", "Profile listener notice", fsErr ?: error)
                    }
                    .collect { doc ->
                        if (doc != null) {
                            val current = _player.value
                            val updated = firestoreRepo.fromDoc(doc).copy(
                                quests = current.quests,
                                unlockedAchievements = current.unlockedAchievements,
                                certificates = current.certificates
                            )
                            val refreshed = refreshDailyWeeklyQuests(updated)
                            _player.value = refreshed
                            localStore.saveProfile(refreshed)
                            _syncState.value = SyncBannerState.CloudSynced(user.email)
                        }
                    }
            }

            launch {
                firestoreRepo.observeQuests(uid)
                    .catch { error ->
                        val fsErr = generateSequence(error) { it.cause }
                            .filterIsInstance<FirebaseFirestoreException>()
                            .firstOrNull()
                        if (fsErr == null && error is CancellationException) throw error
                    }
                    .collect { list ->
                        val map = list.associate { q ->
                            q.questId to QuestProgressRecord(
                                questId = q.questId,
                                questType = q.questType,
                                progress = q.progress.toInt(),
                                target = q.target.toInt(),
                                rewardXp = 0,
                                rewardStardust = q.rewardStardust.toInt(),
                                claimed = q.claimed,
                                periodKey = q.periodKey
                            )
                        }
                        if (map.isNotEmpty()) {
                            val updated = _player.value.copy(quests = _player.value.quests + map)
                            _player.value = updated
                            localStore.saveProfile(updated)
                        }
                    }
            }

            launch {
                firestoreRepo.observeAchievements(uid)
                    .catch { error ->
                        val fsErr = generateSequence(error) { it.cause }
                            .filterIsInstance<FirebaseFirestoreException>()
                            .firstOrNull()
                        if (fsErr == null && error is CancellationException) throw error
                    }
                    .collect { list ->
                        val map = list.associate { a ->
                            a.achievementId to AchievementRecord(
                                achievementId = a.achievementId,
                                unlockedDateKey = a.unlockedDateKey,
                                claimed = a.claimed
                            )
                        }
                        if (map.isNotEmpty()) {
                            val updated = _player.value.copy(
                                unlockedAchievements = _player.value.unlockedAchievements + map
                            )
                            _player.value = updated
                            localStore.saveProfile(updated)
                        }
                    }
            }

            launch {
                firestoreRepo.observeCertificates(uid)
                    .catch { error ->
                        val fsErr = generateSequence(error) { it.cause }
                            .filterIsInstance<FirebaseFirestoreException>()
                            .firstOrNull()
                        if (fsErr == null && error is CancellationException) throw error
                    }
                    .collect { list ->
                        if (list.isNotEmpty()) {
                            val certs = list.map { c ->
                                CertificateRecord(
                                    certificateId = c.id.ifBlank { c.certificateNumber },
                                    certificateNumber = c.certificateNumber,
                                    studentName = c.studentName,
                                    courseTitle = c.courseTitle,
                                    achievementTitle = c.achievementTitle,
                                    completionDateDisplay = c.completionDateDisplay,
                                    verificationCode = c.verificationCode,
                                    verified = c.verified
                                )
                            }
                            val updated = _player.value.copy(certificates = certs)
                            _player.value = updated
                            localStore.saveProfile(updated)
                        }
                    }
            }

            launch {
                firestoreRepo.observeLeaderboard()
                    .catch { error ->
                        val fsErr = generateSequence(error) { it.cause }
                            .filterIsInstance<FirebaseFirestoreException>()
                            .firstOrNull()
                        if (fsErr == null && error is CancellationException) throw error
                        Log.w("ThinkTuroVM", "Leaderboard listener notice", fsErr ?: error)
                    }
                    .collect { entries ->
                        _leaderboard.value = entries
                    }
            }
        }
    }

    fun dismissCelebration() {
        _celebrationEvent.value = null
    }

    fun clearNotice() {
        _uiNotice.value = null
    }

    fun showNotice(message: String) {
        _uiNotice.value = message
    }

    fun completeOnboarding(
        displayName: String,
        learningGoal: String,
        knowledgeLevel: String,
        interestArea: String,
        learningStyle: String,
        avatarId: String,
        accentColorId: String
    ) {
        val cleanName = displayName.trim().ifBlank { "Explorer" }.take(30)
        val current = _player.value
        val uid = auth.currentUser?.uid ?: current.userId
        val updated = current.copy(
            userId = uid,
            displayName = cleanName,
            learningGoal = learningGoal,
            knowledgeLevel = knowledgeLevel,
            interestArea = interestArea,
            learningStyle = learningStyle,
            avatarId = avatarId,
            accentColorId = accentColorId,
            onboardingCompleted = true,
            stardust = if (current.onboardingCompleted) current.stardust else current.stardust + 40
        )
        SoundFxManager.playLevelUp(updated.soundEnabled)
        persistProfile(updated)
    }

    fun jumpToUnit(unitIndex: Int) {
        val target = unitIndex.coerceIn(0, CurriculumData.units.lastIndex)
        val current = _player.value
        val nextUnlocked = maxOf(current.unlockedUpToUnitIndex, target)
        if (nextUnlocked != current.unlockedUpToUnitIndex) {
            val updated = current.copy(unlockedUpToUnitIndex = nextUnlocked)
            SoundFxManager.playTap(updated.soundEnabled)
            persistProfile(updated)
        }
        val unitTitle = CurriculumData.units.getOrNull(target)?.title ?: "Unit ${target + 1}"
        _uiNotice.value = "Jumped to Unit ${target + 1}: $unitTitle!"
    }

    fun claimDailyReward() {
        val today = DateUtils.todayKey()
        val current = _player.value
        if (current.lastDailyRewardDate == today) {
            _uiNotice.value = "You already collected today's cosmic gem chest!"
            return
        }
        val bonusStardust = 25
        val updated = current.copy(
            lastDailyRewardDate = today,
            stardust = current.stardust + bonusStardust
        )
        SoundFxManager.playLevelUp(updated.soundEnabled)
        _celebrationEvent.value = RewardCelebrationEvent(
            title = "Daily Gem Chest!",
            xpGained = 0,
            stardustGained = bonusStardust,
            leveledUpTo = null
        )
        persistProfile(evaluateAchievementsAndQuests(updated))
    }

    fun recordActivityCompletion(
        activityId: String,
        xpEarned: Int,
        wasPuzzle: Boolean,
        wasMiniGame: Boolean
    ) {
        val current = _player.value
        val alreadyCompleted = current.completedActivities.contains(activityId)
        val effectiveXp = if (alreadyCompleted) 0 else xpEarned.coerceAtLeast(0)

        val today = DateUtils.todayKey()
        val yesterday = DateUtils.yesterdayKey()
        val newStreak = when {
            current.lastLearningDate == today -> maxOf(1, current.streakCount)
            current.lastLearningDate == yesterday -> current.streakCount + 1
            else -> 1
        }
        val newLongest = maxOf(current.longestStreak, newStreak)
        val newHistory = (current.streakHistory + today).distinct().takeLast(90)

        val newActivities = (current.completedActivities + activityId).distinct().take(2000)
        val newPuzzles = if (!alreadyCompleted && wasPuzzle) current.puzzlesSolved + 1 else current.puzzlesSolved
        val newMiniGames = if (!alreadyCompleted && wasMiniGame) current.miniGamesWon + 1 else current.miniGamesWon

        val newXp = current.xp + effectiveXp
        val newLevel = LevelUtils.levelForXp(newXp)

        val updated = current.copy(
            xp = newXp,
            level = newLevel,
            streakCount = newStreak,
            longestStreak = newLongest,
            lastLearningDate = today,
            streakHistory = newHistory,
            completedActivities = newActivities,
            puzzlesSolved = newPuzzles,
            miniGamesWon = newMiniGames
        )

        if (effectiveXp > 0) {
            SoundFxManager.playSuccess(updated.soundEnabled)
        }
        val evaluated = evaluateAchievementsAndQuests(
            updated,
            deltaActivities = if (alreadyCompleted) 0 else 1,
            deltaPuzzles = if (!alreadyCompleted && wasPuzzle) 1 else 0
        )
        persistProfile(evaluated)
    }

    fun completeChapter(chapterId: String) {
        val chapter = CurriculumData.findChapter(chapterId) ?: return
        val current = _player.value
        val alreadyDone = current.completedChapters.contains(chapterId)
        val dustGain = if (alreadyDone) 0 else chapter.stardustReward

        val newChapters = (current.completedChapters + chapterId).distinct().take(300)
        val unit = CurriculumData.findUnit(chapter.unitId)
        val unitFinished = unit != null && unit.chapters.all { newChapters.contains(it.id) }
        val newUnits = if (unitFinished && unit != null) {
            (current.completedUnits + unit.id).distinct().take(CurriculumData.units.size.coerceAtLeast(12))
        } else {
            current.completedUnits
        }

        val updated = current.copy(
            stardust = current.stardust + dustGain,
            completedChapters = newChapters,
            completedUnits = newUnits
        )
        if (!alreadyDone) {
            SoundFxManager.playLevelUp(updated.soundEnabled)
            _celebrationEvent.value = RewardCelebrationEvent(
                title = "${chapter.title} Cleared!",
                xpGained = 0,
                stardustGained = dustGain,
                leveledUpTo = null
            )
        }
        val evaluated = evaluateAchievementsAndQuests(
            updated,
            deltaChapters = if (alreadyDone) 0 else 1
        )
        persistProfile(evaluated)
    }

    fun completeFinalQuestAndGraduate(): CertificateRecord? {
        val current = _player.value
        if (!CurriculumData.canStartFinalQuest(current.completedUnits)) {
            _uiNotice.value = "Complete all ${CurriculumData.units.size} Units first to unlock Graduation!"
            return null
        }

        val dustGain = if (current.finalQuestCompleted) 0 else 200
        val existingCert = current.certificates.firstOrNull()
        val cert = existingCert ?: CertificateRecord(
            certificateId = "cert_thinkturo_main",
            certificateNumber = "TT-2026-" + UUID.randomUUID().toString().take(6).uppercase(),
            studentName = current.displayName,
            courseTitle = "Artificial Intelligence Learning Adventure",
            achievementTitle = "AI Explorer — Journey Completed",
            completionDateDisplay = DateUtils.displayDateToday(),
            verificationCode = "BYREX-" + UUID.randomUUID().toString().take(8).uppercase(),
            verified = true
        )

        val updated = current.copy(
            stardust = current.stardust + dustGain,
            finalQuestCompleted = true,
            graduated = true,
            creatorEraUnlocked = true,
            certificates = (current.certificates + cert).distinctBy { it.certificateId }
        )

        SoundFxManager.playLevelUp(updated.soundEnabled)
        val evaluated = evaluateAchievementsAndQuests(updated)
        persistProfile(evaluated)

        val uid = auth.currentUser?.uid
        if (!uid.isNullOrBlank()) {
            viewModelScope.launch {
                firestoreRepo.saveCertificate(uid, cert)
            }
        }
        return cert
    }

    fun claimQuestReward(questId: String) {
        val current = _player.value
        val record = current.quests[questId] ?: return
        if (record.claimed || record.progress < record.target) return

        val claimedRecord = record.copy(claimed = true, rewardXp = 0)
        val updated = current.copy(
            stardust = current.stardust + record.rewardStardust,
            quests = current.quests + (questId to claimedRecord)
        )
        SoundFxManager.playLevelUp(updated.soundEnabled)
        _celebrationEvent.value = RewardCelebrationEvent(
            title = "Quest Reward Claimed!",
            xpGained = 0,
            stardustGained = record.rewardStardust,
            leveledUpTo = null
        )
        persistProfile(updated)

        val uid = auth.currentUser?.uid
        if (!uid.isNullOrBlank()) {
            viewModelScope.launch {
                firestoreRepo.saveQuestProgress(uid, claimedRecord)
            }
        }
    }

    fun unlockOrEquipAccessory(accessoryId: String) {
        val def = QuestsAndRewardsCatalog.accessories.find { it.id == accessoryId } ?: return
        val current = _player.value
        if (current.unlockedAccessories.contains(accessoryId)) {
            val updated = current.copy(equippedAccessory = accessoryId)
            SoundFxManager.playTap(updated.soundEnabled)
            persistProfile(updated)
        } else {
            if (current.stardust < def.stardustCost) {
                _uiNotice.value = "Need ${def.stardustCost} Gems to unlock ${def.name}!"
                return
            }
            val updated = current.copy(
                stardust = current.stardust - def.stardustCost,
                unlockedAccessories = (current.unlockedAccessories + accessoryId).distinct(),
                equippedAccessory = accessoryId
            )
            SoundFxManager.playLevelUp(updated.soundEnabled)
            _uiNotice.value = "Unlocked and equipped ${def.name}!"
            persistProfile(updated)
        }
    }

    fun loseHeart() {
        val current = _player.value
        if (current.hearts <= 0) return
        val updated = current.copy(hearts = (current.hearts - 1).coerceAtLeast(0))
        persistProfile(updated)
    }

    fun refillHeartsWithStardust(): Boolean {
        val current = _player.value
        if (current.hearts >= 5) {
            _uiNotice.value = "Your hearts are already full!"
            return true
        }
        val cost = 20
        if (current.stardust < cost) {
            _uiNotice.value = "Need $cost Gems to refill hearts—try a Practice MCQ drill!"
            return false
        }
        val updated = current.copy(
            hearts = 5,
            stardust = current.stardust - cost
        )
        SoundFxManager.playLevelUp(updated.soundEnabled)
        _uiNotice.value = "Hearts refilled to 5/5!"
        persistProfile(updated)
        return true
    }

    fun recordPracticeMcqWin(restoreHeart: Boolean) {
        val current = _player.value
        val newHearts = if (restoreHeart) (current.hearts + 1).coerceAtMost(5) else current.hearts
        val questionXp = 10
        val newXp = current.xp + questionXp
        val newLevel = LevelUtils.levelForXp(newXp)
        val today = DateUtils.todayKey()
        val yesterday = DateUtils.yesterdayKey()
        val newStreak = when {
            current.lastLearningDate == today -> maxOf(1, current.streakCount)
            current.lastLearningDate == yesterday -> current.streakCount + 1
            else -> 1
        }
        val updated = current.copy(
            hearts = newHearts,
            xp = newXp,
            level = newLevel,
            puzzlesSolved = current.puzzlesSolved + 1,
            streakCount = newStreak,
            longestStreak = maxOf(current.longestStreak, newStreak),
            lastLearningDate = today,
            streakHistory = (current.streakHistory + today).distinct().takeLast(90),
            stardust = current.stardust + 5
        )
        SoundFxManager.playLevelUp(updated.soundEnabled)
        _celebrationEvent.value = RewardCelebrationEvent(
            title = if (restoreHeart) "Practice MCQ Solved! +1 ❤️" else "Concept MCQ Solved!",
            xpGained = questionXp,
            stardustGained = 5,
            leveledUpTo = if (newLevel > current.level) newLevel else null
        )
        persistProfile(evaluateAchievementsAndQuests(updated, deltaActivities = 1, deltaPuzzles = 1))
    }

    fun updateIdentity(displayName: String, avatarId: String, accentColorId: String) {
        val clean = displayName.trim().ifBlank { "Explorer" }.take(30)
        val updated = _player.value.copy(
            displayName = clean,
            avatarId = avatarId,
            accentColorId = accentColorId
        )
        SoundFxManager.playTap(updated.soundEnabled)
        persistProfile(updated)
    }

    fun updateSettings(
        soundEnabled: Boolean? = null,
        musicEnabled: Boolean? = null,
        reducedMotion: Boolean? = null,
        notificationsEnabled: Boolean? = null,
        languageCode: String? = null
    ) {
        val cur = _player.value
        val updated = cur.copy(
            soundEnabled = soundEnabled ?: cur.soundEnabled,
            musicEnabled = musicEnabled ?: cur.musicEnabled,
            reducedMotion = reducedMotion ?: cur.reducedMotion,
            notificationsEnabled = notificationsEnabled ?: cur.notificationsEnabled,
            languageCode = languageCode ?: cur.languageCode
        )
        persistProfile(updated)
    }

    fun signOut(credentialManager: CredentialManager, onComplete: () -> Unit) {
        viewModelScope.launch {
            withContext(NonCancellable) {
                cloudListenersJob?.cancel()
                cloudListenersJob = null
                localStore.clearAll()
            }
            _leaderboard.value = emptyList()
            _player.value = PlayerProfile()
            _syncState.value = SyncBannerState.SignedOut
            signOutFromGoogle(credentialManager, viewModelScope) {
                _uiNotice.value = "Signed out of ThinkTuro."
                onComplete()
            }
        }
    }

    fun deleteAccountAndReset(onComplete: () -> Unit) {
        viewModelScope.launch {
            withContext(NonCancellable) {
                cloudListenersJob?.cancel()
                cloudListenersJob = null
                val user = auth.currentUser
                if (user != null) {
                    firestoreRepo.deleteAllUserData(user.uid)
                    try {
                        user.delete().await()
                    } catch (e: Exception) {
                        Log.w("ThinkTuroVM", "Firebase Auth user delete required recent login; signed out instead", e)
                        auth.signOut()
                    }
                }
                localStore.clearAll()
            }
            _leaderboard.value = emptyList()
            _player.value = PlayerProfile()
            _syncState.value = SyncBannerState.SignedOut
            _uiNotice.value = "Account and explorer data deleted."
            onComplete()
        }
    }

    private fun refreshDailyWeeklyQuests(profile: PlayerProfile): PlayerProfile {
        val today = DateUtils.todayKey()
        val week = DateUtils.currentWeekKey()
        val updatedMap = profile.quests.toMutableMap()

        QuestsAndRewardsCatalog.quests.forEach { def ->
            val period = when (def.questType) {
                "DAILY" -> today
                "WEEKLY" -> week
                else -> "permanent"
            }
            val existing = updatedMap[def.id]
            if (existing == null || (def.questType in listOf("DAILY", "WEEKLY") && existing.periodKey != period)) {
                val initialProgress = computeAbsoluteMetric(profile, def.metric).let {
                    if (def.questType in listOf("DAILY", "WEEKLY")) 0 else it.coerceAtMost(def.target)
                }
                updatedMap[def.id] = QuestProgressRecord(
                    questId = def.id,
                    questType = def.questType,
                    progress = initialProgress,
                    target = def.target,
                    rewardXp = 0,
                    rewardStardust = def.rewardStardust,
                    claimed = false,
                    periodKey = period
                )
            }
        }
        return profile.copy(quests = updatedMap)
    }

    private fun evaluateAchievementsAndQuests(
        profile: PlayerProfile,
        deltaActivities: Int = 0,
        deltaPuzzles: Int = 0,
        deltaChapters: Int = 0
    ): PlayerProfile {
        val today = DateUtils.todayKey()
        val week = DateUtils.currentWeekKey()
        val refreshed = refreshDailyWeeklyQuests(profile)
        val questsMap = refreshed.quests.toMutableMap()

        QuestsAndRewardsCatalog.quests.forEach { def ->
            val currentRec = questsMap[def.id] ?: return@forEach
            val newProgress = when (def.questType) {
                "DAILY", "WEEKLY" -> {
                    val delta = when (def.metric) {
                        QuestMetric.ACTIVITIES_TOTAL -> deltaActivities
                        QuestMetric.PUZZLES_TOTAL -> deltaPuzzles
                        QuestMetric.CHAPTERS_TOTAL -> deltaChapters
                        else -> 0
                    }
                    (currentRec.progress + delta).coerceAtMost(def.target)
                }
                else -> computeAbsoluteMetric(refreshed, def.metric).coerceAtMost(def.target)
            }
            val expectedPeriod = when (def.questType) {
                "DAILY" -> today
                "WEEKLY" -> week
                else -> "permanent"
            }
            questsMap[def.id] = currentRec.copy(progress = newProgress, periodKey = expectedPeriod, rewardXp = 0)
        }

        val achMap = refreshed.unlockedAchievements.toMutableMap()
        val accessories = refreshed.unlockedAccessories.toMutableList()
        var bonusDust = 0

        fun unlockIf(id: String, condition: Boolean) {
            if (condition && !achMap.containsKey(id)) {
                val def = QuestsAndRewardsCatalog.achievements.find { it.id == id } ?: return
                achMap[id] = AchievementRecord(id, today, claimed = true)
                bonusDust += def.rewardStardust
                def.unlockAccessoryId?.let { if (!accessories.contains(it)) accessories.add(it) }
                val uid = auth.currentUser?.uid
                if (!uid.isNullOrBlank()) {
                    viewModelScope.launch { firestoreRepo.saveAchievement(uid, achMap[id]!!) }
                }
            }
        }

        unlockIf("first_brainwave", refreshed.completedActivities.isNotEmpty() || refreshed.puzzlesSolved >= 1)
        unlockIf("puzzle_master", refreshed.puzzlesSolved >= 10)
        unlockIf("data_detective", refreshed.puzzlesSolved >= 5)
        unlockIf("three_day_spark", refreshed.streakCount >= 3)
        unlockIf("seven_day_explorer", refreshed.streakCount >= 7)
        unlockIf("fourteen_day_explorer", refreshed.streakCount >= 14)
        unlockIf("thirty_day_master", refreshed.streakCount >= 30)
        unlockIf("world_explorer", refreshed.completedUnits.isNotEmpty())
        unlockIf("neural_navigator", refreshed.completedUnits.contains("unit_4"))
        unlockIf("generative_genius", refreshed.completedUnits.contains("unit_5"))
        unlockIf("seven_worlds_conquered", refreshed.completedUnits.size >= 7)
        unlockIf("twelve_worlds_conquered", refreshed.completedUnits.size >= CurriculumData.units.size)
        unlockIf("ai_explorer_master", refreshed.graduated)

        val uid = auth.currentUser?.uid
        if (!uid.isNullOrBlank()) {
            viewModelScope.launch {
                questsMap.values.forEach { q ->
                    if (q != profile.quests[q.questId]) {
                        firestoreRepo.saveQuestProgress(uid, q)
                    }
                }
            }
        }

        return refreshed.copy(
            stardust = refreshed.stardust + bonusDust,
            quests = questsMap,
            unlockedAchievements = achMap,
            unlockedAccessories = accessories.distinct()
        )
    }

    private fun computeAbsoluteMetric(profile: PlayerProfile, metric: QuestMetric): Int = when (metric) {
        QuestMetric.ACTIVITIES_TOTAL -> profile.completedActivities.size
        QuestMetric.PUZZLES_TOTAL -> profile.puzzlesSolved
        QuestMetric.CHAPTERS_TOTAL -> profile.completedChapters.size
        QuestMetric.UNITS_TOTAL -> profile.completedUnits.size
        QuestMetric.STREAK_DAYS -> profile.streakCount
        QuestMetric.XP_TOTAL -> profile.xp
        QuestMetric.GRADUATION -> if (profile.graduated) 1 else 0
    }

    private fun persistProfile(updated: PlayerProfile) {
        _player.value = updated
        viewModelScope.launch {
            localStore.saveProfile(updated)
            val user = auth.currentUser
            if (user != null) {
                firestoreRepo.updateProfileFields(user.uid, updated)
                firestoreRepo.syncLeaderboardEntry(
                    userId = user.uid,
                    profile = updated,
                    isFounder = FounderRegistry.isFounderEmail(user.email)
                )
            }
        }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val appContext = context.applicationContext
                val db = FirebaseFirestore.getInstance(
                    appContext.getString(R.string.firestore_database_id)
                )
                ThinkTuroViewModel(
                    localStore = LocalPlayerStore(appContext),
                    firestoreRepo = FirestoreRepository(db)
                )
            }
        }
    }
}
