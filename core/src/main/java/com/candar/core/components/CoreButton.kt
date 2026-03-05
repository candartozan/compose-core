package com.candar.core.components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.candar.core.theme.CoreTheme

@Composable
fun CoreButton(modifier: Modifier = Modifier, text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = CoreTheme.colors.primary,
            contentColor = CoreTheme.colors.onPrimary
        )
    ) {
        Text(text = text)
    }
}

@Preview
@Composable
fun ButtonPreviews() {
    CoreButton(text = "Text") { }
}