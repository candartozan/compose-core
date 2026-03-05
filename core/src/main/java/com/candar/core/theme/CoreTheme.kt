package com.candar.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

@Composable
fun CoreTheme(
    colors: CoreColors = CoreColors(),
    dimensions: CoreDimensions = CoreDimensions(),
    typography: Typography = MaterialTheme.typography,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalCoreColors provides colors,
        LocalCoreDimensions provides dimensions
    ) {
        MaterialTheme(
            typography = typography,
            content = content
        )
    }
}

object CoreTheme {
    val colors: CoreColors
        @Composable
        @ReadOnlyComposable
        get() = LocalCoreColors.current

    val dimens: CoreDimensions
        @Composable
        @ReadOnlyComposable
        get() = LocalCoreDimensions.current
}