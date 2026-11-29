package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumData
import com.example.data.PlayerProfile
import com.example.firebase.LeaderboardEntryDoc
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoTopResourceBar
import com.example.ui.components.PlayerAvatarBadge
import com.example.ui.theme.AmberStudio
import com.example.ui.theme.DuoGold
import com.example.ui.theme.DuoGoldDark
import com.example.ui.theme.DuoGoldTint
import com.example.ui.theme.DuoGrayBorder
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.DuoGreenText
import com.example.ui.theme.DuoGreenTint
import com.example.ui.theme.DuoPurple
import com.example.ui.theme.DuoPurpleDark
import com.example.ui.theme.DuoRed
import com.example.ui.theme.DuoRedTint
import com.example.ui.theme.DuoSky
import com.example.ui.theme.DuoSkyDark
import com.example.ui.theme.DuoSkyTint
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.SoftTintSurface
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.VioletStudio
import com.example.utils.SoundFxManager
import com.example.utils.TuroVoiceManager

@Composable
fun PracticeHubScreen(
    player: PlayerProfile,
    onPracticeMcqWin: (restoreHeart: Boolean) -> Unit,
    onLaunchChapterReplay: (String) -> Unit,
    onOpenHeartsSheet: () -> Unit
) {
    val context = LocalContext.current
    val practicePool = remember { CurriculumData.allPracticeQuestions() }

    var activeHeartDrillIdx by remember { mutableStateOf<Int?>(null) }
    var selectedHeartOpt by remember { mutableIntStateOf(-1) }
    var heartDrillChecked by remember { mutableStateOf(false) }

    var sprintIdx by remember { mutableIntStateOf(player.puzzlesSolved % practicePool.size.coerceAtLeast(1)) }
    var sprintSelected by remember { mutableIntStateOf(-1) }
    var sprintChecked by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite)) {
        DuoTopResourceBar(
            player = player,
            onHeartsClick = onOpenHeartsSheet
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Practice Hub",
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = InkPrimary
                    )
                    Text(
                        text = "Solve Duolingo-style AI MCQs & 'Why?' drills to earn XP and recover hearts.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkSecondary
                    )
                }
            }

            // Heart Recovery MCQ Drill
            item {
                DuoCard(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                    borderColor = DuoRed.copy(alpha = 0.45f),
                    containerColor = SurfaceWhite
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(48.dp),
                                shape = CircleShape,
                                color = DuoRedTint
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Filled.Favorite, contentDescription = null, tint = DuoRed, modifier = Modifier.size(26.dp))
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Practice to Earn Hearts",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = InkPrimary
                                )
                                Text(
                                    text = "Answer an AI MCQ correctly to restore +1 ❤️ and earn +10 XP",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkSecondary
                                )
                            }
                        }

                        val drillIdx = activeHeartDrillIdx
                        if (drillIdx == null) {
                            DuoButton(
                                text = if (player.hearts < 5) "START HEART MCQ (+1 ❤️)" else "QUICK HEART REVIEW (+10 XP)",
                                onClick = {
                                    SoundFxManager.playTap(player.soundEnabled)
                                    val nextIdx = (player.puzzlesSolved + 3) % practicePool.size.coerceAtLeast(1)
                                    activeHeartDrillIdx = nextIdx
                                    selectedHeartOpt = -1
                                    heartDrillChecked = false
                                    TuroVoiceManager.speak(context, practicePool[nextIdx].question, player.soundEnabled)
                                },
                                containerColor = DuoRed,
                                lipColor = Color(0xFFCC2B2B),
                                modifier = Modifier.fillMaxWidth().testTag("start_heart_drill_button")
                            )
                        } else {
                            val q = practicePool[drillIdx]
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = DuoSkyTint
                                ) {
                                    IconButton(
                                        onClick = { TuroVoiceManager.speak(context, q.question, enabled = true) },
                                        modifier = Modifier.size(38.dp)
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Listen to question", tint = DuoSky, modifier = Modifier.size(20.dp))
                                    }
                                }
                                Text(
                                    text = q.question,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = InkPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            q.options.forEachIndexed { idx, opt ->
                                val isSel = selectedHeartOpt == idx
                                val isRight = idx == q.correctIndex
                                val border = when {
                                    heartDrillChecked && isRight -> DuoGreen
                                    heartDrillChecked && isSel && !isRight -> DuoRed
                                    isSel -> DuoSky
                                    else -> DuoGrayBorder
                                }
                                val bg = when {
                                    heartDrillChecked && isRight -> DuoGreenTint
                                    heartDrillChecked && isSel && !isRight -> DuoRedTint
                                    isSel -> DuoSkyTint
                                    else -> SurfaceWhite
                                }
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = !heartDrillChecked) {
                                            SoundFxManager.playTap(player.soundEnabled)
                                            selectedHeartOpt = idx
                                        },
                                    shape = RoundedCornerShape(14.dp),
                                    color = bg,
                                    border = BorderStroke(2.dp, border)
                                ) {
                                    Text(
                                        text = opt,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                        color = InkPrimary,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }
                            if (heartDrillChecked) {
                                Text(
                                    text = q.explanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (selectedHeartOpt == q.correctIndex) DuoGreenText else DuoRed
                                )
                                val won = selectedHeartOpt == q.correctIndex
                                DuoButton(
                                    text = if (won) "CLAIM +1 ❤️ & +10 XP" else "TRY ANOTHER MCQ",
                                    onClick = {
                                        if (won) {
                                            onPracticeMcqWin(true)
                                            activeHeartDrillIdx = null
                                        } else {
                                            val nextIdx = (drillIdx + 1) % practicePool.size.coerceAtLeast(1)
                                            activeHeartDrillIdx = nextIdx
                                            selectedHeartOpt = -1
                                            heartDrillChecked = false
                                            TuroVoiceManager.speak(context, practicePool[nextIdx].question, player.soundEnabled)
                                        }
                                    },
                                    containerColor = if (won) DuoGreen else DuoSky,
                                    lipColor = if (won) DuoGreenDark else DuoSkyDark,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            } else {
                                DuoButton(
                                    text = "CHECK",
                                    onClick = {
                                        heartDrillChecked = true
                                        if (selectedHeartOpt == q.correctIndex) {
                                            SoundFxManager.playSuccess(player.soundEnabled)
                                        } else {
                                            SoundFxManager.playWrong(player.soundEnabled)
                                        }
                                    },
                                    enabled = selectedHeartOpt >= 0,
                                    containerColor = DuoGreen,
                                    lipColor = DuoGreenDark,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }

            // "Why Does It Happen?" Concept MCQ Sprint
            item {
                val sprintQ = practicePool[sprintIdx % practicePool.size.coerceAtLeast(1)]
                DuoCard(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                    borderColor = DuoSky.copy(alpha = 0.55f),
                    containerColor = SurfaceWhite
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(44.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = DuoSkyTint
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Filled.Quiz, contentDescription = null, tint = DuoSky)
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "\"Why Does It Happen?\" MCQ Sprint",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = InkPrimary
                                )
                                Text(
                                    text = "Unlimited conceptual MCQs • +10 XP per solved question",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DuoSkyDark
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = DuoSkyTint
                            ) {
                                IconButton(
                                    onClick = { TuroVoiceManager.speak(context, sprintQ.question, enabled = true) },
                                    modifier = Modifier.size(38.dp)
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Listen to question", tint = DuoSky, modifier = Modifier.size(20.dp))
                                }
                            }
                            Text(
                                text = sprintQ.question,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = InkPrimary,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        sprintQ.options.forEachIndexed { idx, opt ->
                            val isSel = sprintSelected == idx
                            val isRight = idx == sprintQ.correctIndex
                            val border = when {
                                sprintChecked && isRight -> DuoGreen
                                sprintChecked && isSel && !isRight -> DuoRed
                                isSel -> DuoSky
                                else -> DuoGrayBorder
                            }
                            val bg = when {
                                sprintChecked && isRight -> DuoGreenTint
                                sprintChecked && isSel && !isRight -> DuoRedTint
                                isSel -> DuoSkyTint
                                else -> SurfaceWhite
                            }
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !sprintChecked) {
                                        SoundFxManager.playTap(player.soundEnabled)
                                        sprintSelected = idx
                                    }
                                    .testTag("sprint_mcq_option_$idx"),
                                shape = RoundedCornerShape(14.dp),
                                color = bg,
                                border = BorderStroke(2.dp, border)
                            ) {
                                Text(
                                    text = opt,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    color = InkPrimary,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }

                        if (sprintChecked) {
                            val won = sprintSelected == sprintQ.correctIndex
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (won) DuoGreenTint else DuoRedTint
                            ) {
                                Text(
                                    text = if (won) "Correct! ${sprintQ.explanation}" else "Why: ${sprintQ.explanation}",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                    color = if (won) DuoGreenText else DuoRed,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            DuoButton(
                                text = if (won) "CLAIM +10 XP & NEXT MCQ" else "NEXT MCQ",
                                onClick = {
                                    if (won) onPracticeMcqWin(false)
                                    val nextIdx = (sprintIdx + 1) % practicePool.size.coerceAtLeast(1)
                                    sprintIdx = nextIdx
                                    sprintSelected = -1
                                    sprintChecked = false
                                    TuroVoiceManager.speak(context, practicePool[nextIdx].question, player.soundEnabled)
                                },
                                containerColor = if (won) DuoGreen else DuoSky,
                                lipColor = if (won) DuoGreenDark else DuoSkyDark,
                                modifier = Modifier.fillMaxWidth().testTag("sprint_next_button")
                            )
                        } else {
                            DuoButton(
                                text = "CHECK ANSWER",
                                onClick = {
                                    sprintChecked = true
                                    if (sprintSelected == sprintQ.correctIndex) {
                                        SoundFxManager.playSuccess(player.soundEnabled)
                                    } else {
                                        SoundFxManager.playWrong(player.soundEnabled)
                                    }
                                },
                                enabled = sprintSelected >= 0,
                                containerColor = DuoSky,
                                lipColor = DuoSkyDark,
                                modifier = Modifier.fillMaxWidth().testTag("sprint_check_button")
                            )
                        }
                    }
                }
            }

            // Quick Lesson Replay Card
            item {
                val latestCompleted = player.completedChapters.lastOrNull() ?: CurriculumData.allChapters.first().id
                DuoCard(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                    borderColor = DuoPurple.copy(alpha = 0.5f)
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(44.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFF3E8FF)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Filled.Bolt, contentDescription = null, tint = VioletStudio)
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Lesson Quiz Replay",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = InkPrimary
                                )
                                Text(
                                    text = "Revisit any completed lesson's MCQ & spot-the-bug questions",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                            }
                        }

                        DuoButton(
                            text = "REPLAY LATEST LESSON",
                            onClick = { onLaunchChapterReplay(latestCompleted) },
                            containerColor = DuoPurple,
                            lipColor = DuoPurpleDark,
                            leadingIcon = { Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = Color.White) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LeaguesScreen(
    player: PlayerProfile,
    leaderboard: List<LeaderboardEntryDoc>,
    currentUid: String?,
    onOpenHeartsSheet: () -> Unit
) {
    val leagueTiers = listOf(
        "Bronze" to Color(0xFFCD7F32),
        "Silver" to Color(0xFF94A3B8),
        "Sapphire" to DuoSky,
        "Emerald" to DuoGreen,
        "Diamond" to Color(0xFF38BDF8)
    )
    val currentTierIdx = when {
        player.xp >= 1200 -> 4
        player.xp >= 600 -> 3
        player.xp >= 250 -> 2
        player.xp >= 80 -> 1
        else -> 0
    }
    val currentTier = leagueTiers[currentTierIdx]

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite)) {
        DuoTopResourceBar(
            player = player,
            onHeartsClick = onOpenHeartsSheet
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        leagueTiers.forEachIndexed { idx, (_, color) ->
                            val isCurrent = idx == currentTierIdx
                            Surface(
                                modifier = Modifier.size(if (isCurrent) 58.dp else 44.dp),
                                shape = CircleShape,
                                color = if (idx <= currentTierIdx) color.copy(alpha = 0.16f) else SoftTintSurface,
                                border = BorderStroke(if (isCurrent) 3.dp else 1.dp, if (isCurrent) color else DuoGrayBorder)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.Shield,
                                        contentDescription = null,
                                        tint = if (idx <= currentTierIdx) color else InkMuted,
                                        modifier = Modifier.size(if (isCurrent) 32.dp else 22.dp)
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = "${currentTier.first} League",
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = InkPrimary
                    )
                    Text(
                        text = "Live standings of real ThinkTuro users • Solve MCQs to earn XP!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkSecondary
                    )
                }
            }

            if (leaderboard.isEmpty()) {
                item {
                    DuoCard(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                        borderColor = DuoGrayBorder
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Filled.Group, contentDescription = null, tint = DuoSky, modifier = Modifier.size(30.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Syncing Live Standings...", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = InkPrimary)
                                Text(
                                    text = "Your rank appears automatically as soon as your profile syncs to Firestore. Zero bots — real users only!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                            }
                        }
                    }
                }
            } else {
                itemsIndexed(leaderboard, key = { _, e -> e.userId.ifBlank { e.id } }) { idx, entry ->
                    val rank = idx + 1
                    val isPlayer = currentUid != null && entry.userId == currentUid
                    val isPromo = rank <= 5
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 580.dp)
                            .testTag(if (isPlayer) "league_player_row" else "league_row_$rank"),
                        shape = RoundedCornerShape(16.dp),
                        color = when {
                            isPlayer -> DuoSkyTint
                            isPromo -> DuoGreenTint.copy(alpha = 0.35f)
                            else -> SurfaceWhite
                        },
                        border = BorderStroke(2.dp, if (isPlayer) DuoSky else DuoGrayBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f).padding(end = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "$rank",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = when {
                                        rank == 1 -> DuoGoldDark
                                        isPromo -> DuoGreenText
                                        else -> InkMuted
                                    },
                                    maxLines = 1
                                )
                                PlayerAvatarBadge(
                                    avatarId = entry.avatarId,
                                    accentColorId = entry.accentColorId,
                                    size = 40.dp
                                )
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = if (isPlayer) "${entry.displayName} (You)" else entry.displayName,
                                            style = MaterialTheme.typography.titleMedium.copy(
                                                fontWeight = if (isPlayer) FontWeight.ExtraBold else FontWeight.Bold
                                            ),
                                            color = InkPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f, fill = false)
                                        )
                                        if (entry.founder) {
                                            Surface(
                                                shape = RoundedCornerShape(8.dp),
                                                color = DuoGoldTint,
                                                border = BorderStroke(1.dp, DuoGoldDark)
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Filled.WorkspacePremium,
                                                        contentDescription = "Founder",
                                                        tint = AmberStudio,
                                                        modifier = Modifier.size(12.dp)
                                                    )
                                                    Text(
                                                        text = "FOUNDER",
                                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                                        color = AmberStudio,
                                                        maxLines = 1,
                                                        softWrap = false
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "Lv.${entry.level}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = InkMuted,
                                            maxLines = 1
                                        )
                                        if (isPromo) {
                                            Text(
                                                text = "• Top 5 ▲",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = DuoGreenText,
                                                maxLines = 1
                                            )
                                        }
                                    }
                                }
                            }

                            Text(
                                text = "${entry.xp} XP",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = if (isPlayer) DuoSky else InkSecondary,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }

                if (leaderboard.size <= 1) {
                    item {
                        DuoCard(
                            modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                            borderColor = DuoGrayBorder
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = DuoGreen)
                                Text(
                                    text = "Real Explorers Only — zero fake bots! Invite friends to sign up and compete for the top 5 spots.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
