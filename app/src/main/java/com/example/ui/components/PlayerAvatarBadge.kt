package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.ui.theme.AmberStudio
import com.example.ui.theme.AmberTint
import com.example.ui.theme.BrandCobalt
import com.example.ui.theme.BrandCobaltTint
import com.example.ui.theme.CoralStudio
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.SoftTintSurface
import com.example.ui.theme.StudioCanvas
import com.example.ui.theme.SubtleBorder
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TealStudio
import com.example.ui.theme.TealTint
import com.example.ui.theme.VioletStudio
import com.example.ui.theme.VioletTint
import com.example.viewmodel.RewardCelebrationEvent

fun accentColorFromId(id: String): Color = when (id) {
    "amber" -> AmberStudio
    "teal" -> TealStudio
    "violet" -> VioletStudio
    "coral" -> CoralStudio
    else -> BrandCobalt
}

fun avatarIconFromId(id: String): ImageVector = when (id) {
    "spark" -> Icons.Filled.Bolt
    "nebula" -> Icons.Filled.AutoAwesome
    "circuit" -> Icons.Filled.Memory
    "nova" -> Icons.Filled.Explore
    "scholar" -> Icons.Filled.School
    else -> Icons.Filled.RocketLaunch
}

@Composable
fun PlayerAvatarBadge(
    avatarId: String,
    accentColorId: String,
    size: Dp = 48.dp,
    modifier: Modifier = Modifier
) {
    val accent = accentColorFromId(accentColorId)
    val icon = avatarIconFromId(avatarId)
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = accent.copy(alpha = 0.12f),
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.65f))
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = "Explorer avatar $avatarId",
                tint = accent,
                modifier = Modifier.size(size * 0.54f)
            )
        }
    }
}

/**
 * Clean, bright studio canvas with subtle soft atmospheric ambient washes.
 */
@Composable
fun CosmicStarfieldBackground(
    reducedMotion: Boolean = false,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        drawRect(color = Color.White)
    }
}

@Composable
fun RewardCelebrationDialog(
    event: RewardCelebrationEvent,
    accessoryId: String,
    reducedMotion: Boolean,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = SurfaceWhite,
            border = BorderStroke(1.dp, SubtleBorder),
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(shape = CircleShape, color = AmberTint) {
                    TuroCharacter(
                        mood = TuroMood.CELEBRATING,
                        accessoryId = accessoryId,
                        accentColor = GoldAccent,
                        size = 104.dp,
                        reducedMotion = reducedMotion,
                        modifier = Modifier.padding(6.dp)
                    )
                }
                Text(
                    text = event.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = InkPrimary,
                    textAlign = TextAlign.Center
                )
                AnimatedVisibility(visible = event.leveledUpTo != null) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AmberTint,
                        border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = "LEVEL UP! Now Level ${event.leveledUpTo}",
                            style = MaterialTheme.typography.labelLarge,
                            color = AmberStudio,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (event.xpGained > 0) {
                        Surface(shape = RoundedCornerShape(14.dp), color = BrandCobaltTint) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Filled.Bolt, contentDescription = null, tint = BrandCobalt, modifier = Modifier.size(18.dp))
                                Text("+${event.xpGained} XP", style = MaterialTheme.typography.labelLarge, color = BrandCobalt, maxLines = 1)
                            }
                        }
                    }
                    if (event.stardustGained > 0) {
                        Surface(shape = RoundedCornerShape(14.dp), color = AmberTint) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = AmberStudio, modifier = Modifier.size(18.dp))
                                Text("+${event.stardustGained} Gems", style = MaterialTheme.typography.labelLarge, color = AmberStudio, maxLines = 1)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
                DuoButton(
                    text = "KEEP EXPLORING",
                    onClick = onDismiss,
                    containerColor = BrandCobalt,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("celebration_continue_button")
                )
            }
        }
    }
}
