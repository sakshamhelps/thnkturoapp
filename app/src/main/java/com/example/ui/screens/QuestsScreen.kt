package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.unit.dp
import com.example.data.PlayerProfile
import com.example.data.QuestDefinition
import com.example.data.QuestsAndRewardsCatalog
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoProgressBar
import com.example.ui.components.DuoTopResourceBar
import com.example.ui.components.TuroCharacter
import com.example.ui.components.TuroMood
import com.example.ui.components.accentColorFromId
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
import com.example.ui.theme.DuoSky
import com.example.ui.theme.DuoSkyDark
import com.example.ui.theme.DuoSkyTint
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.SoftTintSurface
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.VioletTint

@Composable
fun QuestsScreen(
    player: PlayerProfile,
    onClaimQuest: (String) -> Unit,
    onUnlockOrEquipAccessory: (String) -> Unit,
    onOpenHeartsSheet: () -> Unit = {},
    onOpenTuro: () -> Unit = {}
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Quests", "Badges", "Turo Shop")

    Column(modifier = Modifier.fillMaxSize().background(SurfaceWhite)) {
        DuoTopResourceBar(
            player = player,
            onLogoClick = onOpenTuro,
            onHeartsClick = onOpenHeartsSheet
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                // Monthly Quest Challenge Banner (Exact Duolingo style)
                Surface(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                    shape = RoundedCornerShape(20.dp),
                    color = DuoPurple
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color.White.copy(alpha = 0.24f)
                            ) {
                                Text(
                                    text = "MONTHLY CHALLENGE",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = "Turo's AI Quest Log",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = Color.White
                            )
                            Text(
                                text = "Complete quests to unlock treasure chests & Turo gear!",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                        Spacer(Modifier.size(10.dp))
                        Icon(
                            imageVector = Icons.Filled.CardGiftcard,
                            contentDescription = null,
                            tint = DuoGold,
                            modifier = Modifier.size(44.dp)
                        )
                    }
                }
            }

            // Segmented Tabs
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = SoftTintSurface,
                    border = BorderStroke(2.dp, DuoGrayBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        tabs.forEachIndexed { idx, label ->
                            val active = selectedTab == idx
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { selectedTab = idx }
                                    .testTag("quests_tab_$idx"),
                                shape = RoundedCornerShape(12.dp),
                                color = if (active) SurfaceWhite else Color.Transparent,
                                border = if (active) BorderStroke(1.5.dp, DuoSky) else null
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = if (active) DuoSky else InkSecondary,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }

            when (selectedTab) {
                0 -> {
                    val daily = QuestsAndRewardsCatalog.quests.filter { it.questType == "DAILY" }
                    val weekly = QuestsAndRewardsCatalog.quests.filter { it.questType == "WEEKLY" }
                    val milestones = QuestsAndRewardsCatalog.quests.filter { it.questType == "MILESTONE" || it.questType == "SPECIAL" }

                    item { SectionHeader("Daily Quests", InkPrimary) }
                    items(daily, key = { it.id }) { def ->
                        QuestCard(def = def, player = player, onClaim = { onClaimQuest(def.id) })
                    }

                    item { SectionHeader("Weekly Quests", InkPrimary) }
                    items(weekly, key = { it.id }) { def ->
                        QuestCard(def = def, player = player, onClaim = { onClaimQuest(def.id) })
                    }

                    item { SectionHeader("Milestones", InkPrimary) }
                    items(milestones, key = { it.id }) { def ->
                        QuestCard(def = def, player = player, onClaim = { onClaimQuest(def.id) })
                    }
                }

                1 -> {
                    items(QuestsAndRewardsCatalog.achievements, key = { it.id }) { ach ->
                        val unlocked = player.unlockedAchievements[ach.id]
                        DuoCard(
                            modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                            borderColor = if (unlocked != null) DuoGoldDark else DuoGrayBorder,
                            containerColor = if (unlocked != null) DuoGoldTint.copy(alpha = 0.4f) else SurfaceWhite
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Surface(
                                    modifier = Modifier.size(46.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (unlocked != null) DuoGold else SoftTintSurface
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = if (unlocked != null) Icons.Filled.EmojiEvents else Icons.Filled.Bolt,
                                            contentDescription = null,
                                            tint = if (unlocked != null) Color.White else InkMuted
                                        )
                                    }
                                }
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(ach.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = InkPrimary)
                                    Text(ach.description, style = MaterialTheme.typography.bodyMedium, color = InkSecondary)
                                    Text(
                                        text = if (unlocked != null) "Unlocked • ${unlocked.unlockedDateKey}" else "+${ach.rewardStardust} Gems",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = if (unlocked != null) DuoGreenText else DuoSky
                                    )
                                }
                            }
                        }
                    }
                }

                else -> {
                    item {
                        DuoCard(
                            modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                            borderColor = DuoGrayBorder
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Surface(shape = CircleShape, color = VioletTint) {
                                    TuroCharacter(
                                        mood = TuroMood.EXCITED,
                                        accessoryId = player.equippedAccessory,
                                        accentColor = accentColorFromId(player.accentColorId),
                                        size = 90.dp,
                                        reducedMotion = player.reducedMotion
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Turo Gem Shop", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = InkPrimary)
                                    Text(
                                        "Unlock signature cosmic outfits for Turo using your earned Gems.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = InkSecondary
                                    )
                                }
                            }
                        }
                    }

                    items(QuestsAndRewardsCatalog.accessories, key = { it.id }) { acc ->
                        val owned = player.unlockedAccessories.contains(acc.id)
                        val equipped = player.equippedAccessory == acc.id
                        DuoCard(
                            modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
                            borderColor = if (equipped) DuoGreen else DuoGrayBorder
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(acc.name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = InkPrimary)
                                    Text(acc.description, style = MaterialTheme.typography.bodyMedium, color = InkSecondary)
                                }
                                Spacer(Modifier.size(12.dp))
                                DuoButton(
                                    text = when {
                                        equipped -> "EQUIPPED"
                                        owned -> "EQUIP"
                                        else -> "${acc.stardustCost} 💎"
                                    },
                                    onClick = { onUnlockOrEquipAccessory(acc.id) },
                                    enabled = !equipped,
                                    containerColor = when {
                                        equipped -> DuoGreenTint
                                        owned -> DuoSky
                                        else -> DuoGold
                                    },
                                    lipColor = when {
                                        equipped -> DuoGreen
                                        owned -> DuoSkyDark
                                        else -> DuoGoldDark
                                    },
                                    contentColor = if (equipped) DuoGreenText else if (owned) Color.White else Color(0xFF5C4300),
                                    height = 42.dp,
                                    maxLines = 1,
                                    modifier = Modifier.widthIn(min = 104.dp, max = 140.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, color: Color) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
        color = color,
        modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp).padding(top = 4.dp)
    )
}

@Composable
private fun QuestCard(
    def: QuestDefinition,
    player: PlayerProfile,
    onClaim: () -> Unit
) {
    val rec = player.quests[def.id]
    val progress = rec?.progress ?: 0
    val target = def.target
    val claimed = rec?.claimed ?: false
    val ready = progress >= target && !claimed

    DuoCard(
        modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
        borderColor = if (ready) DuoGoldDark else DuoGrayBorder,
        containerColor = if (ready) DuoGoldTint.copy(alpha = 0.35f) else SurfaceWhite
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(def.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = InkPrimary)
                    Text(def.description, style = MaterialTheme.typography.bodyMedium, color = InkSecondary)
                }
                Spacer(Modifier.size(10.dp))
                Surface(
                    modifier = Modifier.size(44.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = if (claimed) DuoGreenTint else if (ready) DuoGold else DuoSkyTint
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (claimed) Icons.Filled.CheckCircle else Icons.Filled.CardGiftcard,
                            contentDescription = null,
                            tint = if (claimed) DuoGreenText else if (ready) Color.White else DuoSky
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DuoProgressBar(
                    progress = progress.toFloat() / target.coerceAtLeast(1),
                    fillColor = if (progress >= target) DuoGreen else DuoGold,
                    height = 14.dp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "$progress/$target",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = InkSecondary
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Filled.Diamond, contentDescription = null, tint = DuoSky, modifier = Modifier.size(16.dp))
                    Text(
                        text = "+${def.rewardStardust} Gems",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = AmberStudio
                    )
                }
                if (ready) {
                    DuoButton(
                        text = "CLAIM",
                        onClick = onClaim,
                        containerColor = DuoGreen,
                        lipColor = DuoGreenDark,
                        height = 40.dp,
                        modifier = Modifier.testTag("claim_quest_${def.id}")
                    )
                }
            }
        }
    }
}
