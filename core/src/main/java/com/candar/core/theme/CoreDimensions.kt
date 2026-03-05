package com.candar.core.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class CoreDimensions(
    val spacingXSmall: Dp = 4.dp,
    val spacingSmall: Dp = 8.dp,
    val spacingMedium: Dp = 16.dp,
    val spacingLarge: Dp = 24.dp,
    val spacingXLarge: Dp = 32.dp,
    val spacingXXLarge: Dp = 64.dp,
    val buttonHeight: Dp = 48.dp,
    val inputHeight: Dp = 56.dp,
    val cornerRadius: Dp = 8.dp
)

val LocalCoreDimensions = staticCompositionLocalOf { CoreDimensions() }