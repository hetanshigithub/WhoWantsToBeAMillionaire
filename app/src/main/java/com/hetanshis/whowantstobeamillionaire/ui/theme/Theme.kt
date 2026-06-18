package com.hetanshis.whowantstobeamillionaire.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppDarkColors = darkColorScheme(
    primary = AppRoyalBlue,
    secondary = AppGold,
    tertiary = AppMint,
    background = AppDeepBlue,
    surface = AppRoyalBlue,
    onPrimary = AppDarkText,
    onSecondary = Color.Black,
    onTertiary = AppDarkText,
    onBackground = AppDarkText,
    onSurface = AppDarkText
)


@Composable
fun MillionaireAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppDarkColors,
        typography = AppTypography,
        content = content
    )
}
