package com.mypods.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PodRed = Color(0xFFFF1A1A)
private val PodRedDark = Color(0xFFB30000)
private val PodBlack = Color(0xFF000000)
private val PodSurface = Color(0xFF121212)

private val MyPodsColorScheme = darkColorScheme(
    primary = PodRed,
    secondary = PodRedDark,
    background = PodBlack,
    surface = PodSurface,
    onPrimary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun MyPodsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MyPodsColorScheme,
        content = content
    )
}
