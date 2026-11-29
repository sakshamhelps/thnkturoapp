package com.example.data

object CurriculumData {
    val units: List<WorldUnit> =
        units1To2 + units3To4 + units5To6 + units7To8 + units9To10 + units11To12

    val allChapters: List<Chapter> = units.flatMap { it.chapters }

    fun findUnit(unitId: String): WorldUnit? = units.find { it.id == unitId }

    fun findChapter(chapterId: String): Chapter? = allChapters.find { it.id == chapterId }

    fun isUnitUnlocked(
        unitIndex: Int,
        completedUnits: List<String>,
        unlockedUpToUnitIndex: Int = 0
    ): Boolean {
        if (unitIndex <= 0) return true
        if (unitIndex <= unlockedUpToUnitIndex) return true
        val prevUnit = units.getOrNull(unitIndex - 1) ?: return false
        return completedUnits.contains(prevUnit.id)
    }

    fun isChapterUnlocked(
        chapter: Chapter,
        completedChapters: List<String>,
        completedUnits: List<String>,
        unlockedUpToUnitIndex: Int = 0
    ): Boolean {
        val unitIndex = units.indexOfFirst { it.id == chapter.unitId }
        if (unitIndex < 0) return false
        if (!isUnitUnlocked(unitIndex, completedUnits, unlockedUpToUnitIndex)) return false
        val unit = units[unitIndex]
        val chIndex = unit.chapters.indexOfFirst { it.id == chapter.id }
        if (chIndex <= 0) return true
        val prevChapter = unit.chapters[chIndex - 1]
        return completedChapters.contains(prevChapter.id)
    }

    fun nextUnfinishedChapter(completedChapters: List<String>): Chapter {
        return allChapters.firstOrNull { !completedChapters.contains(it.id) } ?: allChapters.last()
    }

    fun allPracticeQuestions(): List<ChapterActivity.MultipleChoicePuzzle> {
        return allChapters.flatMap { ch ->
            ch.activities.filterIsInstance<ChapterActivity.MultipleChoicePuzzle>()
        }
    }

    /**
     * Builds a crisp 4-question Duolingo-style Jump Test for unlocking [unitIndex].
     * Combines key questions from the preceding unit and the opening concept of the target unit.
     */
    fun jumpTestQuestionsForUnit(unitIndex: Int): List<ChapterActivity> {
        val safeIdx = unitIndex.coerceIn(0, units.lastIndex)
        val targetUnit = units[safeIdx]
        val prevUnit = units.getOrNull(safeIdx - 1)
        val prevPool = prevUnit?.chapters?.flatMap { it.activities }.orEmpty()
        val targetPool = targetUnit.chapters.flatMap { it.activities }
        val combined = buildList {
            if (prevPool.isNotEmpty()) {
                add(prevPool.first())
                if (prevPool.size > 2) add(prevPool[prevPool.size / 2])
                if (prevPool.size > 1) add(prevPool.last())
            }
            targetPool.forEach { act ->
                if (size < 4 && none { it.id == act.id }) {
                    add(act)
                }
            }
        }
        return combined.take(4)
    }

    fun canStartFinalQuest(completedUnits: List<String>): Boolean {
        return units.all { completedUnits.contains(it.id) }
    }
}
