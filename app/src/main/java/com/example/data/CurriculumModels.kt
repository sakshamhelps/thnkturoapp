package com.example.data

import androidx.compose.ui.graphics.Color

data class GuidebookNote(
    val title: String,
    val keyTakeaway: String,
    val everydayAnalogy: String,
    val diagramType: DiagramType
)

data class WorldUnit(
    val id: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    val themeColor: Color,
    val badgeLabel: String,
    val learningGoal: String,
    val guidebookNotes: List<GuidebookNote>,
    val chapters: List<Chapter>
)

data class Chapter(
    val id: String,
    val unitId: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    val stardustReward: Int,
    val isBossChapter: Boolean = false,
    val activities: List<ChapterActivity>
) {
    val xpReward: Int get() = activities.sumOf { it.xpValue }
}

sealed interface ChapterActivity {
    val id: String
    val title: String
    val xpValue: Int

    data class MultipleChoicePuzzle(
        override val id: String,
        override val title: String,
        val question: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanation: String,
        val hint: String,
        override val xpValue: Int = 10
    ) : ChapterActivity

    data class TrueFalseChallenge(
        override val id: String,
        override val title: String,
        val statement: String,
        val isTrue: Boolean,
        val explanation: String,
        val hint: String,
        override val xpValue: Int = 10
    ) : ChapterActivity

    data class FindTheErrorPuzzle(
        override val id: String,
        override val title: String,
        val scenario: String,
        val clues: List<String>,
        val errorIndex: Int,
        val explanation: String,
        val hint: String,
        override val xpValue: Int = 10
    ) : ChapterActivity
}

enum class DiagramType {
    RULES_VS_AI,
    DATA_PIPELINE,
    TRAIN_TEST_SPLIT,
    NEURAL_LAYERS,
    TOKEN_PREDICTION,
    PROMPT_ANATOMY,
    ETHICS_SHIELD
}
