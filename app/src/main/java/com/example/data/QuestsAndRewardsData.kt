package com.example.data

data class QuestDefinition(
    val id: String,
    val title: String,
    val description: String,
    val questType: String, // DAILY, WEEKLY, MILESTONE, SPECIAL
    val target: Int,
    val rewardXp: Int,
    val rewardStardust: Int,
    val metric: QuestMetric
)

enum class QuestMetric {
    ACTIVITIES_TOTAL,
    PUZZLES_TOTAL,
    CHAPTERS_TOTAL,
    UNITS_TOTAL,
    STREAK_DAYS,
    XP_TOTAL,
    GRADUATION
}

data class AchievementDefinition(
    val id: String,
    val title: String,
    val description: String,
    val iconName: String,
    val rewardXp: Int,
    val rewardStardust: Int,
    val unlockAccessoryId: String? = null
)

data class AccessoryDefinition(
    val id: String,
    val name: String,
    val description: String,
    val stardustCost: Int
)

data class CreatorMission(
    val id: String,
    val title: String,
    val category: String,
    val summary: String,
    val starterPrompt: String,
    val designChecklist: List<String>
)

object QuestsAndRewardsCatalog {
    val quests = listOf(
        // Daily (reward Gems only — XP comes exclusively from solving questions!)
        QuestDefinition("daily_activities_2", "Cosmic Warmup", "Answer 2 AI questions today", "DAILY", 2, 0, 20, QuestMetric.ACTIVITIES_TOTAL),
        QuestDefinition("daily_puzzles_3", "Why? Thinker", "Solve 3 MCQ challenges today", "DAILY", 3, 0, 25, QuestMetric.PUZZLES_TOTAL),
        QuestDefinition("daily_chapter_1", "Lesson Finisher", "Finish 1 lesson today", "DAILY", 1, 0, 30, QuestMetric.CHAPTERS_TOTAL),
        // Weekly
        QuestDefinition("weekly_chapters_5", "Orbital Explorer", "Complete 5 lessons across any units", "WEEKLY", 5, 0, 75, QuestMetric.CHAPTERS_TOTAL),
        QuestDefinition("weekly_puzzles_15", "Logic Tactician", "Solve 15 AI questions with Turo", "WEEKLY", 15, 0, 90, QuestMetric.PUZZLES_TOTAL),
        QuestDefinition("weekly_activities_20", "Concept Streaker", "Complete 20 question challenges this week", "WEEKLY", 20, 0, 80, QuestMetric.ACTIVITIES_TOTAL),
        // Milestones
        QuestDefinition("mile_first_chapter", "First Liftoff", "Complete your very first lesson", "MILESTONE", 1, 0, 40, QuestMetric.CHAPTERS_TOTAL),
        QuestDefinition("mile_first_unit", "Unit Conqueror", "Complete all lessons in 1 unit", "MILESTONE", 1, 0, 80, QuestMetric.UNITS_TOTAL),
        QuestDefinition("mile_three_units", "Orbital Trio", "Complete 3 full AI units", "MILESTONE", 3, 0, 120, QuestMetric.UNITS_TOTAL),
        QuestDefinition("mile_six_units", "Halfway Voyager", "Complete 6 full AI units", "MILESTONE", 6, 0, 180, QuestMetric.UNITS_TOTAL),
        QuestDefinition("mile_xp_1000", "Starlight Scholar", "Earn 1,000 XP from AI questions", "MILESTONE", 1000, 0, 120, QuestMetric.XP_TOTAL),
        QuestDefinition("mile_xp_2500", "Supernova Mind", "Earn 2,500 XP from AI questions", "MILESTONE", 2500, 0, 200, QuestMetric.XP_TOTAL),
        QuestDefinition("mile_seven_units", "Seven Worlds Voyager", "Complete 7 AI learning units", "MILESTONE", 7, 0, 250, QuestMetric.UNITS_TOTAL),
        QuestDefinition("mile_twelve_units", "Master of Twelve Worlds", "Complete all 12 AI units", "MILESTONE", 12, 0, 400, QuestMetric.UNITS_TOTAL),
        // Special Challenge
        QuestDefinition("special_streak_3", "Solar Momentum", "Build a 3-day learning streak", "SPECIAL", 3, 0, 60, QuestMetric.STREAK_DAYS),
        QuestDefinition("special_streak_7", "Aurora Consistency", "Reach a 7-day learning streak", "SPECIAL", 7, 0, 150, QuestMetric.STREAK_DAYS)
    )

