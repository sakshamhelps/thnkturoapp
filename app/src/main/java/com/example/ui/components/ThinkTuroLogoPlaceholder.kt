package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.LogoSky

/**
 * Official ThinkTuro image logo component (replaces legacy text placeholder everywhere).
 */
@Composable
fun ThinkTuroLogo(
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
    cornerRadius: Dp = 18.dp,
    withHaloFrame: Boolean = true
) {
    if (withHaloFrame) {
        Surface(
            modifier = modifier.size(size),
            shape = RoundedCornerShape(cornerRadius),
            color = Color.White,
            border = BorderStroke(1.5.dp, LogoSky.copy(alpha = 0.35f)),
            shadowElevation = 4.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(3.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_thinkturo),
                    contentDescription = "ThinkTuro",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape((cornerRadius - 3.dp).coerceAtLeast(8.dp)))
                )
            }
        }
    } else {
        Image(
            painter = painterResource(id = R.drawable.logo_thinkturo),
            contentDescription = "ThinkTuro",
            contentScale = ContentScale.Fit,
            modifier = modifier
                .size(size)
                .clip(RoundedCornerShape(cornerRadius))
        )
    }
}

@Composable
fun ThinkTuroLogoPlaceholder(
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    ThinkTuroLogo(
        modifier = modifier,
        size = if (compact) 44.dp else 72.dp,
        cornerRadius = if (compact) 13.dp else 20.dp,
        withHaloFrame = true
    )
}
