package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.thinkTuroDataStore by preferencesDataStore(name = "thinkturo_player_store")

class LocalPlayerStore(private val context: Context) {
    private val playerJsonKey = stringPreferencesKey("player_profile_json")

    val profileFlow: Flow<PlayerProfile> = context.thinkTuroDataStore.data.map { prefs ->
        val raw = prefs[playerJsonKey]
        if (raw.isNullOrBlank()) PlayerProfile() else decodeProfile(raw)
    }

    suspend fun getSnapshot(): PlayerProfile {
        val raw = context.thinkTuroDataStore.data.first()[playerJsonKey]
        return if (raw.isNullOrBlank()) PlayerProfile() else decodeProfile(raw)
    }

    suspend fun saveProfile(profile: PlayerProfile) {
        val encoded = encodeProfile(profile)
        context.thinkTuroDataStore.edit { prefs ->
            prefs[playerJsonKey] = encoded
        }
    }

    suspend fun clearAll() {
        context.thinkTuroDataStore.edit { prefs ->
            prefs.remove(playerJsonKey)
        }
    }

    private fun encodeProfile(p: PlayerProfile): String {
        val root = JSONObject().apply {
            put("userId", p.userId)
            put("displayName", p.displayName)
            put("avatarId", p.avatarId)
            put("accentColorId", p.accentColorId)
            put("learningGoal", p.learningGoal)
            put("knowledgeLevel", p.knowledgeLevel)
            put("interestArea", p.interestArea)
            put("learningStyle", p.learningStyle)
            put("onboardingCompleted", p.onboardingCompleted)
            put("xp", p.xp)
            put("level", p.level)
            put("stardust", p.stardust)
            put("hearts", p.hearts)
            put("unlockedUpToUnitIndex", p.unlockedUpToUnitIndex)
            put("streakCount", p.streakCount)
            put("longestStreak", p.longestStreak)
            put("lastLearningDate", p.lastLearningDate)
            put("lastDailyRewardDate", p.lastDailyRewardDate)
            put("streakHistory", JSONArray(p.streakHistory))
            put("completedActivities", JSONArray(p.completedActivities))
            put("completedChapters", JSONArray(p.completedChapters))
            put("completedUnits", JSONArray(p.completedUnits))
            put("puzzlesSolved", p.puzzlesSolved)
            put("miniGamesWon", p.miniGamesWon)
            put("finalQuestCompleted", p.finalQuestCompleted)
            put("graduated", p.graduated)
            put("creatorEraUnlocked", p.creatorEraUnlocked)
            put("soundEnabled", p.soundEnabled)
            put("musicEnabled", p.musicEnabled)
            put("reducedMotion", p.reducedMotion)
            put("notificationsEnabled", p.notificationsEnabled)
            put("languageCode", p.languageCode)
            put("unlockedAccessories", JSONArray(p.unlockedAccessories))
            put("equippedAccessory", p.equippedAccessory)

            val questsArr = JSONArray()
            p.quests.values.forEach { q ->
                questsArr.put(
                    JSONObject().apply {
                        put("questId", q.questId)
                        put("questType", q.questType)
                        put("progress", q.progress)
                        put("target", q.target)
                        put("rewardXp", q.rewardXp)
                        put("rewardStardust", q.rewardStardust)
                        put("claimed", q.claimed)
                        put("periodKey", q.periodKey)
                    }
                )
            }
            put("quests", questsArr)

            val achArr = JSONArray()
            p.unlockedAchievements.values.forEach { a ->
                achArr.put(
                    JSONObject().apply {
                        put("achievementId", a.achievementId)
                        put("unlockedDateKey", a.unlockedDateKey)
                        put("claimed", a.claimed)
                    }
                )
            }
            put("achievements", achArr)

            val certArr = JSONArray()
            p.certificates.forEach { c ->
                certArr.put(
                    JSONObject().apply {
                        put("certificateId", c.certificateId)
                        put("certificateNumber", c.certificateNumber)
                        put("studentName", c.studentName)
                        put("courseTitle", c.courseTitle)
                        put("achievementTitle", c.achievementTitle)
                        put("completionDateDisplay", c.completionDateDisplay)
                        put("verificationCode", c.verificationCode)
                        put("verified", c.verified)
                    }
                )
            }
            put("certificates", certArr)
        }
        return root.toString()
    }

