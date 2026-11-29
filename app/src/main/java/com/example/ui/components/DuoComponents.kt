package com.example.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.PlayerProfile
import com.example.ui.theme.DuoGrayBorder
import com.example.ui.theme.DuoGrayDisabled
import com.example.ui.theme.DuoGrayDisabledText
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.DuoOrange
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

fun darkenColor(color: Color, factor: Float = 0.78f): Color {
    return Color(
        red = (color.red * factor).coerceIn(0f, 1f),
        green = (color.green * factor).coerceIn(0f, 1f),
        blue = (color.blue * factor).coerceIn(0f, 1f),
        alpha = color.alpha
    )
}

/**
 * Signature Duolingo 3D-lipped tactile button that grows cleanly if labels wrap — never clipping text.
 */
@Composable
fun DuoButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = DuoGreen,
    lipColor: Color = darkenColor(containerColor, 0.76f),
    contentColor: Color = Color.White,
    enabled: Boolean = true,
    height: Dp = 52.dp,
    cornerRadius: Dp = 16.dp,
    maxLines: Int = 2,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val lipHeight = 4.dp
    val topPadding by animateDpAsState(if (pressed && enabled) lipHeight else 0.dp, label = "duo_btn_press")
    val bottomLip = if (enabled) {
        if (pressed) 0.dp else lipHeight
    } else {
        0.dp
    }

    val activeFace = if (enabled) containerColor else DuoGrayDisabled
    val activeText = if (enabled) contentColor else DuoGrayDisabledText

    Box(
        modifier = modifier
            .height(IntrinsicSize.Min)
            .heightIn(min = height + lipHeight)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = onClick
            )
    ) {
        if (enabled && bottomLip > 0.dp) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .padding(top = lipHeight)
                    .clip(RoundedCornerShape(cornerRadius))
                    .background(lipColor)
            )
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = height)
                .padding(top = topPadding, bottom = if (pressed && enabled) 0.dp else lipHeight),
            shape = RoundedCornerShape(cornerRadius),
            color = activeFace
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (leadingIcon != null) {
                    leadingIcon()
                    Spacer(Modifier.size(8.dp))
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = activeText,
                    textAlign = TextAlign.Center,
                    maxLines = maxLines,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun DuoOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    textColor: Color = DuoSky,
    borderColor: Color = DuoGrayBorder,
    height: Dp = 50.dp,
    maxLines: Int = 2,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val lip = 3.dp
    val topShift by animateDpAsState(if (pressed) lip else 0.dp, label = "duo_out_press")

    Box(
        modifier = modifier
            .height(IntrinsicSize.Min)
            .heightIn(min = height + lip)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
    ) {
        if (!pressed) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .padding(top = lip)
                    .clip(RoundedCornerShape(16.dp))
                    .background(borderColor)
            )
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = height)
                .padding(top = topShift, bottom = if (pressed) 0.dp else lip),
            shape = RoundedCornerShape(16.dp),
            color = SurfaceWhite,
            border = BorderStroke(2.dp, borderColor)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (leadingIcon != null) {
                    leadingIcon()
                    Spacer(Modifier.size(8.dp))
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = textColor,
                    textAlign = TextAlign.Center,
                    maxLines = maxLines,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun DuoCard(
    modifier: Modifier = Modifier,
    borderColor: Color = DuoGrayBorder,
    containerColor: Color = SurfaceWhite,
    cornerRadius: Dp = 18.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val clickMod = if (onClick != null) modifier.clickable(onClick = onClick) else modifier
    Box(modifier = clickMod) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 3.dp)
                .clip(RoundedCornerShape(cornerRadius))
                .background(borderColor)
        )
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 3.dp),
            shape = RoundedCornerShape(cornerRadius),
            color = containerColor,
            border = BorderStroke(2.dp, borderColor)
        ) {
            content()
        }
    }
}

/**
 * Chunky Duolingo progress bar with inner glossy highlight strip.
 */
@Composable
fun DuoProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    fillColor: Color = DuoGreen,
    trackColor: Color = Color(0xFFE5E5E5),
    height: Dp = 16.dp
) {
    val animProgress by animateFloatAsState(progress.coerceIn(0f, 1f), label = "duo_progress")
    Box(
        modifier = modifier
            .height(height)
            .clip(CircleShape)
            .background(trackColor)
    ) {
        if (animProgress > 0.02f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animProgress)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(fillColor)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp, vertical = 3.dp)
                        .height((height * 0.28f).coerceAtLeast(3.dp))
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.34f))
                )
            }
        }
    }
}

/**
 * Crisp Duolingo-style speech bubble beside Turo, with optional voice playback & slow replay buttons.
 */
