
package com.example.fittrack.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val FitTrackDarkColors = darkColorScheme(

    primary = FitBlue,
    secondary = FitPurple,
    tertiary = FitGreen,

    background = FitBackground,
    surface = FitSurface,

    onPrimary = FitWhite,
    onSecondary = FitWhite,
    onTertiary = FitWhite,

    onBackground = FitWhite,
    onSurface = FitWhite
)

@Composable
fun FitTrackTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FitTrackDarkColors,
        typography = FitTrackTypography,
        content = content
    )
}

