package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Games
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.credentials.CredentialManager
import com.example.data.CurriculumData
import com.example.data.FounderRegistry
import com.example.data.LevelUtils
import com.example.data.PlayerProfile
import com.example.data.QuestsAndRewardsCatalog
import com.example.ui.components.CosmicStarfieldBackground
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoTopResourceBar
import com.example.ui.components.PlayerAvatarBadge
import com.example.ui.components.ThinkTuroLogo
import com.example.ui.components.accentColorFromId
import com.example.ui.theme.AmberStudio
import com.example.ui.theme.AmberTint
import com.example.ui.theme.BrandCobalt
import com.example.ui.theme.BrandCobaltTint
import com.example.ui.theme.CoralStudio
import com.example.ui.theme.DuoGold
import com.example.ui.theme.DuoGoldDark
import com.example.ui.theme.DuoGrayBorder
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.DuoSky
import com.example.ui.theme.EmeraldStudio
import com.example.ui.theme.EmeraldTint
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.HeroSlate
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.SoftTintSurface
import com.example.ui.theme.StrongBorder
import com.example.ui.theme.SubtleBorder
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TealStudio
import com.example.ui.theme.VioletStudio
import com.example.ui.theme.VioletTint
import com.example.viewmodel.SyncBannerState
import com.google.firebase.auth.FirebaseUser
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun ProfileScreen(
    player: PlayerProfile,
    firebaseUser: FirebaseUser?,
    syncState: SyncBannerState,
    onUpdateIdentity: (displayName: String, avatarId: String, accentColorId: String) -> Unit,
    onOpenCertificate: () -> Unit,
    onOpenFinalQuest: () -> Unit,
    onOpenCreatorEra: () -> Unit,
    onOpenSettings: () -> Unit,
    onShowNotice: (String) -> Unit,
    onOpenHeartsSheet: () -> Unit = {}
) {
    var showEditIdentity by remember { mutableStateOf(false) }

    val (xpInLevel, xpNeeded) = LevelUtils.xpProgressInCurrentLevel(player.xp)
    val accent = accentColorFromId(player.accentColorId)
    val isFounder = FounderRegistry.isFounderEmail(firebaseUser?.email)

    Column(modifier = Modifier.fillMaxSize()) {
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
                Row(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Profile",
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = InkPrimary
                    )
                    Surface(
                        shape = CircleShape,
                        color = SurfaceWhite,
                        border = BorderStroke(2.dp, DuoGrayBorder)
                    ) {
                        IconButton(
                            onClick = onOpenSettings,
                            modifier = Modifier
                                .size(46.dp)
                                .testTag("open_settings_button")
                        ) {
                            Icon(Icons.Filled.Settings, contentDescription = "Open Settings", tint = InkSecondary)
                        }
                    }
                }
            }

        // Player Identity Card
        item {
            Surface(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                shape = RoundedCornerShape(22.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, SubtleBorder),
                shadowElevation = 2.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.weight(1f).padding(end = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            PlayerAvatarBadge(
                                avatarId = player.avatarId,
                                accentColorId = player.accentColorId,
                                size = 58.dp
                            )
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = player.displayName,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = InkPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (isFounder) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = AmberTint,
                                        border = BorderStroke(1.dp, GoldAccent)
                                    ) {
                                        Text(
                                            text = "FOUNDER • ${FounderRegistry.FOUNDER_NAME}",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                            color = AmberStudio,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = "Lv.${player.level} • ${LevelUtils.rankTitleForLevel(player.level)}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = accent,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (player.interestArea.isNotBlank()) {
                                    Text(
                                        text = "Focus: ${player.interestArea}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = InkMuted,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                        IconButton(
                            onClick = { showEditIdentity = true },
                            modifier = Modifier.size(48.dp).testTag("edit_identity_button")
                        ) {
                            Icon(Icons.Filled.Edit, contentDescription = "Edit avatar and name", tint = BrandCobalt)
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("${player.xp} Total XP", style = MaterialTheme.typography.labelMedium, color = BrandCobalt)
                            Text("$xpInLevel / $xpNeeded XP to Lv.${player.level + 1}", style = MaterialTheme.typography.labelSmall, color = InkMuted)
                        }
                        LinearProgressIndicator(
                            progress = { (xpInLevel.toFloat() / xpNeeded.coerceAtLeast(1)).coerceIn(0f, 1f) },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                            color = accent,
                            trackColor = SoftTintSurface
                        )
                    }
                }
            }
        }

        // Google Cloud Sync Status Card (Authenticated Account Required)
        item {
            Surface(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                shape = RoundedCornerShape(20.dp),
                color = EmeraldTint,
                border = BorderStroke(1.dp, EmeraldStudio.copy(alpha = 0.35f))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CloudDone,
                            contentDescription = null,
                            tint = EmeraldStudio
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Google Cloud Sync Active",
                                style = MaterialTheme.typography.titleMedium,
                                color = InkPrimary
                            )
                            Text(
                                text = "Signed in as ${firebaseUser?.email ?: "Google Explorer"}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkSecondary
                            )
                        }
                    }
                    if (syncState is SyncBannerState.SyncError) {
                        Text(syncState.message, style = MaterialTheme.typography.labelSmall, color = AmberStudio)
                    }
                }
            }
        }

        // Streak & 7-Day Activity Strip
        item {
            Surface(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                border = BorderStroke(1.dp, SubtleBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, tint = Color(0xFFF97316))
                            Text("Streak History", style = MaterialTheme.typography.titleLarge, color = InkPrimary)
                        }
                        Text(
                            text = "Best: ${player.longestStreak}d",
                            style = MaterialTheme.typography.labelMedium,
                            color = AmberStudio
                        )
                    }

                    val recentDays = remember(player.streakHistory) {
                        val fmtKey = SimpleDateFormat("yyyy-MM-dd", Locale.US)
                        val fmtDay = SimpleDateFormat("EE", Locale.US)
                        (6 downTo 0).map { offset ->
                            val cal = Calendar.getInstance()
                            cal.add(Calendar.DAY_OF_YEAR, -offset)
                            val key = fmtKey.format(cal.time)
                            val label = fmtDay.format(cal.time).take(2)
                            Triple(key, label, player.streakHistory.contains(key))
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        recentDays.forEach { (_, dayLabel, active) ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    modifier = Modifier.size(36.dp),
                                    shape = CircleShape,
                                    color = if (active) Color(0xFFFFEDD5) else SoftTintSurface,
                                    border = BorderStroke(1.dp, if (active) Color(0xFFF97316) else SubtleBorder)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = if (active) Icons.Filled.LocalFireDepartment else Icons.Filled.CalendarMonth,
                                            contentDescription = null,
                                            tint = if (active) Color(0xFFEA580C) else InkMuted,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Text(dayLabel, style = MaterialTheme.typography.labelSmall, color = if (active) AmberStudio else InkMuted)
                            }
                        }
                    }
                }
            }
        }

        // Learning Statistics 2x2 Grid
        item {
            Column(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Learning Statistics", style = MaterialTheme.typography.titleLarge, color = InkPrimary)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatTile(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Filled.Public,
                        label = "Units Done",
                        value = "${player.completedUnits.size}/${CurriculumData.units.size}",
                        tint = BrandCobalt
                    )
                    StatTile(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Filled.MenuBook,
                        label = "Lessons Done",
                        value = "${player.completedChapters.size}/${CurriculumData.allChapters.size}",
                        tint = TealStudio
                    )
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatTile(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Filled.Extension,
                        label = "MCQs Solved",
                        value = "${player.puzzlesSolved}",
                        tint = VioletStudio
                    )
                    StatTile(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Filled.LocalFireDepartment,
                        label = "Day Streak",
                        value = "${player.streakCount}d",
                        tint = AmberStudio
                    )
                }
            }
        }

        // Certificate Collection
        item {
            val cert = player.certificates.firstOrNull()
            val canStartFinal = CurriculumData.canStartFinalQuest(player.completedUnits)
            Surface(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                shape = RoundedCornerShape(20.dp),
                color = if (cert != null) AmberTint else SurfaceWhite,
                border = BorderStroke(1.dp, if (cert != null) GoldAccent else SubtleBorder)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(
                            Icons.Filled.WorkspacePremium,
                            contentDescription = null,
                            tint = if (cert != null) AmberStudio else InkMuted,
                            modifier = Modifier.size(28.dp)
                        )
                        Text("Certificate Collection", style = MaterialTheme.typography.titleLarge, color = InkPrimary)
                    }
                    if (cert != null) {
                        Text(
                            text = "${cert.courseTitle} • ${cert.certificateNumber}",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                            color = AmberStudio
                        )
                        Text(
                            text = "Earned on ${cert.completionDateDisplay}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = onOpenCertificate,
                                modifier = Modifier.weight(1f).height(48.dp).testTag("view_certificate_button"),
                                colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = HeroSlate),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Certificate", fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            if (player.creatorEraUnlocked) {
                                OutlinedButton(
                                    onClick = onOpenCreatorEra,
                                    modifier = Modifier.weight(1f).height(48.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(containerColor = SurfaceWhite),
                                    border = BorderStroke(1.dp, VioletStudio),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = VioletStudio, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.size(4.dp))
                                    Text("Creator Era", color = VioletStudio, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        }
                    } else if (canStartFinal) {
                        Text(
                            text = "All ${CurriculumData.units.size} Worlds complete! Complete the Final Quest to unlock your personalized ThinkTuro Certificate.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                        Button(
                            onClick = onOpenFinalQuest,
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = HeroSlate),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Enter Final Quest", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Text(
                            text = "Conquer all ${CurriculumData.units.size} AI Worlds and the Final Quest to earn your personalized completion certificate.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkMuted
                        )
                    }
                }
            }
        }

        // Achievements Preview Gallery
        item {
            Column(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Achievements (${player.unlockedAchievements.size}/${QuestsAndRewardsCatalog.achievements.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = InkPrimary
                )
                QuestsAndRewardsCatalog.achievements.forEach { ach ->
                    val unlocked = player.unlockedAchievements.containsKey(ach.id)
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, if (unlocked) GoldAccent.copy(alpha = 0.6f) else SubtleBorder)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(40.dp),
                                shape = RoundedCornerShape(10.dp),
                                color = if (unlocked) AmberTint else SoftTintSurface
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (unlocked) Icons.Filled.EmojiEvents else Icons.Filled.Lock,
                                        contentDescription = null,
                                        tint = if (unlocked) AmberStudio else InkMuted
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(ach.title, style = MaterialTheme.typography.titleMedium, color = if (unlocked) InkPrimary else InkSecondary)
                                Text(ach.description, style = MaterialTheme.typography.bodyMedium, color = InkMuted)
                            }
                            if (unlocked) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Unlocked", tint = EmeraldStudio)
                            }
                        }
                    }
                }
            }
        }
        }
    }

    if (showEditIdentity) {
        EditIdentityDialog(
            initialName = player.displayName,
            initialAvatarId = player.avatarId,
            initialAccentId = player.accentColorId,
            onDismiss = { showEditIdentity = false },
            onSave = { name, av, acc ->
                onUpdateIdentity(name, av, acc)
                showEditIdentity = false
            }
        )
    }
}