@Composable
fun DuoSpeechBubble(
    text: String,
    modifier: Modifier = Modifier,
    borderColor: Color = DuoGrayBorder,
    containerColor: Color = SurfaceWhite,
    isSpeaking: Boolean = false,
    onSpeak: (() -> Unit)? = null,
    onSpeakSlow: (() -> Unit)? = null
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = containerColor,
        border = BorderStroke(2.dp, if (isSpeaking) DuoSky else borderColor)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (onSpeak != null) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSpeaking) DuoSky else DuoSkyTint
                    ) {
                        IconButton(
                            onClick = onSpeak,
                            modifier = Modifier
                                .size(38.dp)
                                .minimumInteractiveComponentSize()
                                .testTag("turo_speak_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Listen to Turo",
                                tint = if (isSpeaking) Color.White else DuoSky,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                    color = InkPrimary,
                    modifier = Modifier.weight(1f)
                )
            }

            if (onSpeakSlow != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = SoftTintSurface,
                        border = BorderStroke(1.dp, DuoGrayBorder),
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onSpeakSlow)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.SlowMotionVideo,
                                contentDescription = "Listen slowly",
                                tint = DuoSky,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "Slow voice",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = DuoSkyDark,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Duolingo-style "Wait, don't go!" lesson exit confirmation modal sheet with quick reason chips.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DuoExitConfirmationSheet(
    title: String = "Wait, don't go!",
    subtitle: String = "You'll lose your progress from this session if you leave now.",
    stayButtonText: String = "KEEP LEARNING",
    quitButtonText: String = "END SESSION",
    equippedAccessory: String = "starter_visor",
    accentColor: Color = DuoSky,
    reducedMotion: Boolean = false,
    onStay: () -> Unit,
    onConfirmQuit: () -> Unit
) {
    val reasons = listOf("Too hard", "Need a break", "Short on time", "Just exploring")
    var selectedReason by remember { mutableStateOf<String?>(null) }

    ModalBottomSheet(
        onDismissRequest = onStay,
        containerColor = SurfaceWhite,
        contentColor = InkPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp)
                .padding(bottom = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TuroCharacter(
                mood = TuroMood.CONFUSED,
                accessoryId = equippedAccessory,
                accentColor = accentColor,
                size = 96.dp,
                reducedMotion = reducedMotion
            )
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = InkPrimary,
                textAlign = TextAlign.Center
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = InkSecondary,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Why are you leaving? (optional)",
                style = MaterialTheme.typography.labelMedium,
                color = InkMuted
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                reasons.forEach { reason ->
                    val active = selectedReason == reason
                    FilterChip(
                        selected = active,
                        onClick = { selectedReason = if (active) null else reason },
                        label = { Text(reason, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = DuoSkyTint,
                            selectedLabelColor = DuoSkyDark,
                            containerColor = SoftTintSurface,
                            labelColor = InkSecondary
                        )
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            DuoButton(
                text = stayButtonText,
                onClick = onStay,
                containerColor = DuoGreen,
                lipColor = DuoGreenDark,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("exit_sheet_stay_button")
            )

            TextButton(
                onClick = onConfirmQuit,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("exit_sheet_quit_button")
            ) {
                Text(
                    text = quitButtonText,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = DuoRedDark
                )
            }
        }
    }
}

/**
 * Exact Duolingo-style Top Resource Strip: Official Logo + Streak + Gems + Hearts.
 */
@Composable
fun DuoTopResourceBar(
    player: PlayerProfile,
    onLogoClick: (() -> Unit)? = null,
    onHeartsClick: () -> Unit,
    onStreakClick: () -> Unit = {},
    onGemsClick: () -> Unit = {}
) {
    Column(modifier = Modifier.fillMaxWidth().background(SurfaceWhite)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 620.dp)
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = if (onLogoClick != null) Modifier.clickable(onClick = onLogoClick) else Modifier
            ) {
                ThinkTuroLogo(
                    size = 36.dp,
                    cornerRadius = 10.dp,
                    withHaloFrame = false
                )
            }

            // Streak
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onStreakClick)
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = "Day streak",
                    tint = if (player.streakCount > 0) DuoOrange else InkMuted,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = "${player.streakCount}",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = if (player.streakCount > 0) DuoOrange else InkMuted,
                    maxLines = 1,
                    softWrap = false
                )
            }

            // Gems
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onGemsClick)
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Diamond,
                    contentDescription = "AI Gems",
                    tint = DuoSky,
                    modifier = Modifier.size(21.dp)
                )
                Text(
                    text = "${player.stardust}",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = DuoSky,
                    maxLines = 1,
                    softWrap = false
                )
            }

            // Hearts
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onHeartsClick)
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Hearts",
                    tint = if (player.hearts > 0) DuoRed else InkMuted,
                    modifier = Modifier.size(21.dp)
                )
                Text(
                    text = "${player.hearts}",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = if (player.hearts > 0) DuoRed else InkMuted,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
        HorizontalDivider(thickness = 2.dp, color = DuoGrayBorder)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeartsBottomSheet(
    hearts: Int,
    gems: Int,
    onPracticeToEarnHeart: () -> Unit,
    onRefillWithGems: () -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = SurfaceWhite,
        contentColor = InkPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp)
                .padding(bottom = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(5) { idx ->
                    Icon(
                        imageVector = Icons.Filled.Favorite,
                        contentDescription = null,
                        tint = if (idx < hearts) DuoRed else DuoGrayBorder,
                        modifier = Modifier.size(34.dp)
                    )
                }
            }
            Text(
                text = if (hearts == 5) "Your hearts are full!" else "You have $hearts of 5 hearts",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = InkPrimary,
                textAlign = TextAlign.Center
            )
            Text(
                text = "You lose a heart for wrong answers during a lesson. Practice AI MCQs anytime to earn hearts back for free!",
                style = MaterialTheme.typography.bodyMedium,
                color = InkSecondary,
                textAlign = TextAlign.Center
            )

            if (hearts < 5) {
                DuoButton(
                    text = "PRACTICE TO EARN +1 ❤️",
                    onClick = {
                        onDismiss()
                        onPracticeToEarnHeart()
                    },
                    containerColor = DuoSky,
                    lipColor = DuoSkyDark,
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Filled.Bolt, contentDescription = null, tint = Color.White) }
                )

                DuoOutlinedButton(
                    text = "REFILL HEARTS (20 GEMS)",
                    onClick = {
                        onRefillWithGems()
                        onDismiss()
                    },
                    textColor = if (gems >= 20) DuoRed else InkMuted,
                    borderColor = if (gems >= 20) DuoRedTint else DuoGrayBorder,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                DuoButton(
                    text = "KEEP LEARNING",
                    onClick = onDismiss,
                    containerColor = DuoGreen,
                    lipColor = DuoGreenDark,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
