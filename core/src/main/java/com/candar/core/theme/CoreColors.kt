package com.candar.core.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class CoreColors(
    val primary: Color = Color(0xFF9370DB),
    val onPrimary: Color = Color(0xFFFFFFFF),
    val secondary: Color = Color(0xFFC3B1E1),
    val onSecondary: Color = Color(0xFF4B0082),
    val background: Color = Color(0xFFF5EDD1),
    val onBackground: Color = Color(0xFF4B0082),
    val surface: Color = Color(0xFFFFFFFF),
    val onSurface: Color = Color(0xFF4B0082),
    val success: Color = Color(0xFF81C784),
    val onSuccess: Color = Color(0xFFFFFFFF),
    val warning: Color = Color(0xFFFFB74D),
    val onWarning: Color = Color(0xFF4A2B0F),
    val error: Color = Color(0xFFE57373),
    val onError: Color = Color(0xFFFFFFFF)
)

val LocalCoreColors = staticCompositionLocalOf { CoreColors() }