package com.example

import com.example.data.ChapterActivity
import com.example.data.CurriculumData
import com.example.data.FounderRegistry
import com.example.data.PlayerProfile
import com.example.data.QuestsAndRewardsCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ThinkTuroCoreTest {

  @Test
  fun founderRegistryRecognizesBothFounderGmails() {
    assertEquals("Mr. Saksham Mehra", FounderRegistry.FOUNDER_NAME)
    assertTrue(FounderRegistry.isFounderEmail("ytsaksham76@gmail.com"))
    assertTrue(FounderRegistry.isFounderEmail("  MEHRASAKSHAMOFFICIAL@GMAIL.COM "))
    assertFalse(FounderRegistry.isFounderEmail("student@example.com"))
    assertFalse(FounderRegistry.isFounderEmail(null))
  }

  @Test
  fun jumpingToUnitUnlocksUnitWithoutBypassingFinalQuestCompletion() {
    assertTrue(CurriculumData.isUnitUnlocked(unitIndex = 0, completedUnits = emptyList(), unlockedUpToUnitIndex = 0))
    assertFalse(CurriculumData.isUnitUnlocked(unitIndex = 4, completedUnits = emptyList(), unlockedUpToUnitIndex = 0))

    assertTrue(CurriculumData.isUnitUnlocked(unitIndex = 4, completedUnits = emptyList(), unlockedUpToUnitIndex = 4))
    val unit5FirstChapter = CurriculumData.units[4].chapters.first()
    assertTrue(
        CurriculumData.isChapterUnlocked(
            chapter = unit5FirstChapter,
            completedChapters = emptyList(),
            completedUnits = emptyList(),
            unlockedUpToUnitIndex = 4
        )
    )
    assertFalse(CurriculumData.canStartFinalQuest(emptyList()))
  }

  @Test
  fun allLessonActivitiesAreQuestionChallengesAndNonQuestionRewardsGiveZeroXp() {
    assertEquals(12, CurriculumData.units.size)
    assertEquals(96, CurriculumData.allChapters.size)
    val allActivities = CurriculumData.allChapters.flatMap { it.activities }
    assertEquals(480, allActivities.size)

    assertEquals(12, CurriculumData.units.map { it.id }.distinct().size)
    assertEquals(96, CurriculumData.allChapters.map { it.id }.distinct().size)
    assertEquals(480, allActivities.map { it.id }.distinct().size)
    assertTrue(CurriculumData.allPracticeQuestions().isNotEmpty())

    for (unit in CurriculumData.units) {
      assertEquals(8, unit.chapters.size)
    }

    for (chapter in CurriculumData.allChapters) {
      assertEquals(5, chapter.activities.size)
      for (activity in chapter.activities) {
        when (activity) {
          is ChapterActivity.MultipleChoicePuzzle -> {
            assertTrue("Missing options in ${activity.id}", activity.options.size >= 2)
            assertTrue("Invalid correctIndex in ${activity.id}", activity.correctIndex in activity.options.indices)
            assertTrue("Blank hint in ${activity.id}", activity.hint.isNotBlank())
            assertTrue("Blank explanation in ${activity.id}", activity.explanation.isNotBlank())
          }
          is ChapterActivity.TrueFalseChallenge -> {
            assertTrue("Blank statement in ${activity.id}", activity.statement.isNotBlank())
            assertTrue("Blank hint in ${activity.id}", activity.hint.isNotBlank())
            assertTrue("Blank explanation in ${activity.id}", activity.explanation.isNotBlank())
          }
          is ChapterActivity.FindTheErrorPuzzle -> {
            assertTrue("Missing clues in ${activity.id}", activity.clues.size >= 2)
            assertTrue("Invalid errorIndex in ${activity.id}", activity.errorIndex in activity.clues.indices)
            assertTrue("Blank hint in ${activity.id}", activity.hint.isNotBlank())
            assertTrue("Blank explanation in ${activity.id}", activity.explanation.isNotBlank())
          }
        }
        assertEquals(10, activity.xpValue)
      }
    }

    for (quest in QuestsAndRewardsCatalog.quests) {
      assertEquals(0, quest.rewardXp)
    }
    for (achievement in QuestsAndRewardsCatalog.achievements) {
      assertEquals(0, achievement.rewardXp)
    }
  }

  @Test
  fun playerProfileHasNoGuestDefaultUserId() {
    val profile = PlayerProfile()
    assertEquals("", profile.userId)
    assertEquals(0, profile.unlockedUpToUnitIndex)
  }

  @Test
  fun jumpTestQuestionsBuildsFourValidQuestionsForLockedUnits() {
    for (unitIndex in 1 until CurriculumData.units.size) {
      val questions = CurriculumData.jumpTestQuestionsForUnit(unitIndex)
      assertEquals(4, questions.size)
      assertEquals(4, questions.map { it.id }.distinct().size)
      questions.forEach { q ->
        assertEquals(10, q.xpValue)
      }
    }
  }
}
