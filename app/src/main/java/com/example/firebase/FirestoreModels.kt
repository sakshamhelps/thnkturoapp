package com.example.firebase

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class UserProfileDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Explorer",
    val avatarId: String = "astro",
    val accentColorId: String = "cyan",
    val learningGoal: String = "",
    val knowledgeLevel: String = "",
    val interestArea: String = "",
    val learningStyle: String = "",
    val onboardingCompleted: Boolean = false,
    val xp: Long = 0L,
    val level: Long = 1L,
    val stardust: Long = 0L,
    val hearts: Long = 5L,
    val unlockedUpToUnitIndex: Long = 0L,
    val streakCount: Long = 0L,
    val longestStreak: Long = 0L,
    val lastLearningDate: String = "",
    val lastDailyRewardDate: String = "",
    val streakHistory: List<String> = emptyList(),
    val completedActivities: List<String> = emptyList(),
    val completedChapters: List<String> = emptyList(),
    val completedUnits: List<String> = emptyList(),
    val puzzlesSolved: Long = 0L,
    val miniGamesWon: Long = 0L,
    val finalQuestCompleted: Boolean = false,
    val graduated: Boolean = false,
    val creatorEraUnlocked: Boolean = false,
    val soundEnabled: Boolean = true,
    val musicEnabled: Boolean = true,
    val reducedMotion: Boolean = false,
    val notificationsEnabled: Boolean = true,
    val languageCode: String = "en",
    val unlockedAccessories: List<String> = listOf("starter_visor"),
    val equippedAccessory: String = "starter_visor",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class QuestProgressDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val questId: String = "",
    val questType: String = "DAILY",
    val progress: Long = 0L,
    val target: Long = 1L,
    val rewardXp: Long = 0L,
    val rewardStardust: Long = 0L,
    val claimed: Boolean = false,
    val periodKey: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AchievementDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val achievementId: String = "",
    val unlockedDateKey: String = "",
    val claimed: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CertificateDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val certificateNumber: String = "",
    val studentName: String = "",
    val courseTitle: String = "Artificial Intelligence Learning Adventure",
    val achievementTitle: String = "AI Explorer — Journey Completed",
    val completionDateDisplay: String = "",
    val verificationCode: String = "",
    val verified: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class LeaderboardEntryDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Explorer",
    val avatarId: String = "astro",
    val accentColorId: String = "cyan",
    val xp: Long = 0L,
    val level: Long = 1L,
    val streakCount: Long = 0L,
    val founder: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
