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
import androidx.compose.material.icons.filled.SkipNext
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
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoExitConfirmationSheet
import com.example.ui.components.DuoOutlinedButton
import com.example.ui.components.DuoProgressBar
import com.example.ui.components.DuoSpeechBubble
import com.example.ui.components.TuroCharacter
import com.example.ui.components.TuroMood
import com.example.ui.components.accentColorFromId
import com.example.ui.theme.DuoGold
import com.example.ui.theme.DuoGoldDark
import com.example.ui.theme.DuoGrayBorder
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.DuoGreenText
import com.example.ui.theme.DuoGreenTint
import com.example.ui.theme.DuoRed
import com.example.ui.theme.DuoRedDark
import com.example.ui.theme.DuoRedTint
import com.example.ui.theme.DuoSky
import com.example.ui.theme.DuoSkyDark
import com.example.ui.theme.DuoSkyTint
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.SoftTintSurface
import com.example.ui.theme.SurfaceWhite
import com.example.utils.SoundFxManager
import com.example.utils.TuroVoiceManager

private enum class JumpAnswerState { NONE, CORRECT, WRONG }

@Composable
fun UnitJumpQuizScreen(
    unitIndex: Int,
    player: PlayerProfile,
    onActivitySolved: (activityId: String, xp: Int) -> Unit,
    onUnlockUnit: (Int) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val unit = CurriculumData.units.getOrNull(unitIndex)
    val questions = remember(unitIndex) { CurriculumData.jumpTestQuestionsForUnit(unitIndex) }
    val isSpeaking by TuroVoiceManager.isSpeaking.collectAsStateWithLifecycle()

    if (unit == null || questions.isEmpty()) {
        onBack()
        return
    }

    var attemptKey by remember { mutableIntStateOf(0) }
    var stepIndex by remember(attemptKey) { mutableIntStateOf(0) }
    var answerState by remember(attemptKey, stepIndex) { mutableStateOf(JumpAnswerState.NONE) }
    var feedbackHeadline by remember(attemptKey, stepIndex) { mutableStateOf("") }
    var feedbackDetail by remember(attemptKey, stepIndex) { mutableStateOf("") }
    var selectedMcq by remember(attemptKey, stepIndex) { mutableIntStateOf(-1) }
    var selectedTf by remember(attemptKey, stepIndex) { mutableStateOf<Boolean?>(null) }
    var selectedErr by remember(attemptKey, stepIndex) { mutableIntStateOf(-1) }

    var showPassedScreen by remember(attemptKey) { mutableStateOf(false) }
    var showFailedScreen by remember(attemptKey) { mutableStateOf(false) }
    var showExitConfirm by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        onDispose { TuroVoiceManager.stop() }
    }

    BackHandler {
        if (showPassedScreen || showFailedScreen) {
            onBack()
        } else {
            SoundFxManager.playExitWarning(player.soundEnabled)
            showExitConfirm = true
        }
    }

    if (showPassedScreen) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SurfaceWhite)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier.widthIn(max = 520.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                TuroCharacter(
                    mood = TuroMood.CELEBRATING,
                    accessoryId = player.equippedAccessory,
                    accentColor = unit.themeColor,
                    size = 148.dp,
                    reducedMotion = player.reducedMotion
                )
                Text(
                    text = "Unit ${unit.number} Unlocked!",
                    style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = DuoGoldDark,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Perfect score (${questions.size}/${questions.size})! You proved you're ready for ${unit.title}.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = InkSecondary,
                    textAlign = TextAlign.Center
                )
            }
            DuoButton(
                text = "GO TO UNIT ${unit.number}",
                onClick = onBack,
                containerColor = unit.themeColor,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .testTag("jump_test_success_done")
            )
        }
        return
    }

    if (showFailedScreen) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SurfaceWhite)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier.widthIn(max = 520.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                TuroCharacter(
                    mood = TuroMood.CONFUSED,
                    accessoryId = player.equippedAccessory,
                    accentColor = DuoRed,
                    size = 140.dp,
                    reducedMotion = player.reducedMotion
                )
                Text(
                    text = "Almost there!",
                    style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = InkPrimary,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "To jump straight to Unit ${unit.number}, you must answer all ${questions.size} placement questions correctly. Review earlier lessons or try again!",
                    style = MaterialTheme.typography.bodyLarge,
                    color = InkSecondary,
                    textAlign = TextAlign.Center
                )
            }
            Column(
                modifier = Modifier.fillMaxWidth().widthIn(max = 520.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DuoButton(
                    text = "TRY JUMP TEST AGAIN",
                    onClick = {
                        attemptKey++
                    },
                    containerColor = DuoSky,
                    lipColor = DuoSkyDark,
                    modifier = Modifier.fillMaxWidth().testTag("jump_test_retry_button")
                )
                DuoOutlinedButton(
                    text = "BACK TO PATH",
                    onClick = onBack,
                    textColor = InkSecondary,
                    borderColor = DuoGrayBorder,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        return
    }

    val activity = questions[stepIndex]
    val promptText = when (activity) {
        is ChapterActivity.MultipleChoicePuzzle -> activity.question
        is ChapterActivity.TrueFalseChallenge -> activity.statement
        is ChapterActivity.FindTheErrorPuzzle -> activity.scenario
    }

    LaunchedEffect(attemptKey, stepIndex) {
        TuroVoiceManager.speak(context, promptText, player.soundEnabled, slow = false)
    }

    val canCheck = when (activity) {
        is ChapterActivity.MultipleChoicePuzzle -> selectedMcq >= 0
        is ChapterActivity.TrueFalseChallenge -> selectedTf != null
        is ChapterActivity.FindTheErrorPuzzle -> selectedErr >= 0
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
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(
                    onClick = {
                        SoundFxManager.playExitWarning(player.soundEnabled)
                        showExitConfirm = true
                    },
                    modifier = Modifier.size(44.dp).testTag("jump_quiz_close_btn")
                ) {
                    Icon(Icons.Filled.Close, contentDescription = "Exit jump test", tint = InkMuted, modifier = Modifier.size(26.dp))
                }

                DuoProgressBar(
                    progress = (stepIndex + if (answerState == JumpAnswerState.CORRECT) 1 else 0).toFloat() / questions.size.coerceAtLeast(1),
                    fillColor = unit.themeColor,
                    height = 16.dp,
                    modifier = Modifier.weight(1f)
                )

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = DuoSkyTint
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Filled.SkipNext, contentDescription = null, tint = DuoSky, modifier = Modifier.size(16.dp))
                        Text(
                            text = "${stepIndex + 1}/${questions.size}",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = DuoSkyDark,
                            maxLines = 1
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "JUMP TEST • UNLOCK UNIT ${unit.number} (ALL CORRECT)",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = unit.themeColor,
                    maxLines = 2,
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
                        mood = when (answerState) {
                            JumpAnswerState.CORRECT -> TuroMood.CELEBRATING
                            JumpAnswerState.WRONG -> TuroMood.CONFUSED
                            JumpAnswerState.NONE -> if (isSpeaking) TuroMood.TALKING else TuroMood.THINKING
                        },
                        accessoryId = player.equippedAccessory,
                        accentColor = unit.themeColor,
                        size = 74.dp,
                        reducedMotion = player.reducedMotion
                    )
                    DuoSpeechBubble(
                        text = promptText,
                        isSpeaking = isSpeaking,
                        onSpeak = { TuroVoiceManager.speak(context, promptText, enabled = true, slow = false) },
                        onSpeakSlow = { TuroVoiceManager.speak(context, promptText, enabled = true, slow = true) },
                        modifier = Modifier.weight(1f)
                    )
                }

                when (activity) {
                    is ChapterActivity.MultipleChoicePuzzle -> {
                        activity.options.forEachIndexed { oIdx, option ->
                            val isSelected = selectedMcq == oIdx
                            val isLocked = answerState != JumpAnswerState.NONE
                            DuoCard(
                                modifier = Modifier.fillMaxWidth().testTag("jump_mcq_option_$oIdx"),
                                borderColor = when {
                                    answerState == JumpAnswerState.CORRECT && oIdx == activity.correctIndex -> DuoGreen
                                    answerState == JumpAnswerState.WRONG && isSelected -> DuoRed
                                    isSelected -> DuoSky
                                    else -> DuoGrayBorder
                                },
                                containerColor = when {
                                    answerState == JumpAnswerState.CORRECT && oIdx == activity.correctIndex -> DuoGreenTint
                                    answerState == JumpAnswerState.WRONG && isSelected -> DuoRedTint
                                    isSelected -> DuoSkyTint
                                    else -> SurfaceWhite
                                },
                                onClick = if (!isLocked) {
                                    {
                                        SoundFxManager.playTap(player.soundEnabled)
                                        selectedMcq = oIdx
                                    }
                                } else null
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Surface(
                                        modifier = Modifier.size(28.dp),
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isSelected) DuoSky else SoftTintSurface,
                                        border = BorderStroke(1.5.dp, if (isSelected) DuoSky else DuoGrayBorder)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = "${oIdx + 1}",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (isSelected) Color.White else InkMuted
                                            )
                                        }
                                    }
                                    Text(
                                        text = option,
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                        ),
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
                                val isLocked = answerState != JumpAnswerState.NONE
                                DuoCard(
                                    modifier = Modifier.weight(1f).testTag("jump_tf_$label"),
                                    borderColor = if (isSel) DuoSky else DuoGrayBorder,
                                    containerColor = if (isSel) DuoSkyTint else SurfaceWhite,
                                    onClick = if (!isLocked) {
                                        {
                                            SoundFxManager.playTap(player.soundEnabled)
                                            selectedTf = choice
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
                        val isLocked = answerState != JumpAnswerState.NONE
                        activity.clues.forEachIndexed { idx, clue ->
                            val isSelected = selectedErr == idx
                            DuoCard(
                                modifier = Modifier.fillMaxWidth().testTag("jump_error_clue_$idx"),
                                borderColor = when {
                                    answerState == JumpAnswerState.CORRECT && idx == activity.errorIndex -> DuoGreen
                                    answerState == JumpAnswerState.WRONG && isSelected -> DuoRed
                                    isSelected -> DuoSky
                                    else -> DuoGrayBorder
                                },
                                containerColor = when {
                                    answerState == JumpAnswerState.CORRECT && idx == activity.errorIndex -> DuoGreenTint
                                    answerState == JumpAnswerState.WRONG && isSelected -> DuoRedTint
                                    isSelected -> DuoSkyTint
                                    else -> SurfaceWhite
                                },
                                onClick = if (!isLocked) {
                                    {
                                        SoundFxManager.playTap(player.soundEnabled)
                                        selectedErr = idx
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

            if (answerState == JumpAnswerState.NONE) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = SurfaceWhite,
                    border = BorderStroke(1.dp, DuoGrayBorder)
                ) {
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)) {
                        DuoButton(
                            text = "CHECK",
                            onClick = {
                                val isRight = when (activity) {
                                    is ChapterActivity.MultipleChoicePuzzle -> selectedMcq == activity.correctIndex
                                    is ChapterActivity.TrueFalseChallenge -> selectedTf == activity.isTrue
                                    is ChapterActivity.FindTheErrorPuzzle -> selectedErr == activity.errorIndex
                                }
                                if (isRight) {
                                    SoundFxManager.playSuccess(player.soundEnabled)
                                    answerState = JumpAnswerState.CORRECT
                                    feedbackHeadline = "Spot on! (+${activity.xpValue} XP)"
                                    feedbackDetail = when (activity) {
                                        is ChapterActivity.MultipleChoicePuzzle -> activity.explanation
                                        is ChapterActivity.TrueFalseChallenge -> activity.explanation
                                        is ChapterActivity.FindTheErrorPuzzle -> activity.explanation
                                    }
                                    onActivitySolved("jump_${unit.id}_${activity.id}", activity.xpValue)
                                } else {
                                    SoundFxManager.playWrong(player.soundEnabled)
                                    answerState = JumpAnswerState.WRONG
                                    feedbackHeadline = "Missed! All answers must be right"
                                    feedbackDetail = when (activity) {
                                        is ChapterActivity.MultipleChoicePuzzle -> activity.explanation
                                        is ChapterActivity.TrueFalseChallenge -> activity.explanation
                                        is ChapterActivity.FindTheErrorPuzzle -> activity.explanation
                                    }
                                }
                            },
                            enabled = canCheck,
                            containerColor = DuoGreen,
                            lipColor = DuoGreenDark,
                            modifier = Modifier.fillMaxWidth().testTag("jump_check_button")
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = answerState != JumpAnswerState.NONE,
            enter = slideInVertically(initialOffsetY = { it }),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .widthIn(max = 600.dp)
        ) {
            val isCorrect = answerState == JumpAnswerState.CORRECT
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
                            text = feedbackHeadline,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = if (isCorrect) DuoGreenText else DuoRedDark,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (feedbackDetail.isNotBlank()) {
                        Text(
                            text = feedbackDetail,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isCorrect) Color(0xFF2D5E00) else Color(0xFF8A1818)
                        )
                    }
                    DuoButton(
                        text = if (isCorrect) "CONTINUE" else "SEE RESULT",
                        onClick = {
                            if (isCorrect) {
                                if (stepIndex < questions.lastIndex) {
                                    stepIndex++
                                } else {
                                    SoundFxManager.playLevelUp(player.soundEnabled)
                                    onUnlockUnit(unitIndex)
                                    showPassedScreen = true
                                }
                            } else {
                                showFailedScreen = true
                            }
                        },
                        containerColor = if (isCorrect) DuoGreen else DuoRed,
                        lipColor = if (isCorrect) DuoGreenDark else DuoRedDark,
                        modifier = Modifier.fillMaxWidth().testTag("jump_continue_button")
                    )
                }
            }
        }
    }

    if (showExitConfirm) {
        DuoExitConfirmationSheet(
            title = "Quit Jump Test?",
            subtitle = "You'll lose your placement test progress and stay at your current unit.",
            stayButtonText = "KEEP TESTING",
            quitButtonText = "END JUMP TEST",
            equippedAccessory = player.equippedAccessory,
            accentColor = unit.themeColor,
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