@Composable
private fun StatTile(
    modifier: Modifier,
    icon: ImageVector,
    label: String,
    value: String,
    tint: Color
) {
    DuoCard(
        modifier = modifier,
        borderColor = DuoGrayBorder,
        containerColor = SurfaceWhite,
        cornerRadius = 18.dp
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(24.dp))
            Text(value, style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold), color = InkPrimary, maxLines = 1)
            Text(label, style = MaterialTheme.typography.labelMedium, color = InkSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EditIdentityDialog(
    initialName: String,
    initialAvatarId: String,
    initialAccentId: String,
    onDismiss: () -> Unit,
    onSave: (String, String, String) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var avatarId by remember { mutableStateOf(initialAvatarId) }
    var accentId by remember { mutableStateOf(initialAccentId) }

    val avatars = listOf("astro", "spark", "nebula", "circuit", "nova", "scholar")
    val accents = listOf("cyan" to BrandCobalt, "teal" to TealStudio, "amber" to AmberStudio, "violet" to VioletStudio, "coral" to CoralStudio)

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = SurfaceWhite,
            border = BorderStroke(1.dp, SubtleBorder)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("Customize Explorer", style = MaterialTheme.typography.headlineMedium, color = InkPrimary)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    PlayerAvatarBadge(avatarId = avatarId, accentColorId = accentId, size = 56.dp)
                    OutlinedTextField(
                        value = name,
                        onValueChange = { if (it.length <= 30) name = it },
                        label = { Text("Display Name") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = BrandCobalt,
                            unfocusedBorderColor = StrongBorder,
                            focusedTextColor = InkPrimary,
                            unfocusedTextColor = InkPrimary
                        )
                    )
                }

                Text("Avatar Icon", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    avatars.forEach { av ->
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { avatarId = av }
                                .padding(2.dp)
                        ) {
                            PlayerAvatarBadge(
                                avatarId = av,
                                accentColorId = if (avatarId == av) accentId else "cyan",
                                size = 44.dp
                            )
                        }
                    }
                }

                Text("Accent Color", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    accents.forEach { (id, color) ->
                        Surface(
                            modifier = Modifier
                                .size(34.dp)
                                .clickable { accentId = id },
                            shape = CircleShape,
                            color = color,
                            border = BorderStroke(if (accentId == id) 3.dp else 1.dp, InkPrimary)
                        ) {}
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancel", color = InkMuted) }
                    Button(
                        onClick = { onSave(name, avatarId, accentId) },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandCobalt, contentColor = Color.White)
                    ) {
                        Text("Save", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    player: PlayerProfile,
    firebaseUser: FirebaseUser?,
    onUpdateSettings: (
        soundEnabled: Boolean?,
        musicEnabled: Boolean?,
        reducedMotion: Boolean?,
        notificationsEnabled: Boolean?,
        languageCode: String?
    ) -> Unit,
    onSignOut: (CredentialManager) -> Unit,
    onDeleteAccount: () -> Unit,
    onShowNotice: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        CosmicStarfieldBackground(reducedMotion = player.reducedMotion)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(48.dp).testTag("settings_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = InkPrimary)
                }
                Text("Settings & Account", style = MaterialTheme.typography.headlineMedium, color = InkPrimary)
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, SubtleBorder)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("Audio & Accessibility", style = MaterialTheme.typography.titleLarge, color = InkPrimary)
                            SettingToggleRow(
                                label = "Sound & Turo Voice",
                                subtitle = "Fun chimes and Turo speaking questions aloud",
                                checked = player.soundEnabled,
                                testTag = "toggle_sound",
                                onCheckedChange = { onUpdateSettings(it, null, null, null, null) }
                            )
                            SettingToggleRow(
                                label = "Ambient Audio Preference",
                                subtitle = "Store cosmic soundscape preference",
                                checked = player.musicEnabled,
                                testTag = "toggle_music",
                                onCheckedChange = { onUpdateSettings(null, it, null, null, null) }
                            )
                            SettingToggleRow(
                                label = "Reduced Motion",
                                subtitle = "Calm animations for Turo and transitions",
                                checked = player.reducedMotion,
                                testTag = "toggle_reduced_motion",
                                onCheckedChange = { onUpdateSettings(null, null, it, null, null) }
                            )
                            SettingToggleRow(
                                label = "Daily Learning Reminders",
                                subtitle = "Keep streak reminder preference active",
                                checked = player.notificationsEnabled,
                                testTag = "toggle_notifications",
                                onCheckedChange = { onUpdateSettings(null, null, null, it, null) }
                            )
                        }
                    }
                }

                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, SubtleBorder)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Filled.Language, contentDescription = null, tint = TealStudio)
                                Text("Language Preference", style = MaterialTheme.typography.titleLarge, color = InkPrimary)
                            }
                            Text(
                                text = "Curriculum copy uses resource-backed keys ready for full localization.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkSecondary
                            )
                            @OptIn(ExperimentalLayoutApi::class)
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                listOf("en" to "English", "es" to "Español (Soon)", "fr" to "Français (Soon)").forEach { (code, label) ->
                                    FilterChip(
                                        selected = player.languageCode == code,
                                        onClick = {
                                            onUpdateSettings(null, null, null, null, code)
                                            if (code != "en") {
                                                onShowNotice("Saved preference ($label). Core English curriculum active.")
                                            }
                                        },
                                        label = { Text(label, maxLines = 1) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = BrandCobalt,
                                            selectedLabelColor = Color.White,
                                            containerColor = SoftTintSurface,
                                            labelColor = InkSecondary
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, SubtleBorder)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("Account Management", style = MaterialTheme.typography.titleLarge, color = InkPrimary)
                            Text(
                                text = "Signed in as: ${firebaseUser?.email ?: firebaseUser?.uid ?: "Google Account"}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = EmeraldStudio
                            )
                            if (FounderRegistry.isFounderEmail(firebaseUser?.email)) {
                                Text(
                                    text = "Verified Founder Account (${FounderRegistry.FOUNDER_NAME})",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = AmberStudio
                                )
                            }
                            OutlinedButton(
                                onClick = { onSignOut(credentialManager) },
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("sign_out_button"),
                                border = BorderStroke(1.dp, AmberStudio)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, tint = AmberStudio)
                                Spacer(Modifier.size(8.dp))
                                Text("Sign Out of ThinkTuro", color = AmberStudio)
                            }

                            OutlinedButton(
                                onClick = { showDeleteConfirm = true },
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("delete_account_button"),
                                border = BorderStroke(1.dp, CoralStudio)
                            ) {
                                Icon(Icons.Filled.DeleteForever, contentDescription = null, tint = CoralStudio)
                                Spacer(Modifier.size(8.dp))
                                Text("Reset Progress & Delete Account", color = CoralStudio)
                            }
                        }
                    }
                }

                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = SurfaceWhite,
                        border = BorderStroke(1.dp, SubtleBorder)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                ThinkTuroLogo(size = 44.dp, cornerRadius = 12.dp)
                                Column {
                                    Text("ThinkTuro", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                                    Text("Founder: ${FounderRegistry.FOUNDER_NAME}", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = BrandCobalt)
                                    Text("Version 1.0 • Gamified AI Learning", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                                }
                            }
                            Text(
                                text = "ThinkTuro certificates celebrate curriculum mastery and are educational recognitions rather than accredited degrees.",
                                style = MaterialTheme.typography.labelSmall,
                                color = InkMuted
                            )
                        }
                    }
                }
            }
        }
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            containerColor = SurfaceWhite,
            titleContentColor = InkPrimary,
            textContentColor = InkSecondary,
            title = { Text("Delete Account & Progress?") },
            text = { Text("This clears all saved local and Firestore progress, streaks, quests, and certificates. This action cannot be undone.") },
            confirmButton = {
                Button(
                    onClick = {
                        showDeleteConfirm = false
                        onDeleteAccount()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CoralStudio, contentColor = Color.White)
                ) {
                    Text("Delete Everything", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text("Cancel", color = BrandCobalt)
                }
            }
        )
    }
}

@Composable
private fun SettingToggleRow(
    label: String,
    subtitle: String,
    checked: Boolean,
    testTag: String,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(label, style = MaterialTheme.typography.titleMedium, color = InkPrimary)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = InkSecondary)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag),
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = BrandCobalt,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = StrongBorder
            )
        )
    }
}
