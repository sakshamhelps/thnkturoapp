package com.example.data

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class PlayerProfile(
    val userId: String = "",
    val displayName: String = "Explorer",
    val avatarId: String = "astro",
    val accentColorId: String = "cyan",
    val learningGoal: String = "",
    val knowledgeLevel: String = "",
    val interestArea: String = "",
    val learningStyle: String = "",
    val onboardingCompleted: Boolean = false,
    val xp: Int = 0,
    val level: Int = 1,
    val stardust: Int = 40,
    val hearts: Int = 5,
    val unlockedUpToUnitIndex: Int = 0,
    val streakCount: Int = 0,
    val longestStreak: Int = 0,
    val lastLearningDate: String = "",
    val lastDailyRewardDate: String = "",
    val streakHistory: List<String> = emptyList(),
    val completedActivities: List<String> = emptyList(),
    val completedChapters: List<String> = emptyList(),
    val completedUnits: List<String> = emptyList(),
    val puzzlesSolved: Int = 0,
    val miniGamesWon: Int = 0,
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
    val quests: Map<String, QuestProgressRecord> = emptyMap(),
    val unlockedAchievements: Map<String, AchievementRecord> = emptyMap(),
    val certificates: List<CertificateRecord> = emptyList()
)

object FounderRegistry {
    const val FOUNDER_NAME = "Mr. Saksham Mehra"
    val FOUNDER_EMAILS = setOf(
        "ytsaksham76@gmail.com",
        "mehrasakshamofficial@gmail.com"
    )

    fun isFounderEmail(email: String?): Boolean {
        val normalized = email?.trim()?.lowercase(Locale.US) ?: return false
        return FOUNDER_EMAILS.contains(normalized)
    }
}

data class QuestProgressRecord(
    val questId: String,
    val questType: String, // DAILY, WEEKLY, MILESTONE, SPECIAL
    val progress: Int,
    val target: Int,
    val rewardXp: Int,
    val rewardStardust: Int,
    val claimed: Boolean,
    val periodKey: String
)

data class AchievementRecord(
    val achievementId: String,
    val unlockedDateKey: String,
    val claimed: Boolean
)

data class CertificateRecord(
    val certificateId: String,
    val certificateNumber: String,
    val studentName: String,
    val courseTitle: String = "Artificial Intelligence Learning Adventure",
    val achievementTitle: String = "AI Explorer — Journey Completed",
    val completionDateDisplay: String,
    val verificationCode: String,
    val verified: Boolean = true
)

object LevelUtils {
    fun levelForXp(xp: Int): Int {
        var lvl = 1
        var threshold = 100
        var remaining = xp
        while (remaining >= threshold && lvl < 100) {
            remaining -= threshold
            lvl++
            threshold = 100 + (lvl - 1) * 55
        }
        return lvl
    }

    fun xpProgressInCurrentLevel(xp: Int): Pair<Int, Int> {
        var lvl = 1
        var threshold = 100
        var remaining = xp
        while (remaining >= threshold && lvl < 100) {
            remaining -= threshold
            lvl++
            threshold = 100 + (lvl - 1) * 55
        }
        return remaining to threshold
    }

    fun rankTitleForLevel(level: Int): String = when {
        level >= 20 -> "Cosmic AI Architect"
        level >= 15 -> "Neural Pathfinder"
        level >= 10 -> "Model Tactician"
        level >= 6 -> "Pattern Navigator"
        level >= 3 -> "Circuit Apprentice"
        else -> "Starlight Cadet"
    }
}

object DateUtils {
    fun todayKey(): String {
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return fmt.format(Date())
    }

    fun yesterdayKey(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    fun currentWeekKey(): String {
        val cal = Calendar.getInstance()
        val year = cal.get(Calendar.YEAR)
        val week = cal.get(Calendar.WEEK_OF_YEAR)
        return String.format(Locale.US, "%04d-W%02d", year, week)
    }

    fun displayDateToday(): String {
        return SimpleDateFormat("MMMM d, yyyy", Locale.US).format(Date())
    }

    fun timeOfDayBucket(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when {
            hour < 12 -> "morning"
            hour < 17 -> "afternoon"
            else -> "evening"
        }
    }
}
