package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.ChapterActivity
import com.example.data.CurriculumData
import com.example.data.PlayerProfile
import com.example.data.TuroDialogues
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoExitConfirmationSheet
import com.example.ui.components.DuoProgressBar
import com.example.ui.components.DuoSpeechBubble
import com.example.ui.components.ThinkTuroLogo
import com.example.ui.components.TuroCharacter
import com.example.ui.components.TuroMood
import com.example.ui.components.accentColorFromId
import com.example.ui.theme.DuoGold
import com.example.ui.theme.DuoGrayBorder
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.DuoGreenText
import com.example.ui.theme.DuoGreenTint
import com.example.ui.theme.DuoRed
import com.example.ui.theme.DuoRedDark
import com.example.ui.theme.DuoRedTint
import com.example.ui.theme.DuoSky
import com.example.ui.theme.DuoSkyTint
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.SoftTintSurface
import com.example.ui.theme.SurfaceWhite
import com.example.utils.SoundFxManager
import com.example.utils.TuroVoiceManager

private enum class FeedbackBannerState { NONE, CORRECT, WRONG }

@Composable
fun ChapterPlayerScreen(
    chapterId: String,
    player: PlayerProfile,
    onActivityComplete: (activityId: String, xp: Int, wasPuzzle: Boolean, wasMiniGame: Boolean) -> Unit,
    onLoseHeart: () -> Unit,
    onChapterComplete: (chapterId: String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val chapter = CurriculumData.findChapter(chapterId)
    if (chapter == null) {
        onBack()
        return
    }
    val unit = CurriculumData.findUnit(chapter.unitId) ?: CurriculumData.units.first()
    val accent = unit.themeColor

    var stepIndex by remember(chapterId) { mutableIntStateOf(0) }
    var showLessonComplete by remember(chapterId) { mutableStateOf(false) }
    var totalChecked by remember(chapterId) { mutableIntStateOf(0) }
    var totalWrong by remember(chapterId) { mutableIntStateOf(0) }
    var sessionQuestionXp by remember(chapterId) { mutableIntStateOf(0) }
    var showHintDialog by remember { mutableStateOf(false) }
    var showExitConfirm by remember { mutableStateOf(false) }

    val isSpeaking by TuroVoiceManager.isSpeaking.collectAsStateWithLifecycle()

    DisposableEffect(Unit) {
        onDispose { TuroVoiceManager.stop() }
    }

    BackHandler {
        if (showLessonComplete) {
            TuroVoiceManager.stop()
            onBack()
        } else {
            SoundFxManager.playExitWarning(player.soundEnabled)
            showExitConfirm = true
        }
    }

    val activity = chapter.activities[stepIndex]

    var turoMood by remember(stepIndex) { mutableStateOf(TuroMood.IDLE) }
    var feedbackState by remember(stepIndex) { mutableStateOf(FeedbackBannerState.NONE) }
    var feedbackHeadline by remember(stepIndex) { mutableStateOf("") }
    var feedbackDetail by remember(stepIndex) { mutableStateOf("") }

    var selectedMcq by remember(stepIndex) { mutableIntStateOf(-1) }
    var selectedTf by remember(stepIndex) { mutableStateOf<Boolean?>(null) }
    var selectedErrorIdx by remember(stepIndex) { mutableIntStateOf(-1) }

    val bubbleText = when (activity) {
        is ChapterActivity.MultipleChoicePuzzle -> activity.question
        is ChapterActivity.TrueFalseChallenge -> activity.statement
        is ChapterActivity.FindTheErrorPuzzle -> activity.scenario
    }

    LaunchedEffect(chapterId, stepIndex, showLessonComplete) {
        if (!showLessonComplete) {
            TuroVoiceManager.speak(context, bubbleText, player.soundEnabled, slow = false)
        } else {
            TuroVoiceManager.stop()
        }
    }

    val canCheck = when (activity) {
        is ChapterActivity.MultipleChoicePuzzle -> selectedMcq >= 0
        is ChapterActivity.TrueFalseChallenge -> selectedTf != null
        is ChapterActivity.FindTheErrorPuzzle -> selectedErrorIdx >= 0
    }

    val currentHint = when (activity) {
        is ChapterActivity.MultipleChoicePuzzle -> activity.hint
        is ChapterActivity.TrueFalseChallenge -> activity.hint
        is ChapterActivity.FindTheErrorPuzzle -> activity.hint
    }

    if (showLessonComplete) {
        val accuracy = if (totalChecked == 0) 100 else (((totalChecked - totalWrong).coerceAtLeast(0) * 100f) / totalChecked).toInt().coerceIn(50, 100)
        DuolingoLessonCompleteView(
            chapterTitle = chapter.title,
            xpEarned = sessionQuestionXp,
            gemsEarned = if (player.completedChapters.contains(chapter.id)) 0 else chapter.stardustReward,
            accuracyPct = accuracy,
            equippedAccessory = player.equippedAccessory,
            accentColor = accentColorFromId(player.accentColorId),
            reducedMotion = player.reducedMotion,
            onClaim = {
                onChapterComplete(chapter.id)
                onBack()
            }
        )
        return
    }

    Box(modifier = Modifier.fillMaxSize().background(SurfaceWhite)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = {
                        SoundFxManager.playExitWarning(player.soundEnabled)
                        showExitConfirm = true
                    },
                    modifier = Modifier.size(44.dp).testTag("chapter_back_btn")
                ) {
                    Icon(Icons.Filled.Close, contentDescription = "Exit lesson", tint = InkMuted, modifier = Modifier.size(26.dp))
                }

                DuoProgressBar(
                    progress = (stepIndex + if (feedbackState == FeedbackBannerState.CORRECT) 1 else 0).toFloat() / chapter.activities.size.coerceAtLeast(1),
                    fillColor = DuoGreen,
                    height = 16.dp,
                    modifier = Modifier.weight(1f)
                )

                IconButton(
                    onClick = {
                        SoundFxManager.playTap(player.soundEnabled)
                        showHintDialog = true
                    },
                    modifier = Modifier.size(40.dp).testTag("chapter_turo_hint_btn")
                ) {
                    Icon(Icons.Filled.Lightbulb, contentDescription = "Show hint", tint = DuoGold, modifier = Modifier.size(23.dp))
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.padding(end = 4.dp)
                ) {
                    Icon(Icons.Filled.Favorite, contentDescription = "Hearts", tint = DuoRed, modifier = Modifier.size(22.dp))
                    Text(
                        text = "${player.hearts}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = DuoRed,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                val categoryTag = when (activity) {
                    is ChapterActivity.MultipleChoicePuzzle -> "CONCEPT MCQ • +10 XP"
                    is ChapterActivity.TrueFalseChallenge -> "TRUE OR FALSE • +10 XP"
                    is ChapterActivity.FindTheErrorPuzzle -> "SPOT THE AI MISTAKE • +10 XP"
                }

                Text(
                    text = categoryTag,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = accent,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = activity.title,
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = InkPrimary
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TuroCharacter(
                        mood = if (isSpeaking && feedbackState == FeedbackBannerState.NONE) TuroMood.TALKING else turoMood,
                        accessoryId = player.equippedAccessory,
                        accentColor = accentColorFromId(player.accentColorId),
                        size = 74.dp,
                        reducedMotion = player.reducedMotion
                    )
                    DuoSpeechBubble(
                        text = bubbleText,
                        isSpeaking = isSpeaking,
                        onSpeak = { TuroVoiceManager.speak(context, bubbleText, enabled = true, slow = false) },
                        onSpeakSlow = { TuroVoiceManager.speak(context, bubbleText, enabled = true, slow = true) },
                        modifier = Modifier.weight(1f)
                    )
                }

                when (activity) {
                    is ChapterActivity.MultipleChoicePuzzle -> {
                        activity.options.forEachIndexed { oIdx, option ->
                            val isSelected = selectedMcq == oIdx
                            val isLocked = feedbackState == FeedbackBannerState.CORRECT
                            val borderColor = when {
                                isLocked && oIdx == activity.correctIndex -> DuoGreen
                                isSelected -> DuoSky
                                else -> DuoGrayBorder
                            }
                            val bgColor = when {
                                isLocked && oIdx == activity.correctIndex -> DuoGreenTint
                                isSelected -> DuoSkyTint
                                else -> SurfaceWhite
                            }
                            DuoCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("mcq_option_$oIdx"),
                                borderColor = borderColor,
                                containerColor = bgColor,
                                onClick = if (!isLocked) {
                                    {
                                        SoundFxManager.playTap(player.soundEnabled)
                                        selectedMcq = oIdx
                                        if (feedbackState == FeedbackBannerState.WRONG) feedbackState = FeedbackBannerState.NONE
                                    }
                                } else null
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Surface(
                                        modifier = Modifier.size(30.dp),
                                        shape = RoundedCornerShape(9.dp),
                                        color = if (isSelected) DuoSky else SoftTintSurface,
                                        border = BorderStroke(1.5.dp, if (isSelected) DuoSky else DuoGrayBorder)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = "${oIdx + 1}",
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = if (isSelected) Color.White else InkMuted
                                            )
                                        }
                                    }
                                    Text(
                                        text = option,
                                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium),
                                        color = InkPrimary,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }

                    is ChapterActivity.TrueFalseChallenge -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            listOf(true to "True", false to "False").forEach { (choice, label) ->
                                val isSel = selectedTf == choice
                                val isLocked = feedbackState == FeedbackBannerState.CORRECT
                                DuoCard(
                                    modifier = Modifier.weight(1f).testTag("tf_$label"),
                                    borderColor = if (isSel) DuoSky else DuoGrayBorder,
                                    containerColor = if (isSel) DuoSkyTint else SurfaceWhite,
                                    onClick = if (!isLocked) {
                                        {
                                            SoundFxManager.playTap(player.soundEnabled)
                                            selectedTf = choice
                                            if (feedbackState == FeedbackBannerState.WRONG) feedbackState = FeedbackBannerState.NONE
                                        }
                                    } else null
                                ) {
                                    Box(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                            color = if (isSel) DuoSky else InkPrimary,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }

                    is ChapterActivity.FindTheErrorPuzzle -> {
                        val isLocked = feedbackState == FeedbackBannerState.CORRECT
                        activity.clues.forEachIndexed { idx, clue ->
                            val isSelected = selectedErrorIdx == idx
                            DuoCard(
                                modifier = Modifier.fillMaxWidth().testTag("error_clue_$idx"),
                                borderColor = when {
                                    isLocked && idx == activity.errorIndex -> DuoGreen
                                    isSelected -> DuoSky
                                    else -> DuoGrayBorder
                                },
                                containerColor = when {
                                    isLocked && idx == activity.errorIndex -> DuoGreenTint
                                    isSelected -> DuoSkyTint
                                    else -> SurfaceWhite
                                },
                                onClick = if (!isLocked) {
                                    {
                                        SoundFxManager.playTap(player.soundEnabled)
                                        selectedErrorIdx = idx
                                        if (feedbackState == FeedbackBannerState.WRONG) feedbackState = FeedbackBannerState.NONE
                                    }
                                } else null
                            ) {
                                Text(
                                    text = clue,
                                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                                    color = InkPrimary,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))
            }

            if (feedbackState == FeedbackBannerState.NONE) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, DuoGrayBorder)
                ) {
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)) {
                        DuoButton(
                            text = "CHECK",
                            onClick = {
                                totalChecked++
                                val isRight = when (activity) {
                                    is ChapterActivity.MultipleChoicePuzzle -> selectedMcq == activity.correctIndex
                                    is ChapterActivity.TrueFalseChallenge -> selectedTf == activity.isTrue
                                    is ChapterActivity.FindTheErrorPuzzle -> selectedErrorIdx == activity.errorIndex
                                }

                                if (isRight) {
                                    SoundFxManager.playSuccess(player.soundEnabled)
                                    turoMood = TuroMood.CELEBRATING
                                    feedbackState = FeedbackBannerState.CORRECT
                                    feedbackHeadline = TuroDialogues.randomCorrectQuip(stepIndex)
                                    feedbackDetail = when (activity) {
                                        is ChapterActivity.MultipleChoicePuzzle -> activity.explanation
                                        is ChapterActivity.TrueFalseChallenge -> activity.explanation
                                        is ChapterActivity.FindTheErrorPuzzle -> activity.explanation
                                    }
                                    TuroVoiceManager.speak(context, "$feedbackHeadline. $feedbackDetail", player.soundEnabled, slow = false)
                                } else {
                                    SoundFxManager.playWrong(player.soundEnabled)
                                    totalWrong++
                                    onLoseHeart()
                                    turoMood = TuroMood.CONFUSED
                                    feedbackState = FeedbackBannerState.WRONG
                                    feedbackHeadline = "Not quite!"
                                    feedbackDetail = "Hint: $currentHint"
                                    TuroVoiceManager.speak(context, "Not quite! $currentHint", player.soundEnabled, slow = false)
                                }
                            },
                            enabled = canCheck,
                            containerColor = DuoGreen,
                            lipColor = DuoGreenDark,
                            modifier = Modifier.fillMaxWidth().testTag("chapter_check_button")
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = feedbackState != FeedbackBannerState.NONE,
            enter = slideInVertically(initialOffsetY = { it }),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .widthIn(max = 600.dp)
        ) {
            val isCorrect = feedbackState == FeedbackBannerState.CORRECT
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = if (isCorrect) DuoGreenTint else DuoRedTint
            ) {
                Column(
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = if (isCorrect) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                            contentDescription = null,
                            tint = if (isCorrect) DuoGreenText else DuoRedDark,
                            modifier = Modifier.size(28.dp)
                        )
                        Text(
                            text = if (isCorrect) "$feedbackHeadline (+${activity.xpValue} XP)" else feedbackHeadline,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = if (isCorrect) DuoGreenText else DuoRedDark,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (feedbackDetail.isNotBlank()) {
                        Text(
                            text = feedbackDetail,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = if (isCorrect) Color(0xFF2D5E00) else Color(0xFF8A1818)
                        )
                    }
                    DuoButton(
                        text = if (isCorrect) "CONTINUE" else "GOT IT",
                        onClick = {
                            if (isCorrect) {
                                val alreadyEarned = player.completedActivities.contains(activity.id)
                                if (!alreadyEarned) {
                                    sessionQuestionXp += activity.xpValue
                                }
                                onActivityComplete(activity.id, activity.xpValue, true, false)
                                if (stepIndex < chapter.activities.lastIndex) {
                                    stepIndex++
                                } else {
                                    showLessonComplete = true
                                }
                            } else {
                                feedbackState = FeedbackBannerState.NONE
                            }
                        },
                        containerColor = if (isCorrect) DuoGreen else DuoRed,
                        lipColor = if (isCorrect) DuoGreenDark else DuoRedDark,
                        modifier = Modifier.fillMaxWidth().testTag("chapter_continue_button")
                    )
                }
            }
        }
    }

    if (showHintDialog) {
        AlertDialog(
            onDismissRequest = { showHintDialog = false },
            containerColor = SurfaceWhite,
            titleContentColor = InkPrimary,
            textContentColor = InkSecondary,
            title = { Text("Turo's Lesson Hint", fontWeight = FontWeight.Bold) },
            text = { Text(currentHint, style = MaterialTheme.typography.bodyLarge) },
            confirmButton = {
                Button(
                    onClick = { showHintDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = DuoSky, contentColor = Color.White)
                ) {
                    Text("Got it", fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    if (showExitConfirm) {
        DuoExitConfirmationSheet(
            title = "Wait, don't go!",
            subtitle = "You'll lose your progress from this lesson if you quit now.",
            stayButtonText = "KEEP LEARNING",
            quitButtonText = "END SESSION",
            equippedAccessory = player.equippedAccessory,
            accentColor = accent,
            reducedMotion = player.reducedMotion,
            onStay = { showExitConfirm = false },
            onConfirmQuit = {
                TuroVoiceManager.stop()
                showExitConfirm = false
                onBack()
            }
        )
    }
}

@Composable
private fun DuolingoLessonCompleteView(
    chapterTitle: String,
    xpEarned: Int,
    gemsEarned: Int,
    accuracyPct: Int,
    equippedAccessory: String,
    accentColor: Color,
    reducedMotion: Boolean,
    onClaim: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        ThinkTuroLogo(size = 52.dp, cornerRadius = 14.dp, withHaloFrame = false)

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            TuroCharacter(
                mood = TuroMood.CELEBRATING,
                accessoryId = equippedAccessory,
                accentColor = accentColor,
                size = 152.dp,
                reducedMotion = reducedMotion
            )
            Text(
                text = "Lesson Complete!",
                style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = DuoGold,
                textAlign = TextAlign.Center
            )
            Text(
                text = chapterTitle,
                style = MaterialTheme.typography.titleMedium,
                color = InkSecondary,
                textAlign = TextAlign.Center
            )

            Row(
                modifier = Modifier.fillMaxWidth().widthIn(max = 520.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LessonStatBox(
                    title = "TOTAL XP",
                    value = "+$xpEarned",
                    color = DuoGold,
                    modifier = Modifier.weight(1f)
                )
                LessonStatBox(
                    title = "ACCURACY",
                    value = "$accuracyPct%",
                    color = DuoGreen,
                    modifier = Modifier.weight(1f)
                )
                LessonStatBox(
                    title = "GEMS",
                    value = "+$gemsEarned",
                    color = DuoSky,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        DuoButton(
            text = "FINISH LESSON",
            onClick = onClaim,
            containerColor = DuoGreen,
            lipColor = DuoGreenDark,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 520.dp)
                .testTag("lesson_complete_claim_button")
        )
    }
}

@Composable
private fun LessonStatBox(
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = color
    ) {
        Column(
            modifier = Modifier.padding(3.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                color = Color.White,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(13.dp),
                color = SurfaceWhite
            ) {
                Box(
                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = value,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = color,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}
