package com.example.m3colortest.ui.theme
import android.hardware.lights.Light
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = ActionBlue,
    onPrimary = Color.White,
    primaryContainer = ActionBar_Blue,
    onPrimaryContainer = On_ActionBar_Blue,

    secondary = ActionOrange,
    onSecondary = Color.White,

    tertiary = Container_Gray,
    onTertiary = Text_Gray,

    background = BG_Gray,
    onBackground = Text_Gray,

    surface = BG_Gray_Variant,
    onSurface = Text_Gray,
    surfaceVariant = Container_Gray,
    onSurfaceVariant = Text_Gray,

    error = Error_Red,
    onError = Color.White,

    outline = Outlines
)

private val DarkColorScheme = darkColorScheme(
    // work in progress!
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    //val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val colorScheme = LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Ensure you have a Typography.kt file
        content = content
    )
}