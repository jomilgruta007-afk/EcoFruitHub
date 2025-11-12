package com.example.ecofruithub.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val EcoFruitHubColorScheme = lightColorScheme(
    primary = EcoGreen,
    secondary = FruitRed,
    background = BackgroundLight
)

@Composable
fun EcoFruitHubTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EcoFruitHubColorScheme,
        typography = Typography(),
        content = content
    )
}
