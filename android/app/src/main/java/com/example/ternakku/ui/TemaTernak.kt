package com.example.ternakku.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Terang = lightColorScheme(
    primary = Color(0xFF285E48),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD5EBDC),
    onPrimaryContainer = Color(0xFF123A2A),
    background = Color(0xFFFAF8F0),
    surface = Color(0xFFFAF8F0),
    surfaceVariant = Color(0xFFEDEDE2),
    onSurfaceVariant = Color(0xFF414A40),
    secondaryContainer = Color(0xFFEAE6BC),
    onSecondaryContainer = Color(0xFF494621),
)
private val Gelap = darkColorScheme(
    primary = Color(0xFFA9D6BB),
    onPrimary = Color(0xFF113B2A),
    primaryContainer = Color(0xFF254F3C),
    onPrimaryContainer = Color(0xFFD5EBDC),
    background = Color(0xFF171B17),
    surface = Color(0xFF171B17),
)

@Composable
fun TemaTernak(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) Gelap else Terang,
        content = content,
    )
}
