package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.MidnightAbyss
import com.example.ui.theme.OrbitalIndigo
import com.example.ui.theme.PlasmaViolet
import com.example.ui.theme.SolarAmber
import com.example.ui.theme.StarlightCyan
import com.example.ui.theme.TealAurora
import com.example.ui.theme.WarmGold
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

enum class TuroMood {
    IDLE,
    TALKING,
    THINKING,
    EXCITED,
    CONFUSED,
    CELEBRATING,
    SURPRISED,
    SLEEPING,
    WALKING,
    PROUD
}

@Composable
fun TuroCharacter(
    mood: TuroMood = TuroMood.IDLE,
    accessoryId: String = "starter_visor",
    accentColor: Color = StarlightCyan,
    size: Dp = 140.dp,
    reducedMotion: Boolean = false,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "turo_anim")

    val hoverPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(if (mood == TuroMood.EXCITED || mood == TuroMood.CELEBRATING) 1200 else 2600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "hover"
    )

    val talkWave by infinite.animateFloat(
        initialValue = 0.2f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(220, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "talk"
    )

    val orbitAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orbit"
    )

    var isBlinking by remember { mutableStateOf(false) }
    LaunchedEffect(mood, reducedMotion) {
        if (reducedMotion || mood == TuroMood.SLEEPING) {
            isBlinking = false
            return@LaunchedEffect
        }
        while (true) {
            delay(3200L)
            isBlinking = true
            delay(140L)
            isBlinking = false
        }
    }

    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Turo robot companion feeling ${mood.name.lowercase()}" }
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w * 0.5f

        val bobY = if (reducedMotion) 0f else when (mood) {
            TuroMood.CELEBRATING -> -kotlin.math.abs(sin(hoverPhase)) * h * 0.08f
            TuroMood.EXCITED -> sin(hoverPhase) * h * 0.045f
            TuroMood.SLEEPING -> sin(hoverPhase) * h * 0.015f
            TuroMood.WALKING -> kotlin.math.abs(sin(hoverPhase * 1.5f)) * -h * 0.03f
            else -> sin(hoverPhase) * h * 0.03f
        }

        val tiltDeg = if (reducedMotion) 0f else when (mood) {
            TuroMood.CONFUSED -> -8f
            TuroMood.WALKING -> sin(hoverPhase * 1.5f) * 5f
            TuroMood.TALKING -> sin(hoverPhase) * 2.5f
            TuroMood.PROUD -> 3f
            else -> 0f
        }

        // Soft grounded studio shadow under Turo
        drawOval(
            color = Color(0xFF0F172A).copy(alpha = 0.12f),
            topLeft = Offset(cx - w * 0.24f, h * 0.88f),
            size = Size(w * 0.48f, h * 0.07f)
        )

        // Thruster glow under body
        if (mood != TuroMood.SLEEPING) {
            val thrusterAlpha = if (mood == TuroMood.EXCITED || mood == TuroMood.CELEBRATING) 0.42f else 0.24f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(accentColor.copy(alpha = thrusterAlpha), Color.Transparent),
                    center = Offset(cx, h * 0.82f + bobY * 0.4f),
                    radius = w * 0.18f
                ),
                radius = w * 0.18f,
                center = Offset(cx, h * 0.82f + bobY * 0.4f)
            )
        }

        // Celebration / Excited / Thinking ambient particles
        if (!reducedMotion && (mood == TuroMood.CELEBRATING || mood == TuroMood.EXCITED)) {
            val particleColors = listOf(WarmGold, TealAurora, accentColor, PlasmaViolet)
            for (i in 0 until 6) {
                val angle = (orbitAngle + i * 60f) * (PI / 180.0)
                val rx = cx + cos(angle).toFloat() * w * 0.4f
                val ry = h * 0.42f + sin(angle).toFloat() * h * 0.28f + bobY
                drawCircle(
                    color = particleColors[i % particleColors.size],
                    radius = w * 0.024f,
                    center = Offset(rx, ry)
                )
            }
        }

        rotate(degrees = tiltDeg, pivot = Offset(cx, h * 0.5f + bobY)) {
            // Compact rounded torso
            val bodyW = w * 0.38f
            val bodyH = h * 0.2f
            val bodyTop = h * 0.62f + bobY
            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFFFFF), Color(0xFFD5E1F2))
                ),
                topLeft = Offset(cx - bodyW / 2f, bodyTop),
                size = Size(bodyW, bodyH),
                cornerRadius = CornerRadius(w * 0.1f, w * 0.1f)
            )
            drawRoundRect(
                color = Color(0xFF94A3B8).copy(alpha = 0.45f),
                topLeft = Offset(cx - bodyW / 2f, bodyTop),
                size = Size(bodyW, bodyH),
                cornerRadius = CornerRadius(w * 0.1f, w * 0.1f),
                style = Stroke(width = w * 0.012f)
            )
            // Chest core crystal
            val coreColor = when (mood) {
                TuroMood.CONFUSED -> SolarAmber
                TuroMood.CELEBRATING, TuroMood.PROUD -> WarmGold
                TuroMood.SURPRISED -> CoralAlert
                else -> accentColor
            }
            drawCircle(
                color = coreColor,
                radius = w * 0.045f,
                center = Offset(cx, bodyTop + bodyH * 0.48f)
            )

            // Starlight Scarf accessory if equipped
            if (accessoryId == "starlight_scarf") {
                drawRoundRect(
                    color = CoralAlert,
                    topLeft = Offset(cx - bodyW * 0.56f, bodyTop - h * 0.02f),
                    size = Size(bodyW * 1.12f, h * 0.055f),
                    cornerRadius = CornerRadius(w * 0.03f, w * 0.03f)
                )
                drawRoundRect(
                    color = SolarAmber,
                    topLeft = Offset(cx + bodyW * 0.16f, bodyTop + h * 0.02f),
                    size = Size(w * 0.08f, h * 0.13f),
                    cornerRadius = CornerRadius(w * 0.03f, w * 0.03f)
                )
            }

            // Little floating arms
            val armOffset = if (mood == TuroMood.CELEBRATING || mood == TuroMood.EXCITED) -h * 0.07f else 0f
            drawRoundRect(
                color = Color(0xFFCBD5E1),
                topLeft = Offset(cx - bodyW / 2f - w * 0.08f, bodyTop + h * 0.03f + armOffset),
                size = Size(w * 0.07f, h * 0.11f),
                cornerRadius = CornerRadius(w * 0.035f, w * 0.035f)
            )
            drawRoundRect(
                color = Color(0xFFCBD5E1),
                topLeft = Offset(cx + bodyW / 2f + w * 0.01f, bodyTop + h * 0.03f + armOffset),
                size = Size(w * 0.07f, h * 0.11f),
                cornerRadius = CornerRadius(w * 0.035f, w * 0.035f)
            )

            // Antenna
            val antTopY = h * 0.12f + bobY
            val headTop = h * 0.23f + bobY
            drawLine(
                color = TealAurora,
                start = Offset(cx, headTop),
                end = Offset(cx, antTopY + w * 0.03f),
                strokeWidth = w * 0.028f,
                cap = StrokeCap.Round
            )
            val antennaOrbColor = when {
                accessoryId == "golden_antenna" -> WarmGold
                mood == TuroMood.CONFUSED -> SolarAmber
                mood == TuroMood.CELEBRATING -> EmeraldSuccess
                else -> WarmGold
            }
            drawCircle(
                color = antennaOrbColor,
                radius = if (accessoryId == "golden_antenna") w * 0.055f else w * 0.042f,
                center = Offset(cx, antTopY)
            )

            // Thinking orbital dots around antenna
            if (mood == TuroMood.THINKING) {
                for (i in 0 until 3) {
                    val a = (orbitAngle + i * 120f) * (PI / 180.0)
                    drawCircle(
                        color = PlasmaViolet,
                        radius = w * 0.022f,
                        center = Offset(
                            cx + cos(a).toFloat() * w * 0.11f,
                            antTopY + sin(a).toFloat() * h * 0.03f
                        )
                    )
                }
            }

            // Head chassis
            val headW = w * 0.56f
            val headH = h * 0.39f
            val headLeft = cx - headW / 2f

            // Side ear pods
            drawRoundRect(
                color = TealAurora,
                topLeft = Offset(headLeft - w * 0.055f, headTop + headH * 0.3f),
                size = Size(w * 0.07f, headH * 0.4f),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f)
            )
            drawRoundRect(
                color = TealAurora,
                topLeft = Offset(headLeft + headW - w * 0.015f, headTop + headH * 0.3f),
                size = Size(w * 0.07f, headH * 0.4f),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f)
            )

            // Main rounded head with subtle studio rim stroke
            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFFFFF), Color(0xFFE2E8F0))
                ),
                topLeft = Offset(headLeft, headTop),
                size = Size(headW, headH),
                cornerRadius = CornerRadius(w * 0.14f, w * 0.14f)
            )
            drawRoundRect(
                color = Color(0xFF94A3B8).copy(alpha = 0.45f),
                topLeft = Offset(headLeft, headTop),
                size = Size(headW, headH),
                cornerRadius = CornerRadius(w * 0.14f, w * 0.14f),
                style = Stroke(width = w * 0.012f)
            )

            // Neural Crown / Explorer Goggles accessories
            if (accessoryId == "neural_crown") {
                val crownPath = Path().apply {
                    moveTo(cx - headW * 0.25f, headTop + h * 0.01f)
                    lineTo(cx - headW * 0.18f, headTop - h * 0.06f)
                    lineTo(cx, headTop - h * 0.01f)
                    lineTo(cx + headW * 0.18f, headTop - h * 0.07f)
                    lineTo(cx + headW * 0.25f, headTop + h * 0.01f)
                    close()
                }
                drawPath(crownPath, color = WarmGold)
            } else if (accessoryId == "explorer_goggles") {
                drawRoundRect(
                    color = SolarAmber,
                    topLeft = Offset(headLeft + headW * 0.12f, headTop - h * 0.025f),
                    size = Size(headW * 0.32f, h * 0.075f),
                    cornerRadius = CornerRadius(w * 0.03f, w * 0.03f)
                )
                drawRoundRect(
                    color = SolarAmber,
                    topLeft = Offset(headLeft + headW * 0.56f, headTop - h * 0.025f),
                    size = Size(headW * 0.32f, h * 0.075f),
                    cornerRadius = CornerRadius(w * 0.03f, w * 0.03f)
                )
            } else if (accessoryId == "creator_holo") {
                drawArc(
                    color = PlasmaViolet,
                    startAngle = 190f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(headLeft - w * 0.04f, headTop - h * 0.04f),
                    size = Size(headW + w * 0.08f, headH * 0.5f),
                    style = Stroke(width = w * 0.02f, cap = StrokeCap.Round)
                )
            }

            // Crisp deep slate visor inside bright chassis
            val visorPadX = headW * 0.11f
            val visorPadY = headH * 0.15f
            val visorLeft = headLeft + visorPadX
            val visorTop = headTop + visorPadY
            val visorW = headW - visorPadX * 2f
            val visorH = headH - visorPadY * 2f
            drawRoundRect(
                color = Color(0xFF0F172A),
                topLeft = Offset(visorLeft, visorTop),
                size = Size(visorW, visorH),
                cornerRadius = CornerRadius(w * 0.09f, w * 0.09f)
            )

            // Eyes inside visor
            val leftEyeX = visorLeft + visorW * 0.3f
            val rightEyeX = visorLeft + visorW * 0.7f
            val eyeY = visorTop + visorH * 0.43f
            val eyeColor = when (mood) {
                TuroMood.CONFUSED -> Color(0xFFFBBF24)
                TuroMood.SURPRISED -> Color(0xFFFB7185)
                TuroMood.CELEBRATING, TuroMood.PROUD -> Color(0xFF2DD4BF)
                TuroMood.SLEEPING -> Color(0xFF475569)
                else -> Color(0xFF38BDF8)
            }

            if (isBlinking || mood == TuroMood.SLEEPING) {
                // Closed peaceful eyelids
                drawLine(
                    color = accentColor,
                    start = Offset(leftEyeX - w * 0.045f, eyeY),
                    end = Offset(leftEyeX + w * 0.045f, eyeY),
                    strokeWidth = w * 0.022f,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = accentColor,
                    start = Offset(rightEyeX - w * 0.045f, eyeY),
                    end = Offset(rightEyeX + w * 0.045f, eyeY),
                    strokeWidth = w * 0.022f,
                    cap = StrokeCap.Round
                )
            } else if (mood == TuroMood.CELEBRATING || mood == TuroMood.PROUD) {
                // Happy crescent eyes
                drawArc(
                    color = eyeColor,
                    startAngle = 190f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(leftEyeX - w * 0.048f, eyeY - h * 0.03f),
                    size = Size(w * 0.096f, h * 0.07f),
                    style = Stroke(width = w * 0.025f, cap = StrokeCap.Round)
                )
                drawArc(
                    color = eyeColor,
                    startAngle = 190f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(rightEyeX - w * 0.048f, eyeY - h * 0.03f),
                    size = Size(w * 0.096f, h * 0.07f),
                    style = Stroke(width = w * 0.025f, cap = StrokeCap.Round)
                )
            } else {
                val leftR = when (mood) {
                    TuroMood.SURPRISED -> w * 0.055f
                    TuroMood.CONFUSED -> w * 0.05f
                    else -> w * 0.043f
                }
                val rightR = when (mood) {
                    TuroMood.SURPRISED -> w * 0.055f
                    TuroMood.CONFUSED -> w * 0.03f
                    else -> w * 0.043f
                }
                val pupilOffsetY = if (mood == TuroMood.THINKING) -h * 0.015f else 0f
                drawCircle(eyeColor, radius = leftR, center = Offset(leftEyeX, eyeY + pupilOffsetY))
                drawCircle(eyeColor, radius = rightR, center = Offset(rightEyeX, eyeY + pupilOffsetY))
                // Eye highlight dot
                drawCircle(
                    Color.White.copy(alpha = 0.85f),
                    radius = leftR * 0.3f,
                    center = Offset(leftEyeX - leftR * 0.25f, eyeY + pupilOffsetY - leftR * 0.25f)
                )
                drawCircle(
                    Color.White.copy(alpha = 0.85f),
                    radius = rightR * 0.3f,
                    center = Offset(rightEyeX - rightR * 0.25f, eyeY + pupilOffsetY - rightR * 0.25f)
                )
            }

            // Mouth / Expression arc
            val mouthY = visorTop + visorH * 0.74f
            when (mood) {
                TuroMood.TALKING -> {
                    val barW = w * 0.02f
                    val heights = listOf(0.4f, 0.9f, 0.6f, 1.0f, 0.5f)
                    heights.forEachIndexed { idx, factor ->
                        val bh = h * 0.045f * factor * talkWave
                        val bx = cx + (idx - 2) * (barW * 1.6f)
                        drawLine(
                            color = TealAurora,
                            start = Offset(bx, mouthY - bh / 2f),
                            end = Offset(bx, mouthY + bh / 2f),
                            strokeWidth = barW,
                            cap = StrokeCap.Round
                        )
                    }
                }
                TuroMood.SURPRISED -> {
                    drawCircle(
                        color = CoralAlert,
                        radius = w * 0.032f,
                        center = Offset(cx, mouthY),
                        style = Stroke(width = w * 0.018f)
                    )
                }
                TuroMood.CONFUSED -> {
                    val squiggle = Path().apply {
                        moveTo(cx - w * 0.07f, mouthY)
                        quadraticTo(cx - w * 0.025f, mouthY - h * 0.025f, cx, mouthY)
                        quadraticTo(cx + w * 0.025f, mouthY + h * 0.025f, cx + w * 0.07f, mouthY)
                    }
                    drawPath(squiggle, color = SolarAmber, style = Stroke(width = w * 0.018f, cap = StrokeCap.Round))
                }
                TuroMood.SLEEPING -> {
                    drawLine(
                        color = MistColorMuted,
                        start = Offset(cx - w * 0.035f, mouthY),
                        end = Offset(cx + w * 0.035f, mouthY),
                        strokeWidth = w * 0.015f,
                        cap = StrokeCap.Round
                    )
                }
                else -> {
                    val smile = Path().apply {
                        moveTo(cx - w * 0.075f, mouthY - h * 0.01f)
                        quadraticTo(cx, mouthY + h * 0.045f, cx + w * 0.075f, mouthY - h * 0.01f)
                    }
                    drawPath(
                        smile,
                        color = TealAurora,
                        style = Stroke(width = w * 0.02f, cap = StrokeCap.Round)
                    )
                }
            }
        }
    }
}

private val MistColorMuted = Color(0xFF64748B)
