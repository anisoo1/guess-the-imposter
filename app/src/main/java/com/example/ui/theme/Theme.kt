package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight

private val DarkColorScheme =
  darkColorScheme(
    primary = Purple80,
    onPrimary = OnPrimaryPurple,
    secondary = PurpleGrey80,
    tertiary = Pink80,
    onTertiary = OnTertiaryWine,
    background = BackgroundDark,
    surface = SurfaceMedium,
    surfaceVariant = SurfaceAlt,
    onBackground = TextMain,
    onSurface = TextMain,
    outline = TextMuted
  )

private val LightColorScheme =
  darkColorScheme( // For Sophisticated Dark, we default to the dark aesthetic even in light mode
    primary = Purple80,
    onPrimary = OnPrimaryPurple,
    secondary = PurpleGrey80,
    tertiary = Pink80,
    onTertiary = OnTertiaryWine,
    background = BackgroundDark,
    surface = SurfaceMedium,
    surfaceVariant = SurfaceAlt,
    onBackground = TextMain,
    onSurface = TextMain,
    outline = TextMuted
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = true, // Force dark theme for Sophisticated Dark
  dynamicColor: Boolean = false, // Disable dynamic colors to ensure the Sophisticated Dark colors are applied
  language: String = "en",
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else DarkColorScheme
  val typography = if (language == "ar") ArabicTypography else LatinTypography

  MaterialTheme(colorScheme = colorScheme, typography = typography) {
    val currentFontFamily = if (language == "ar") PlaypenSansArabicFontFamily else SpecialGothicFontFamily
    CompositionLocalProvider(
      LocalTextStyle provides TextStyle(
        fontFamily = currentFontFamily,
        fontWeight = if (language == "ar") FontWeight.Medium else FontWeight.Normal
      )
    ) {
      content()
    }
  }
}
