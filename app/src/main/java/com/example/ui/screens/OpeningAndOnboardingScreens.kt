package com.example.ui.screens

import android.app.Activity
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import androidx.credentials.CredentialManager
import com.example.firebase.onGoogleSignInClicked
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoOutlinedButton
import com.example.ui.components.DuoProgressBar
import com.example.ui.components.DuoSpeechBubble
import com.example.ui.components.PlayerAvatarBadge
import com.example.ui.components.ThinkTuroLogo
import com.example.ui.components.TuroCharacter
import com.example.ui.components.TuroMood
import com.example.ui.components.accentColorFromId
import com.example.ui.theme.DuoGrayBorder
import com.example.ui.theme.DuoGreen
import com.example.ui.theme.DuoGreenDark
import com.example.ui.theme.DuoRed
import com.example.ui.theme.DuoSky
import com.example.ui.theme.DuoSkyTint
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.SoftTintSurface
import com.example.ui.theme.SurfaceWhite
import com.example.utils.SoundFxManager
import com.example.utils.TuroVoiceManager

@Composable
fun OpeningScreen(
    reducedMotion: Boolean,
    onGoogleAuthSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var isSigningIn by remember { mutableStateOf(false) }
    var authError by remember { mutableStateOf<String?>(null) }

    fun launchGoogleAuth() {
        if (context is Activity) {
            SoundFxManager.playTap(true)
            isSigningIn = true
            authError = null
            onGoogleSignInClicked(
                context = context,
                credentialManager = credentialManager,
                onAuthSuccess = {
                    isSigningIn = false
                    onGoogleAuthSuccess()
                },
                onAuthError = { msg ->
                    isSigningIn = false
                    authError = msg
                },
                scope = scope,
                onAuthCancelled = { isSigningIn = false }
            )
        }
    }

    val welcomeLine = "Hi there! I'm Turo — sign up or log in to master AI in 5 minutes a day!"

    Box(modifier = Modifier.fillMaxSize().background(SurfaceWhite)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp)
                .widthIn(max = 540.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(Modifier.height(6.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                ThinkTuroLogo(size = 82.dp, cornerRadius = 22.dp)

                DuoSpeechBubble(
                    text = welcomeLine,
                    onSpeak = { TuroVoiceManager.speak(context, welcomeLine, enabled = true) },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp)
                )

                TuroCharacter(
                    mood = TuroMood.EXCITED,
                    size = 152.dp,
                    reducedMotion = reducedMotion
                )

                Text(
                    text = "ThinkTuro",
                    style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = DuoGreen,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Learn AI like a game. Real XP, real Leagues.",
                    style = MaterialTheme.typography.titleMedium,
                    color = InkSecondary,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(18.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (isSigningIn) {
                    CircularProgressIndicator(modifier = Modifier.size(32.dp), color = DuoSky, strokeWidth = 3.dp)
                    Text(
                        text = "Connecting your Google account...",
                        style = MaterialTheme.typography.labelLarge,
                        color = DuoSky
                    )
                } else {
                    DuoButton(
                        text = "SIGN UP WITH GOOGLE",
                        onClick = { launchGoogleAuth() },
                        containerColor = DuoGreen,
                        lipColor = DuoGreenDark,
                        leadingIcon = { Icon(Icons.Filled.AccountCircle, contentDescription = null, tint = Color.White) },
                        modifier = Modifier.fillMaxWidth().testTag("start_adventure_button")
                    )

                    DuoOutlinedButton(
                        text = "I ALREADY HAVE AN ACCOUNT",
                        onClick = { launchGoogleAuth() },
                        textColor = DuoSky,
                        borderColor = DuoGrayBorder,
                        modifier = Modifier.fillMaxWidth().testTag("opening_google_signin_button")
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Filled.Lock, contentDescription = null, tint = InkMuted, modifier = Modifier.size(14.dp))
                    Text(
                        text = "Account required to save XP, Streaks & Leagues.",
                        style = MaterialTheme.typography.labelSmall,
                        color = InkMuted,
                        textAlign = TextAlign.Center
                    )
                }

                authError?.let { err ->
                    Text(err, style = MaterialTheme.typography.labelSmall, color = DuoRed, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    initialDisplayName: String,
    reducedMotion: Boolean,
    onFinishOnboarding: (
        name: String,
        goal: String,
        level: String,
        interest: String,
        style: String,
        avatarId: String,
        accentId: String
    ) -> Unit
) {
    val context = LocalContext.current
    var step by remember { mutableIntStateOf(0) }
    var name by remember(initialDisplayName) { mutableStateOf(initialDisplayName.take(24)) }
    var goal by remember { mutableStateOf("Understand how AI really works") }
    var level by remember { mutableStateOf("Total Beginner (Zero jargon!)") }
    var interest by remember { mutableStateOf("Creative Tools & LLMs") }
    var style by remember { mutableStateOf("Interactive MCQs & Why? Drills") }
    var avatarId by remember { mutableStateOf("astro") }
    var accentId by remember { mutableStateOf("cyan") }

    val turoLine = when (step) {
        0 -> "Hi! What should I call you on your AI adventure?"
        1 -> "Awesome, ${name.ifBlank { "Explorer" }}! Why are you learning AI?"
        2 -> "How much AI experience do you already have?"
        3 -> "Which AI topic excites you most?"
        4 -> "How do you learn best?"
        else -> "Pick your Explorer badge and let's start Unit 1!"
    }

    val turoMood = when (step) {
        0 -> TuroMood.SURPRISED
        1, 2 -> TuroMood.TALKING
        3, 4 -> TuroMood.THINKING
        else -> TuroMood.EXCITED
    }

    Box(modifier = Modifier.fillMaxSize().background(SurfaceWhite)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 20.dp, vertical = 14.dp)
                .widthIn(max = 560.dp)
                .align(Alignment.TopCenter),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (step > 0) {
                    IconButton(onClick = { step-- }, modifier = Modifier.size(40.dp)) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = InkMuted)
                    }
                } else {
                    ThinkTuroLogo(size = 36.dp, cornerRadius = 10.dp, withHaloFrame = false)
                }

                DuoProgressBar(
                    progress = (step + 1) / 6f,
                    fillColor = DuoGreen,
                    height = 16.dp,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TuroCharacter(
                    mood = turoMood,
                    accentColor = accentColorFromId(accentId),
                    size = 78.dp,
                    reducedMotion = reducedMotion
                )
                DuoSpeechBubble(
                    text = turoLine,
                    onSpeak = { TuroVoiceManager.speak(context, turoLine, enabled = true) },
                    modifier = Modifier.weight(1f)
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                AnimatedContent(targetState = step, label = "onboarding_step") { currentStep ->
                    when (currentStep) {
                        0 -> {
                            OutlinedTextField(
                                value = name,
                                onValueChange = { if (it.length <= 24) name = it },
                                label = { Text("Your Explorer Name") },
                                placeholder = { Text("e.g., Saksham, Maya, Aarav", color = InkMuted) },
                                singleLine = true,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("onboarding_name_input"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = DuoSky,
                                    unfocusedBorderColor = DuoGrayBorder,
                                    focusedContainerColor = SurfaceWhite,
                                    unfocusedContainerColor = SurfaceWhite,
                                    focusedTextColor = InkPrimary,
                                    unfocusedTextColor = InkPrimary
                                )
                            )
                        }

                        1 -> ChoiceList(
                            options = listOf(
                                "Understand how AI really works",
                                "Build cool AI apps & projects",
                                "Level up for school or career",
                                "Just curious about the future"
                            ),
                            selected = goal,
                            onSelect = { goal = it }
                        )

                        2 -> ChoiceList(
                            options = listOf(
                                "Total Beginner (Zero jargon!)",
                                "Curious Explorer (Tried AI tools)",
                                "Tech Tinkerer (Know basic code)",
                                "Fast Refresher (Want challenges)"
                            ),
                            selected = level,
                            onSelect = { level = it }
                        )

                        3 -> ChoiceList(
                            options = listOf(
                                "Creative Tools & LLMs",
                                "Games & Smart Robots",
                                "Data Mysteries & Science",
                                "AI Ethics & Future Society"
                            ),
                            selected = interest,
                            onSelect = { interest = it }
                        )

                        4 -> ChoiceList(
                            options = listOf(
                                "Interactive MCQs & Why? Drills",
                                "Spot-the-Error Challenges",
                                "Visual Diagrams & Analogies",
                                "A Mix of Everything"
                            ),
                            selected = style,
                            onSelect = { style = it }
                        )

                        else -> {
                            DuoCard(borderColor = DuoGrayBorder) {
                                Column(
                                    modifier = Modifier.padding(18.dp),
                                    verticalArrangement = Arrangement.spacedBy(14.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        PlayerAvatarBadge(avatarId = avatarId, accentColorId = accentId, size = 76.dp)
                                    }
                                    Text("Choose Emblem", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = InkPrimary)
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        listOf("astro", "spark", "nebula", "circuit", "nova", "scholar").forEach { id ->
                                            Surface(
                                                modifier = Modifier.clickable { avatarId = id }.size(54.dp),
                                                shape = CircleShape,
                                                color = if (avatarId == id) DuoSkyTint else SoftTintSurface,
                                                border = BorderStroke(
                                                    width = if (avatarId == id) 2.5.dp else 1.5.dp,
                                                    color = if (avatarId == id) DuoSky else DuoGrayBorder
                                                )
                                            ) {
                                                Box(contentAlignment = Alignment.Center) {
                                                    PlayerAvatarBadge(avatarId = id, accentColorId = accentId, size = 42.dp)
                                                }
                                            }
                                        }
                                    }

                                    Text("Accent Color", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = InkPrimary)
                                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                        listOf("cyan", "teal", "amber", "violet", "coral").forEach { cId ->
                                            val c = accentColorFromId(cId)
                                            Surface(
                                                modifier = Modifier.size(44.dp).clickable { accentId = cId },
                                                shape = CircleShape,
                                                color = c,
                                                border = BorderStroke(if (accentId == cId) 3.dp else 0.dp, InkPrimary)
                                            ) {
                                                if (accentId == cId) {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Icon(Icons.Filled.Check, contentDescription = "Selected", tint = Color.White)
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            DuoButton(
                text = if (step < 5) "CONTINUE" else "START LEARNING",
                onClick = {
                    if (step < 5) {
                        step++
                    } else {
                        onFinishOnboarding(
                            name.ifBlank { "Explorer" },
                            goal,
                            level,
                            interest,
                            style,
                            avatarId,
                            accentId
                        )
                    }
                },
                containerColor = DuoGreen,
                lipColor = DuoGreenDark,
                modifier = Modifier.fillMaxWidth().testTag("onboarding_next_button")
            )
        }
    }
}

@Composable
private fun ChoiceList(
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        options.forEach { option ->
            val isSelected = option == selected
            DuoCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = if (isSelected) DuoSky else DuoGrayBorder,
                containerColor = if (isSelected) DuoSkyTint else SurfaceWhite,
                onClick = { onSelect(option) }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = option,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        ),
                        color = if (isSelected) DuoSky else InkPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    if (isSelected) {
                        Icon(Icons.Filled.Check, contentDescription = "Selected", tint = DuoSky)
                    }
                }
            }
        }
    }
}