    private fun decodeProfile(raw: String): PlayerProfile {
        return try {
            val o = JSONObject(raw)
            val questsMap = mutableMapOf<String, QuestProgressRecord>()
            val questsArr = o.optJSONArray("quests")
            if (questsArr != null) {
                for (i in 0 until questsArr.length()) {
                    val q = questsArr.getJSONObject(i)
                    val rec = QuestProgressRecord(
                        questId = q.optString("questId"),
                        questType = q.optString("questType", "DAILY"),
                        progress = q.optInt("progress", 0),
                        target = q.optInt("target", 1),
                        rewardXp = q.optInt("rewardXp", 0),
                        rewardStardust = q.optInt("rewardStardust", 0),
                        claimed = q.optBoolean("claimed", false),
                        periodKey = q.optString("periodKey", "")
                    )
                    if (rec.questId.isNotBlank()) questsMap[rec.questId] = rec
                }
            }

            val achMap = mutableMapOf<String, AchievementRecord>()
            val achArr = o.optJSONArray("achievements")
            if (achArr != null) {
                for (i in 0 until achArr.length()) {
                    val a = achArr.getJSONObject(i)
                    val rec = AchievementRecord(
                        achievementId = a.optString("achievementId"),
                        unlockedDateKey = a.optString("unlockedDateKey"),
                        claimed = a.optBoolean("claimed", true)
                    )
                    if (rec.achievementId.isNotBlank()) achMap[rec.achievementId] = rec
                }
            }

            val certs = mutableListOf<CertificateRecord>()
            val certArr = o.optJSONArray("certificates")
            if (certArr != null) {
                for (i in 0 until certArr.length()) {
                    val c = certArr.getJSONObject(i)
                    certs.add(
                        CertificateRecord(
                            certificateId = c.optString("certificateId"),
                            certificateNumber = c.optString("certificateNumber"),
                            studentName = c.optString("studentName"),
                            courseTitle = c.optString("courseTitle", "Artificial Intelligence Learning Adventure"),
                            achievementTitle = c.optString("achievementTitle", "AI Explorer — Journey Completed"),
                            completionDateDisplay = c.optString("completionDateDisplay"),
                            verificationCode = c.optString("verificationCode"),
                            verified = c.optBoolean("verified", true)
                        )
                    )
                }
            }

            PlayerProfile(
                userId = o.optString("userId", ""),
                displayName = o.optString("displayName", "Explorer"),
                avatarId = o.optString("avatarId", "astro"),
                accentColorId = o.optString("accentColorId", "cyan"),
                learningGoal = o.optString("learningGoal", ""),
                knowledgeLevel = o.optString("knowledgeLevel", ""),
                interestArea = o.optString("interestArea", ""),
                learningStyle = o.optString("learningStyle", ""),
                onboardingCompleted = o.optBoolean("onboardingCompleted", false),
                xp = o.optInt("xp", 0),
                level = o.optInt("level", 1),
                stardust = o.optInt("stardust", 40),
                hearts = o.optInt("hearts", 5).coerceIn(0, 5),
                unlockedUpToUnitIndex = o.optInt("unlockedUpToUnitIndex", 0).coerceIn(0, 11),
                streakCount = o.optInt("streakCount", 0),
                longestStreak = o.optInt("longestStreak", 0),
                lastLearningDate = o.optString("lastLearningDate", ""),
                lastDailyRewardDate = o.optString("lastDailyRewardDate", ""),
                streakHistory = jsonArrayToList(o.optJSONArray("streakHistory")),
                completedActivities = jsonArrayToList(o.optJSONArray("completedActivities")),
                completedChapters = jsonArrayToList(o.optJSONArray("completedChapters")),
                completedUnits = jsonArrayToList(o.optJSONArray("completedUnits")),
                puzzlesSolved = o.optInt("puzzlesSolved", 0),
                miniGamesWon = o.optInt("miniGamesWon", 0),
                finalQuestCompleted = o.optBoolean("finalQuestCompleted", false),
                graduated = o.optBoolean("graduated", false),
                creatorEraUnlocked = o.optBoolean("creatorEraUnlocked", false),
                soundEnabled = o.optBoolean("soundEnabled", true),
                musicEnabled = o.optBoolean("musicEnabled", true),
                reducedMotion = o.optBoolean("reducedMotion", false),
                notificationsEnabled = o.optBoolean("notificationsEnabled", true),
                languageCode = o.optString("languageCode", "en"),
                unlockedAccessories = jsonArrayToList(o.optJSONArray("unlockedAccessories")).ifEmpty { listOf("starter_visor") },
                equippedAccessory = o.optString("equippedAccessory", "starter_visor"),
                quests = questsMap,
                unlockedAchievements = achMap,
                certificates = certs
            )
        } catch (_: Exception) {
            PlayerProfile()
        }
    }

    private fun jsonArrayToList(arr: JSONArray?): List<String> {
        if (arr == null) return emptyList()
        return buildList {
            for (i in 0 until arr.length()) {
                val s = arr.optString(i)
                if (s.isNotBlank()) add(s)
            }
        }
    }
}
