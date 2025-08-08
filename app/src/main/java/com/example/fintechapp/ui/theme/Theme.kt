package com.example.fintechapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.material3.Typography

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.fintechapp.R
private val LightColors = lightColorScheme(
    primary = DeepBlue,
    onPrimary = White,
    background = AliceBlue,
    onBackground = Black,
    surface = White,
    onSurface = Black,
    primaryContainer = DeepBlue,
    onPrimaryContainer = White,
    secondary = AliceBlue,
    onSecondary = Black
)

private val DarkColors = darkColorScheme(
    primary = DeepBlue,
    onPrimary = White,
    background = Black,
    onBackground = White,
    surface = DeepBlue,
    onSurface = White,
    primaryContainer = DeepBlue,
    onPrimaryContainer = White,
    secondary = AliceBlue,
    onSecondary = White
)


@Composable
fun FintechappTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = Typography(),
        content = content
    )
}
val Poppins = FontFamily(
    Font(R.font.montserrat_regular),
    Font(R.font.montserrat_bold, FontWeight.Bold)
)