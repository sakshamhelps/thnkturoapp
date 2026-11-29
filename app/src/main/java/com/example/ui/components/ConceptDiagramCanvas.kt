package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.data.DiagramType
import com.example.ui.theme.AmberStudio
import com.example.ui.theme.BrandCobalt
import com.example.ui.theme.InkMuted
import com.example.ui.theme.SoftTintSurface
import com.example.ui.theme.StrongBorder
import com.example.ui.theme.SubtleBorder
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TealStudio
import com.example.ui.theme.VioletStudio

@Composable
fun ConceptDiagramCanvas(
    diagramType: DiagramType,
    accentColor: Color,
    reducedMotion: Boolean = false,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "diagram")
    val pulse by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse"
    )
    val t = if (reducedMotion) 0.5f else pulse

    val caption = when (diagramType) {
        DiagramType.RULES_VS_AI -> "Fixed Script (IF -> THEN) vs Learning Model (Examples -> Patterns)"
        DiagramType.DATA_PIPELINE -> "Raw Signals -> Cleaning & Labels -> Pattern Model -> Prediction"
        DiagramType.TRAIN_TEST_SPLIT -> "80% Training Deck (Learn)  |  20% Sealed Test Vault (Verify)"
        DiagramType.NEURAL_LAYERS -> "Input Clues  ->  Weighted Hidden Layers  ->  Output Signal"
        DiagramType.TOKEN_PREDICTION -> "Prompt Context  ->  Next-Token Probabilities  ->  Generated Text"
        DiagramType.PROMPT_ANATOMY -> "Role + Context + Constraints = High-Clarity Output"
        DiagramType.ETHICS_SHIELD -> "Fair Data + Privacy + Human Oversight = Responsible AI"
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceWhite,
        border = BorderStroke(1.dp, SubtleBorder),
        shadowElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(114.dp)
            ) {
                val w = size.width
                val h = size.height
                when (diagramType) {
                    DiagramType.NEURAL_LAYERS -> {
                        val layers = listOf(2, 3, 2)
                        val xs = listOf(w * 0.16f, w * 0.5f, w * 0.84f)
                        val nodePositions = layers.mapIndexed { li, count ->
                            (0 until count).map { ni ->
                                val y = h * ((ni + 1f) / (count + 1f))
                                Offset(xs[li], y)
                            }
                        }
                        for (l in 0 until nodePositions.size - 1) {
                            nodePositions[l].forEach { p1 ->
                                nodePositions[l + 1].forEach { p2 ->
                                    drawLine(
                                        color = VioletStudio.copy(alpha = 0.25f),
                                        start = p1,
                                        end = p2,
                                        strokeWidth = 2.dp.toPx()
                                    )
                                    val sigX = p1.x + (p2.x - p1.x) * t
                                    val sigY = p1.y + (p2.y - p1.y) * t
                                    drawCircle(
                                        color = BrandCobalt,
                                        radius = 3.2.dp.toPx(),
                                        center = Offset(sigX, sigY)
                                    )
                                }
                            }
                        }
                        nodePositions.flatten().forEach { pos ->
                            drawCircle(color = SurfaceWhite, radius = 12.dp.toPx(), center = pos)
                            drawCircle(color = accentColor, radius = 12.dp.toPx(), center = pos, style = Stroke(2.2.dp.toPx()))
                        }
                    }

                    DiagramType.TRAIN_TEST_SPLIT -> {
                        val gap = 12.dp.toPx()
                        val trainW = (w - gap) * 0.74f
                        val testW = (w - gap) * 0.26f
                        drawRoundRect(
                            color = TealStudio.copy(alpha = 0.14f),
                            topLeft = Offset(0f, h * 0.25f),
                            size = Size(trainW, h * 0.5f),
                            cornerRadius = CornerRadius(12.dp.toPx())
                        )
                        drawRoundRect(
                            color = TealStudio,
                            topLeft = Offset(0f, h * 0.25f),
                            size = Size(trainW, h * 0.5f),
                            cornerRadius = CornerRadius(12.dp.toPx()),
                            style = Stroke(2.dp.toPx())
                        )
                        drawRoundRect(
                            color = AmberStudio.copy(alpha = 0.14f),
                            topLeft = Offset(trainW + gap, h * 0.25f),
                            size = Size(testW, h * 0.5f),
                            cornerRadius = CornerRadius(12.dp.toPx())
                        )
                        drawRoundRect(
                            color = AmberStudio,
                            topLeft = Offset(trainW + gap, h * 0.25f),
                            size = Size(testW, h * 0.5f),
                            cornerRadius = CornerRadius(12.dp.toPx()),
                            style = Stroke(2.dp.toPx())
                        )
                    }

                    else -> {
                        val nodeXs = listOf(w * 0.14f, w * 0.38f, w * 0.62f, w * 0.86f)
                        val cy = h * 0.5f
                        drawLine(
                            color = StrongBorder,
                            start = Offset(nodeXs.first(), cy),
                            end = Offset(nodeXs.last(), cy),
                            strokeWidth = 3.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        val pulseX = nodeXs.first() + (nodeXs.last() - nodeXs.first()) * t
                        drawCircle(color = AmberStudio, radius = 5.dp.toPx(), center = Offset(pulseX, cy))
                        nodeXs.forEachIndexed { idx, nx ->
                            val c = if (idx == nodeXs.lastIndex) TealStudio else accentColor
                            drawCircle(color = SoftTintSurface, radius = 16.dp.toPx(), center = Offset(nx, cy))
                            drawCircle(color = c, radius = 16.dp.toPx(), center = Offset(nx, cy), style = Stroke(2.5.dp.toPx()))
                            drawCircle(color = c, radius = 5.dp.toPx(), center = Offset(nx, cy))
                        }
                    }
                }
            }
            Text(
                text = caption,
                style = MaterialTheme.typography.labelSmall,
                color = InkMuted,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}
