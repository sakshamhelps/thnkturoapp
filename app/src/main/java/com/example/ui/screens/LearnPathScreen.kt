package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Chapter
import com.example.data.CurriculumData
import com.example.data.DateUtils
import com.example.data.PlayerProfile
import com.example.data.WorldUnit
import com.example.ui.components.ConceptDiagramCanvas
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoOutlinedButton
import com.example.ui.components.DuoTopResourceBar
import com.example.ui.components.TuroCharacter
import com.example.ui.components.TuroMood
import com.example.ui.components.darkenColor
import com.example.ui.theme.AmberStudio
import com.example.ui.theme.DuoGold
import com.example.ui.theme.DuoGoldDark
import com.example.ui.theme.DuoGoldTint
import com.example.ui.theme.DuoGrayBorder
import com.example.ui.theme.DuoGrayDisabled
import com.example.ui.theme.DuoGrayDisabledText
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.DuoGreenText
import com.example.ui.theme.DuoGreenTint
import com.example.ui.theme.DuoSky
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.VioletStudio
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnPathScreen(
    player: PlayerProfile,
    scrollToUnitIndex: Int? = null,
    onConsumedScrollToUnit: () -> Unit = {},
    onContinueChapter: (String) -> Unit,
    onStartUnitJumpTest: (Int) -> Unit,
    onClaimDailyReward: () -> Unit,
    onOpenHeartsSheet: () -> Unit,
    onOpenFinalQuest: () -> Unit,
    onOpenGraduation: () -> Unit,
    onOpenCreatorEra: () -> Unit,
    onShowLockedMessage: (String) -> Unit
) {
    val units = CurriculumData.units
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val nextChapter = CurriculumData.nextUnfinishedChapter(player.completedChapters)
    val canStartFinalQuest = CurriculumData.canStartFinalQuest(player.completedUnits)
    val dailyChestReady = player.lastDailyRewardDate != DateUtils.todayKey()

    var selectedChapterModal by remember { mutableStateOf<Pair<Chapter, WorldUnit>?>(null) }
    var guidebookUnit by remember { mutableStateOf<WorldUnit?>(null) }
    var showSectionJumpSheet by remember { mutableStateOf(false) }

    LaunchedEffect(scrollToUnitIndex) {
        if (scrollToUnitIndex != null && scrollToUnitIndex in units.indices) {
            listState.animateScrollToItem(scrollToUnitIndex)
            onConsumedScrollToUnit()
        }
    }

    val activeHeaderUnit by remember(units, listState) {
        derivedStateOf {
            val idx = listState.firstVisibleItemIndex.coerceIn(0, units.lastIndex)
            units[idx]
        }
    }

    val infinite = rememberInfiniteTransition(label = "path_bounce")
    val floatOffset by infinite.animateFloat(
        initialValue = -5f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(tween(900, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "start_pill_bounce"
    )

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite)) {
        DuoTopResourceBar(
            player = player,
            onLogoClick = { showSectionJumpSheet = true },
            onHeartsClick = onOpenHeartsSheet
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            StickyUnitBanner(
                unit = activeHeaderUnit,
                onBannerClick = { showSectionJumpSheet = true },
                onOpenGuidebook = { guidebookUnit = activeHeaderUnit },
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 580.dp)
                    .testTag("sticky_unit_banner")
            )
        }

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            itemsIndexed(units, key = { _, u -> u.id }) { uIdx, unit ->
                val unitUnlocked = CurriculumData.isUnitUnlocked(
                    unitIndex = uIdx,
                    completedUnits = player.completedUnits,
                    unlockedUpToUnitIndex = player.unlockedUpToUnitIndex
                )

                Column(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (uIdx > 0) {
                        UnitDividerHeader(
                            unit = unit,
                            unlocked = unitUnlocked,
                            onJumpHere = {
                                if (unitUnlocked) {
                                    scope.launch { listState.animateScrollToItem(uIdx) }
                                } else {
                                    onStartUnitJumpTest(uIdx)
                                }
                            },
                            onOpenGuidebook = { guidebookUnit = unit }
                        )
                        Spacer(Modifier.height(16.dp))
                    }

                    if (uIdx == 0 && dailyChestReady) {
                        DailyChestBanner(onClaim = onClaimDailyReward)
                        Spacer(Modifier.height(14.dp))
                    }

                    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                        val isCompactWidth = maxWidth < 380.dp
                        val sCurveOffsets = if (isCompactWidth) {
                            listOf(0.dp, (-34).dp, (-46).dp, (-14).dp, 30.dp, 42.dp)
                        } else {
                            listOf(0.dp, (-50).dp, (-66).dp, (-20).dp, 44.dp, 62.dp)
                        }
                        val turoMood = when {
                            !unitUnlocked -> TuroMood.SLEEPING
                            uIdx % 2 == 0 -> TuroMood.EXCITED
                            else -> TuroMood.TALKING
                        }
                        val turoSize = if (isCompactWidth) 78.dp else 92.dp

                        Box(
                            modifier = Modifier
                                .align(if (uIdx % 2 == 0) Alignment.CenterEnd else Alignment.CenterStart)
                                .padding(horizontal = 4.dp)
                                .clickable { guidebookUnit = unit }
                        ) {
                            TuroCharacter(
                                mood = turoMood,
                                accessoryId = player.equippedAccessory,
                                accentColor = unit.themeColor,
                                size = turoSize,
                                reducedMotion = player.reducedMotion
                            )
                        }

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(22.dp)
                        ) {
                            unit.chapters.forEachIndexed { cIdx, chapter ->
                                val chUnlocked = CurriculumData.isChapterUnlocked(
                                    chapter = chapter,
                                    completedChapters = player.completedChapters,
                                    completedUnits = player.completedUnits,
                                    unlockedUpToUnitIndex = player.unlockedUpToUnitIndex
                                )
                                val chCompleted = player.completedChapters.contains(chapter.id)
                                val isCurrentActive = chapter.id == nextChapter.id && !player.graduated
                                val xOffset = sCurveOffsets[cIdx % sCurveOffsets.size]

                                Box(
                                    modifier = Modifier.offset(x = xOffset),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        if (isCurrentActive) {
                                            Surface(
                                                modifier = Modifier
                                                    .offset(y = (if (player.reducedMotion) 0f else floatOffset).dp)
                                                    .padding(bottom = 6.dp),
                                                shape = RoundedCornerShape(12.dp),
                                                color = SurfaceWhite,
                                                border = BorderStroke(2.dp, DuoGrayBorder),
                                                shadowElevation = 3.dp
                                            ) {
                                                Text(
                                                    text = "START",
                                                    style = MaterialTheme.typography.labelLarge.copy(
                                                        fontWeight = FontWeight.ExtraBold,
                                                        letterSpacing = 0.8.sp
                                                    ),
                                                    color = unit.themeColor,
                                                    maxLines = 1,
                                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                                                )
                                            }
                                        }

                                        SteppingStoneNode(
                                            chapter = chapter,
                                            unitColor = unit.themeColor,
                                            unlocked = chUnlocked,
                                            completed = chCompleted,
                                            isActive = isCurrentActive,
                                            onClick = {
                                                if (chUnlocked) {
                                                    selectedChapterModal = chapter to unit
                                                } else if (!unitUnlocked) {
                                                    onShowLockedMessage("Pass the Unit ${unit.number} Jump Test or finish earlier lessons!")
                                                } else {
                                                    onShowLockedMessage("Complete the previous lesson in Unit ${unit.number} to unlock '${chapter.title}'!")
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(14.dp))
                }
            }

            item {
                DuoCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 580.dp)
                        .padding(vertical = 8.dp),
                    borderColor = if (canStartFinalQuest) DuoGoldDark else DuoGrayBorder,
                    containerColor = if (canStartFinalQuest) DuoGoldTint else SurfaceWhite
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(64.dp),
                            shape = CircleShape,
                            color = if (canStartFinalQuest) DuoGold else DuoGrayDisabled
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (canStartFinalQuest) Icons.Filled.WorkspacePremium else Icons.Filled.Lock,
                                    contentDescription = null,
                                    tint = if (canStartFinalQuest) Color.White else DuoGrayDisabledText,
                                    modifier = Modifier.size(34.dp)
                                )
                            }
                        }
                        Text(
                            text = if (player.graduated) "AI Master Graduated!" else "Final AI Trophy Quest",
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = InkPrimary,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = when {
                                player.graduated -> "All ${units.size} units mastered! Visit your Graduation Ceremony or explore the AI Creator Era."
                                canStartFinalQuest -> "All ${units.size} units cleared! Pass the Final Quest to earn your ThinkTuro Certificate."
                                else -> "Complete all ${units.size} AI units (${player.completedUnits.size}/${units.size} done) to unlock the Final Trophy!"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary,
                            textAlign = TextAlign.Center
                        )
                        if (canStartFinalQuest && !player.graduated) {
                            DuoButton(
                                text = "START FINAL QUEST",
                                onClick = onOpenFinalQuest,
                                containerColor = DuoGold,
                                lipColor = DuoGoldDark,
                                contentColor = Color(0xFF5C4300),
                                modifier = Modifier.fillMaxWidth().testTag("launch_final_quest_button")
                            )
                        } else if (player.graduated) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                DuoButton(
                                    text = "Creator Era",
                                    onClick = onOpenCreatorEra,
                                    containerColor = VioletStudio,
                                    modifier = Modifier.weight(1f)
                                )
                                DuoButton(
                                    text = "Ceremony",
                                    onClick = onOpenGraduation,
                                    containerColor = DuoGold,
                                    contentColor = Color(0xFF5C4300),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(72.dp))
            }
        }
    }

    selectedChapterModal?.let { (chapter, unit) ->
        val completed = player.completedChapters.contains(chapter.id)
        ModalBottomSheet(
            onDismissRequest = { selectedChapterModal = null },
            containerColor = unit.themeColor,
            contentColor = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 30.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (chapter.isBossChapter) "UNIT ${unit.number} BOSS QUIZ" else "UNIT ${unit.number} • LESSON ${chapter.number}",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = Color.White.copy(alpha = 0.88f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = chapter.title,
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = Color.White
                )
                Text(
                    text = chapter.subtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.92f)
                )
                Text(
                    text = "${chapter.activities.size} MCQ & Why? questions • ${if (completed) "Practice Replay" else "Up to +${chapter.xpReward} XP"}",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Spacer(Modifier.height(6.dp))
                DuoButton(
                    text = if (completed) "PRACTICE MCQS" else "START +${chapter.xpReward} XP",
                    onClick = {
                        selectedChapterModal = null
                        onContinueChapter(chapter.id)
                    },
                    containerColor = Color.White,
                    lipColor = Color(0xFFDDE4EB),
                    contentColor = unit.themeColor,
                    modifier = Modifier.fillMaxWidth().testTag("continue_adventure_button")
                )
            }
        }
    }

    if (showSectionJumpSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSectionJumpSheet = false },
            containerColor = SurfaceWhite,
            contentColor = InkPrimary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "JUMP TO ANY SECTION OR UNIT",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = DuoSky
                )
                Text(
                    text = "${player.completedChapters.size}/${CurriculumData.allChapters.size} lessons • ${units.size} AI Worlds • Pass a 4-question test with 100% accuracy to unlock any locked unit!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkSecondary
                )
                units.forEachIndexed { uIdx, unit ->
                    val unlocked = CurriculumData.isUnitUnlocked(
                        unitIndex = uIdx,
                        completedUnits = player.completedUnits,
                        unlockedUpToUnitIndex = player.unlockedUpToUnitIndex
                    )
                    val completedCount = unit.chapters.count { player.completedChapters.contains(it.id) }
                    DuoCard(
                        modifier = Modifier.fillMaxWidth().testTag("jump_unit_${unit.id}"),
                        borderColor = if (unlocked) unit.themeColor else DuoGrayBorder,
                        containerColor = SurfaceWhite,
                        onClick = {
                            showSectionJumpSheet = false
                            if (unlocked) {
                                scope.launch { listState.animateScrollToItem(uIdx) }
                            } else {
                                onStartUnitJumpTest(uIdx)
                            }
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f).padding(end = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = "UNIT ${unit.number} • $completedCount/${unit.chapters.size} lessons",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = unit.themeColor,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = unit.title,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = InkPrimary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = unit.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (unlocked) unit.themeColor else DuoSky
                            ) {
                                Text(
                                    text = if (unlocked) "OPEN" else "JUMP TEST",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = Color.White,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    guidebookUnit?.let { unit ->
        ModalBottomSheet(
            onDismissRequest = { guidebookUnit = null },
            containerColor = SurfaceWhite,
            contentColor = InkPrimary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 22.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "UNIT ${unit.number} GUIDEBOOK",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = unit.themeColor
                )
                Text(
                    text = unit.title,
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = InkPrimary
                )
                Text(
                    text = unit.learningGoal,
                    style = MaterialTheme.typography.bodyLarge,
                    color = InkSecondary
                )
                unit.guidebookNotes.forEachIndexed { index, note ->
                    if (index == 0) {
                        ConceptDiagramCanvas(
                            diagramType = note.diagramType,
                            accentColor = unit.themeColor,
                            reducedMotion = player.reducedMotion
                        )
                    }
                    DuoCard(borderColor = DuoGrayBorder) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = note.title,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = unit.themeColor
                            )
                            Text(
                                text = note.keyTakeaway,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = InkPrimary
                            )
                            Text(
                                text = "Analogy: ${note.everydayAnalogy}",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StickyUnitBanner(
    unit: WorldUnit,
    onBannerClick: () -> Unit,
    onOpenGuidebook: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lip = darkenColor(unit.themeColor, 0.78f)
    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 4.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(lip)
        )
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 4.dp)
                .clickable(onClick = onBannerClick),
            shape = RoundedCornerShape(18.dp),
            color = unit.themeColor
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f).padding(end = 10.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "UNIT ${unit.number} • SWITCH SECTION",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = Color.White.copy(alpha = 0.92f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = "Jump to section or unit",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        text = unit.title,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = Color.White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = lip.copy(alpha = 0.65f),
                    border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.35f))
                ) {
                    IconButton(
                        onClick = onOpenGuidebook,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = "Open Unit Guidebook",
                            tint = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun UnitDividerHeader(
    unit: WorldUnit,
    unlocked: Boolean,
    onJumpHere: () -> Unit,
    onOpenGuidebook: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(modifier = Modifier.weight(1f).height(2.dp).background(DuoGrayBorder))
            Text(
                text = "UNIT ${unit.number}: ${unit.title.uppercase()}",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = if (unlocked) unit.themeColor else InkMuted,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.widthIn(max = 220.dp)
            )
            Box(modifier = Modifier.weight(1f).height(2.dp).background(DuoGrayBorder))
        }
        StickyUnitBanner(
            unit = unit,
            onBannerClick = onJumpHere,
            onOpenGuidebook = onOpenGuidebook,
            modifier = Modifier.fillMaxWidth()
        )
        if (!unlocked) {
            DuoOutlinedButton(
                text = "JUMP HERE? TEST TO UNLOCK",
                onClick = onJumpHere,
                textColor = unit.themeColor,
                borderColor = unit.themeColor.copy(alpha = 0.45f),
                leadingIcon = { Icon(Icons.Filled.SkipNext, contentDescription = null, tint = unit.themeColor) },
                modifier = Modifier.fillMaxWidth().testTag("jump_here_unit_${unit.number}")
            )
        }
    }
}

@Composable
private fun DailyChestBanner(onClaim: () -> Unit) {
    DuoCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = DuoGoldDark,
        containerColor = DuoGoldTint,
        onClick = onClaim
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .testTag("claim_daily_reward_button"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f).padding(end = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    modifier = Modifier.size(42.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = DuoGold
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.CardGiftcard, contentDescription = null, tint = Color.White)
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Daily Gem Chest Ready!",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = InkPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Tap to claim +25 Gems (solve MCQs for XP!)",
                        style = MaterialTheme.typography.bodySmall,
                        color = AmberStudio,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = AmberStudio)
        }
    }
}

@Composable
private fun SteppingStoneNode(
    chapter: Chapter,
    unitColor: Color,
    unlocked: Boolean,
    completed: Boolean,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val faceColor = when {
        completed -> DuoGold
        unlocked -> unitColor
        else -> DuoGrayDisabled
    }
    val lipColor = when {
        completed -> DuoGoldDark
        unlocked -> darkenColor(unitColor, 0.74f)
        else -> Color(0xFFCFCFCF)
    }
    val iconTint = if (unlocked || completed) Color.White else DuoGrayDisabledText
    val icon = when {
        completed -> Icons.Filled.Check
        chapter.isBossChapter && unlocked -> Icons.Filled.EmojiEvents
        unlocked -> Icons.Filled.Star
        else -> Icons.Filled.Lock
    }

    val nodeSize = 72.dp
    val ringSize = 90.dp

    Box(
        modifier = Modifier
            .size(if (isActive) ringSize else nodeSize + 8.dp)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .testTag("chapter_node_${chapter.id}"),
        contentAlignment = Alignment.Center
    ) {
        if (isActive) {
            Canvas(modifier = Modifier.size(ringSize)) {
                drawArc(
                    color = unitColor.copy(alpha = 0.25f),
                    startAngle = 0f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round),
                    size = Size(size.width, size.height)
                )
                drawArc(
                    color = unitColor,
                    startAngle = -90f,
                    sweepAngle = 210f,
                    useCenter = false,
                    style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round),
                    size = Size(size.width, size.height)
                )
            }
        }

        Box(
            modifier = Modifier.size(width = nodeSize, height = nodeSize + 6.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            if (!pressed) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .size(nodeSize)
                        .clip(CircleShape)
                        .background(lipColor)
                )
            }
            Surface(
                modifier = Modifier
                    .padding(top = if (pressed) 5.dp else 0.dp)
                    .size(nodeSize),
                shape = CircleShape,
                color = faceColor
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawOval(
                            color = Color.White.copy(alpha = 0.2f),
                            topLeft = Offset(size.width * 0.2f, size.height * 0.1f),
                            size = Size(size.width * 0.6f, size.height * 0.26f)
                        )
                    }
                    Icon(
                        imageVector = if (isActive) Icons.Filled.PlayArrow else icon,
                        contentDescription = chapter.title,
                        tint = iconTint,
                        modifier = Modifier.size(if (isActive) 34.dp else 30.dp)
                    )
                }
            }
        }
    }
}
