package com.example.firebase

import android.content.Context
import com.example.R
import com.example.data.AchievementRecord
import com.example.data.CertificateRecord
import com.example.data.PlayerProfile
import com.example.data.QuestProgressRecord
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class FirestoreRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    fun observeUserProfile(userId: String): Flow<UserProfileDoc?> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch." }
        val path = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { snap ->
                    if (snap.exists()) {
                        snap.toObject(UserProfileDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    } else null
                }
                .catch { error ->
                    val fsErr = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsErr == null && error is CancellationException) throw error
                    val toLog = fsErr ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeQuests(userId: String): Flow<List<QuestProgressDoc>> = flow {
        val uid = requireUserId()
        check(uid == userId)
        val path = "users/$uid/quests"
        emitAll(
            db.collection("users").document(uid).collection("quests")
                .snapshots()
                .map { snap -> snap.toObjects(QuestProgressDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error ->
                    val fsErr = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsErr == null && error is CancellationException) throw error
                    val toLog = fsErr ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeAchievements(userId: String): Flow<List<AchievementDoc>> = flow {
        val uid = requireUserId()
        check(uid == userId)
        val path = "users/$uid/achievements"
        emitAll(
            db.collection("users").document(uid).collection("achievements")
                .snapshots()
                .map { snap -> snap.toObjects(AchievementDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error ->
                    val fsErr = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsErr == null && error is CancellationException) throw error
                    val toLog = fsErr ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeCertificates(userId: String): Flow<List<CertificateDoc>> = flow {
        val uid = requireUserId()
        check(uid == userId)
        val path = "users/$uid/certificates"
        emitAll(
            db.collection("users").document(uid).collection("certificates")
                .snapshots()
                .map { snap -> snap.toObjects(CertificateDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error ->
                    val fsErr = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsErr == null && error is CancellationException) throw error
                    val toLog = fsErr ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeLeaderboard(): Flow<List<LeaderboardEntryDoc>> = flow {
        val uid = requireUserId()
        val path = "leaderboard"
        emitAll(
            db.collection("leaderboard")
                .orderBy("xp", Query.Direction.DESCENDING)
                .limit(50)
                .snapshots()
                .map { snap -> snap.toObjects(LeaderboardEntryDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error ->
                    val fsErr = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsErr == null && error is CancellationException) throw error
                    val toLog = fsErr ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun syncLeaderboardEntry(userId: String, profile: PlayerProfile, isFounder: Boolean): Result<Unit> {
        val path = "leaderboard/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val cleanName = profile.displayName.trim().ifBlank { "Explorer" }.take(30)
            val docRef = db.collection("leaderboard").document(uid)
            val snap = docRef.get().await()
            val verifiedFounder = isFounder && (auth.currentUser?.isEmailVerified == true)
            if (!snap.exists()) {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "displayName" to cleanName,
                        "avatarId" to profile.avatarId,
                        "accentColorId" to profile.accentColorId,
                        "xp" to profile.xp.toLong(),
                        "level" to profile.level.toLong(),
                        "streakCount" to profile.streakCount.toLong(),
                        "founder" to verifiedFounder,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val existingXp = snap.getLong("xp") ?: 0L
                val safeXp = maxOf(existingXp, profile.xp.toLong()).coerceAtMost(existingXp + 5000L)
                docRef.update(
                    mapOf(
                        "displayName" to cleanName,
                        "avatarId" to profile.avatarId,
                        "accentColorId" to profile.accentColorId,
                        "xp" to safeXp,
                        "level" to profile.level.toLong(),
                        "streakCount" to profile.streakCount.toLong(),
                        "founder" to verifiedFounder,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun syncGuestOrEnsureProfile(userId: String, local: PlayerProfile): Result<PlayerProfile> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val docRef = db.collection("users").document(uid)
            val existingSnap = docRef.get().await()

            if (!existingSnap.exists()) {
                val cleanName = local.displayName.trim().ifBlank { "Explorer" }.take(30)
                val createPayload = mapOf(
                    "userId" to uid,
                    "displayName" to cleanName,
                    "avatarId" to local.avatarId,
                    "accentColorId" to local.accentColorId,
                    "learningGoal" to local.learningGoal.take(120),
                    "knowledgeLevel" to local.knowledgeLevel.take(80),
                    "interestArea" to local.interestArea.take(100),
                    "learningStyle" to local.learningStyle.take(100),
                    "onboardingCompleted" to local.onboardingCompleted,
                    "xp" to local.xp.toLong(),
                    "level" to local.level.toLong(),
                    "stardust" to local.stardust.toLong(),
                    "hearts" to local.hearts.coerceIn(0, 5).toLong(),
                    "unlockedUpToUnitIndex" to local.unlockedUpToUnitIndex.coerceIn(0, 11).toLong(),
                    "streakCount" to local.streakCount.toLong(),
                    "longestStreak" to local.longestStreak.toLong(),
                    "lastLearningDate" to local.lastLearningDate.take(20),
                    "lastDailyRewardDate" to local.lastDailyRewardDate.take(20),
                    "streakHistory" to local.streakHistory.takeLast(90),
                    "completedActivities" to local.completedActivities.distinct().take(2000),
                    "completedChapters" to local.completedChapters.distinct().take(300),
                    "completedUnits" to local.completedUnits.distinct().take(12),
                    "puzzlesSolved" to local.puzzlesSolved.toLong(),
                    "miniGamesWon" to local.miniGamesWon.toLong(),
                    "finalQuestCompleted" to local.finalQuestCompleted,
                    "graduated" to (local.graduated && local.completedUnits.distinct().size == 12 && local.finalQuestCompleted),
                    "creatorEraUnlocked" to (local.creatorEraUnlocked && local.graduated && local.completedUnits.distinct().size == 12 && local.finalQuestCompleted),
                    "soundEnabled" to local.soundEnabled,
                    "musicEnabled" to local.musicEnabled,
                    "reducedMotion" to local.reducedMotion,
                    "notificationsEnabled" to local.notificationsEnabled,
                    "languageCode" to local.languageCode.take(10),
                    "unlockedAccessories" to local.unlockedAccessories.distinct().take(30),
                    "equippedAccessory" to local.equippedAccessory.take(40),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(createPayload).await()

                // Migrate local quests, achievements, and certificates
                local.quests.values.forEach { q -> saveQuestProgress(uid, q) }
                local.unlockedAchievements.values.forEach { a -> saveAchievement(uid, a) }
                if (local.graduated && local.completedUnits.distinct().size == 12) {
                    local.certificates.forEach { c -> saveCertificate(uid, c) }
                }

                Result.success(local.copy(userId = uid))
            } else {
                val cloudDoc = existingSnap.toObject(
                    UserProfileDoc::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
                if (cloudDoc != null) {
                    val merged = mergeCloudWithLocal(cloudDoc, local)
                    if (merged != fromDoc(cloudDoc)) {
                        updateProfileFields(uid, merged)
                    }
                    Result.success(merged)
                } else {
                    Result.success(local.copy(userId = uid))
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun updateProfileFields(userId: String, profile: PlayerProfile): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val cleanName = profile.displayName.trim().ifBlank { "Explorer" }.take(30)
            val units = profile.completedUnits.distinct().take(12)
            val canGraduate = profile.graduated && units.size == 12 && profile.finalQuestCompleted
            val canCreator = profile.creatorEraUnlocked && canGraduate

            val payload = mapOf(
                "displayName" to cleanName,
                "avatarId" to profile.avatarId,
                "accentColorId" to profile.accentColorId,
                "learningGoal" to profile.learningGoal.take(120),
                "knowledgeLevel" to profile.knowledgeLevel.take(80),
                "interestArea" to profile.interestArea.take(100),
                "learningStyle" to profile.learningStyle.take(100),
                "onboardingCompleted" to profile.onboardingCompleted,
                "xp" to profile.xp.toLong(),
                "level" to profile.level.toLong(),
                "stardust" to profile.stardust.toLong(),
                "hearts" to profile.hearts.coerceIn(0, 5).toLong(),
                "unlockedUpToUnitIndex" to profile.unlockedUpToUnitIndex.coerceIn(0, 11).toLong(),
                "streakCount" to profile.streakCount.toLong(),
                "longestStreak" to profile.longestStreak.toLong(),
                "lastLearningDate" to profile.lastLearningDate.take(20),
                "lastDailyRewardDate" to profile.lastDailyRewardDate.take(20),
                "streakHistory" to profile.streakHistory.takeLast(90),
                "completedActivities" to profile.completedActivities.distinct().take(2000),
                "completedChapters" to profile.completedChapters.distinct().take(300),
                "completedUnits" to units,
                "puzzlesSolved" to profile.puzzlesSolved.toLong(),
                "miniGamesWon" to profile.miniGamesWon.toLong(),
                "finalQuestCompleted" to profile.finalQuestCompleted,
                "graduated" to canGraduate,
                "creatorEraUnlocked" to canCreator,
                "soundEnabled" to profile.soundEnabled,
                "musicEnabled" to profile.musicEnabled,
                "reducedMotion" to profile.reducedMotion,
                "notificationsEnabled" to profile.notificationsEnabled,
                "languageCode" to profile.languageCode.take(10),
                "unlockedAccessories" to profile.unlockedAccessories.distinct().take(30),
                "equippedAccessory" to profile.equippedAccessory.take(40),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            db.collection("users").document(uid).update(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun saveQuestProgress(userId: String, quest: QuestProgressRecord): Result<Unit> {
        val path = "users/$userId/quests/${quest.questId}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            require(quest.questId.isNotBlank())
            val docRef = db.collection("users").document(uid).collection("quests").document(quest.questId)
            val snap = docRef.get().await()
            if (!snap.exists()) {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "questId" to quest.questId,
                        "questType" to quest.questType,
                        "progress" to quest.progress.toLong(),
                        "target" to quest.target.coerceAtLeast(1).toLong(),
                        "rewardXp" to quest.rewardXp.toLong(),
                        "rewardStardust" to quest.rewardStardust.toLong(),
                        "claimed" to quest.claimed,
                        "periodKey" to quest.periodKey.ifBlank { "default" },
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val existingClaimed = snap.getBoolean("claimed") ?: false
                docRef.update(
                    mapOf(
                        "questType" to quest.questType,
                        "progress" to quest.progress.toLong(),
                        "target" to quest.target.coerceAtLeast(1).toLong(),
                        "rewardXp" to quest.rewardXp.toLong(),
                        "rewardStardust" to quest.rewardStardust.toLong(),
                        "claimed" to (existingClaimed || quest.claimed),
                        "periodKey" to quest.periodKey.ifBlank { "default" },
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun saveAchievement(userId: String, achievement: AchievementRecord): Result<Unit> {
        val path = "users/$userId/achievements/${achievement.achievementId}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val docRef = db.collection("users").document(uid).collection("achievements").document(achievement.achievementId)
            val snap = docRef.get().await()
            if (!snap.exists()) {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "achievementId" to achievement.achievementId,
                        "unlockedDateKey" to achievement.unlockedDateKey.ifBlank { "2026-11-28" },
                        "claimed" to achievement.claimed,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else if (achievement.claimed && snap.getBoolean("claimed") != true) {
                docRef.update(
                    mapOf(
                        "claimed" to true,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun saveCertificate(userId: String, cert: CertificateRecord): Result<Unit> {
        val path = "users/$userId/certificates/${cert.certificateId}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val docRef = db.collection("users").document(uid).collection("certificates").document(cert.certificateId)
            val snap = docRef.get().await()
            if (!snap.exists()) {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "certificateNumber" to cert.certificateNumber,
                        "studentName" to cert.studentName.trim().ifBlank { "Explorer" }.take(50),
                        "courseTitle" to "Artificial Intelligence Learning Adventure",
                        "achievementTitle" to "AI Explorer — Journey Completed",
                        "completionDateDisplay" to cert.completionDateDisplay,
                        "verificationCode" to cert.verificationCode,
                        "verified" to true,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun deleteAllUserData(userId: String): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val userDoc = db.collection("users").document(uid)
            listOf("quests", "achievements", "certificates").forEach { sub ->
                val docs = userDoc.collection(sub).get().await()
                docs.documents.forEach { it.reference.delete().await() }
            }
            userDoc.delete().await()
            runCatching { db.collection("leaderboard").document(uid).delete().await() }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    fun fromDoc(doc: UserProfileDoc): PlayerProfile = PlayerProfile(
        userId = doc.userId,
        displayName = doc.displayName,
        avatarId = doc.avatarId,
        accentColorId = doc.accentColorId,
        learningGoal = doc.learningGoal,
        knowledgeLevel = doc.knowledgeLevel,
        interestArea = doc.interestArea,
        learningStyle = doc.learningStyle,
        onboardingCompleted = doc.onboardingCompleted,
        xp = doc.xp.toInt(),
        level = doc.level.toInt(),
        stardust = doc.stardust.toInt(),
        hearts = doc.hearts.toInt().coerceIn(0, 5),
        unlockedUpToUnitIndex = doc.unlockedUpToUnitIndex.toInt().coerceIn(0, 11),
        streakCount = doc.streakCount.toInt(),
        longestStreak = doc.longestStreak.toInt(),
        lastLearningDate = doc.lastLearningDate,
        lastDailyRewardDate = doc.lastDailyRewardDate,
        streakHistory = doc.streakHistory,
        completedActivities = doc.completedActivities,
        completedChapters = doc.completedChapters,
        completedUnits = doc.completedUnits,
        puzzlesSolved = doc.puzzlesSolved.toInt(),
        miniGamesWon = doc.miniGamesWon.toInt(),
        finalQuestCompleted = doc.finalQuestCompleted,
        graduated = doc.graduated,
        creatorEraUnlocked = doc.creatorEraUnlocked,
        soundEnabled = doc.soundEnabled,
        musicEnabled = doc.musicEnabled,
        reducedMotion = doc.reducedMotion,
        notificationsEnabled = doc.notificationsEnabled,
        languageCode = doc.languageCode,
        unlockedAccessories = doc.unlockedAccessories.ifEmpty { listOf("starter_visor") },
        equippedAccessory = doc.equippedAccessory.ifBlank { "starter_visor" }
    )

    private fun mergeCloudWithLocal(cloud: UserProfileDoc, local: PlayerProfile): PlayerProfile {
        val base = fromDoc(cloud)
        if (local.userId.isNotBlank() && local.userId != cloud.userId) {
            return base
        }
        val mergedActivities = (base.completedActivities + local.completedActivities).distinct().take(2000)
        val mergedChapters = (base.completedChapters + local.completedChapters).distinct().take(300)
        val mergedUnits = (base.completedUnits + local.completedUnits).distinct().take(12)
        val mergedAccessories = (base.unlockedAccessories + local.unlockedAccessories).distinct().take(30)
        val finalDone = base.finalQuestCompleted || local.finalQuestCompleted
        val graduated = (base.graduated || local.graduated) && mergedUnits.size == 12 && finalDone

        return base.copy(
            onboardingCompleted = base.onboardingCompleted || local.onboardingCompleted,
            displayName = if (base.onboardingCompleted) base.displayName else local.displayName.ifBlank { base.displayName },
            xp = maxOf(base.xp, local.xp),
            level = maxOf(base.level, local.level),
            stardust = maxOf(base.stardust, local.stardust),
            hearts = local.hearts.coerceIn(0, 5).let { if (base.xp >= local.xp) base.hearts else it },
            unlockedUpToUnitIndex = maxOf(base.unlockedUpToUnitIndex, local.unlockedUpToUnitIndex),
            streakCount = maxOf(base.streakCount, local.streakCount),
            longestStreak = maxOf(base.longestStreak, local.longestStreak),
            completedActivities = mergedActivities,
            completedChapters = mergedChapters,
            completedUnits = mergedUnits,
            puzzlesSolved = maxOf(base.puzzlesSolved, local.puzzlesSolved),
            miniGamesWon = maxOf(base.miniGamesWon, local.miniGamesWon),
            finalQuestCompleted = finalDone,
            graduated = graduated,
            creatorEraUnlocked = (base.creatorEraUnlocked || local.creatorEraUnlocked) && graduated,
            unlockedAccessories = mergedAccessories
        )
    }
}