    val achievements = listOf(
        AchievementDefinition("first_brainwave", "First Brainwave", "Answer your first AI MCQ accurately.", "bolt", 0, 15),
        AchievementDefinition("puzzle_master", "Why? Master", "Solve 10 AI questions accurately.", "extension", 0, 40, "explorer_goggles"),
        AchievementDefinition("data_detective", "Error Spotter", "Solve 5 AI reasoning or spot-the-bug questions.", "search", 0, 35),
        AchievementDefinition("three_day_spark", "3-Day Trailblazer", "Maintain a 3-day learning streak.", "flame", 0, 45),
        AchievementDefinition("seven_day_explorer", "Seven-Day Explorer", "Maintain a 7-day learning streak.", "stars", 0, 100, "starlight_scarf"),
        AchievementDefinition("fourteen_day_explorer", "Two-Week Comet", "Maintain a 14-day learning streak.", "stars", 0, 150),
        AchievementDefinition("thirty_day_master", "Monthly AI Voyager", "Maintain a 30-day learning streak.", "workspace_premium", 0, 250),
        AchievementDefinition("world_explorer", "Unit Explorer", "Complete your first full AI Unit.", "public", 0, 60),
        AchievementDefinition("neural_navigator", "Neural Network Navigator", "Master Unit 4: Inside the Neural Network.", "hub", 0, 80, "neural_crown"),
        AchievementDefinition("generative_genius", "Generative Genius", "Master Unit 5: The Generative Universe.", "auto_awesome", 0, 80),
        AchievementDefinition("seven_worlds_conquered", "Seven Worlds Conquered", "Complete 7 AI learning units.", "emoji_events", 0, 180, "golden_antenna"),
        AchievementDefinition("twelve_worlds_conquered", "Twelve Worlds Conquered", "Complete all 12 AI learning units.", "emoji_events", 0, 300),
        AchievementDefinition("ai_explorer_master", "AI Explorer Master", "Complete the Final Quest and graduate!", "workspace_premium", 0, 300, "creator_holo")
    )

    val accessories = listOf(
        AccessoryDefinition("starter_visor", "Standard Visor", "Turo's signature cosmic visor.", 0),
        AccessoryDefinition("explorer_goggles", "Explorer Goggles", "Amber tactical goggles for data expeditions.", 60),
        AccessoryDefinition("starlight_scarf", "Starlight Scarf", "Warm crimson-gold scarf for deep space.", 90),
        AccessoryDefinition("neural_crown", "Neural Crown", "Golden crown celebrating network mastery.", 140),
        AccessoryDefinition("golden_antenna", "Golden Beacon", "Upgraded gold resonance antenna.", 180),
        AccessoryDefinition("creator_holo", "Creator Holo-Halo", "Violet holographic halo for graduates.", 220)
    )

    val creatorMissions = listOf(
        CreatorMission(
            id = "creator_study_buddy",
            title = "Design an Ethical Study Coach",
            category = "Education AI",
            summary = "Plan a helpful AI tutor that guides students with hints instead of giving away answers.",
            starterPrompt = "Act as a Socratic physics tutor for a 14-year-old. Ask one guiding question at a time and never give the final answer immediately.",
            designChecklist = listOf("Define clear AI role & age level", "Include hint-first rule", "Add hallucination check reminder")
        ),
        CreatorMission(
            id = "creator_accessibility",
            title = "Plain-Language Explainer Tool",
            category = "Accessibility",
            summary = "Build a prompt workflow that turns complex medical or legal jargon into friendly everyday summaries.",
            starterPrompt = "Rewrite the following paragraph at a 6th-grade reading level using 3 short bullet points, keeping all safety warnings intact.",
            designChecklist = listOf("Specify reading level", "Preserve critical facts", "Require human verification for high-stakes info")
        ),
        CreatorMission(
            id = "creator_climate",
            title = "Eco-Sensor Anomaly Spotter",
            category = "Real-World Data",
            summary = "Design a data pipeline to detect broken weather sensors before training a neighborhood climate model.",
            starterPrompt = "Help me design a 4-step data cleaning checklist for temperature sensor logs that sometimes output -999 or duplicate timestamps.",
            designChecklist = listOf("Identify outlier rules", "Handle missing timestamps", "Split train vs test by week")
        )
    )
}
