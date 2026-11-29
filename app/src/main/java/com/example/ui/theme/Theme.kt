package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ThinkTuroLightColorScheme = lightColorScheme(
    primary = BrandCobalt,
    onPrimary = Color.White,
    primaryContainer = BrandCobaltTint,
    onPrimaryContainer = BrandCobaltDeep,
    secondary = TealStudio,
    onSecondary = Color.White,
    secondaryContainer = TealTint,
    onSecondaryContainer = TealStudio,
    tertiary = AmberStudio,
    onTertiary = Color.White,
    tertiaryContainer = AmberTint,
    onTertiaryContainer = AmberStudio,
    background = StudioCanvas,
    onBackground = InkPrimary,
    surface = SurfaceWhite,
    onSurface = InkPrimary,
    surfaceVariant = SoftTintSurface,
    onSurfaceVariant = InkSecondary,
    outline = SubtleBorder,
    error = CoralStudio,
    onError = Color.White
)

val ThinkTuroShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ThinkTuroTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ThinkTuroLightColorScheme,
        typography = ThinkTuroTypography,
        shapes = ThinkTuroShapes,
        content = content
    )
}
