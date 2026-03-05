package com.candar.composecore.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.candar.core.components.CoreButton
import com.candar.core.theme.CoreTheme

@Composable
fun TestScreen() {
    Scaffold() { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            CoreButton(text = "Test Button") { }
        }
    }
}

@Preview
@Composable
fun TestPreview() {
    CoreTheme() {
        TestScreen()
    }
}