package com.aura.os.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.aura.os.R

private val WestburyFont = FontFamily(
    Font(R.font.westbury_press, FontWeight.Normal)
)

private val AuraDarkColors = darkColorScheme(
    primary = AURAColorScheme.electricBlue,
    onPrimary = Color.Black,
    secondary = AURAColorScheme.purple,
    onSecondary = Color.Black,
    tertiary = AURAColorScheme.neonGreen,
    background = AURAColorScheme.background,
    onBackground = Color(0xFFF4F7FF),
    surface = AURAColorScheme.surface,
    onSurface = Color(0xFFF4F7FF),
    surfaceVariant = AURAColorScheme.glassDark,
    onSurfaceVariant = Color(0xFFB8C1D1)
)

private val AuraLightColors = lightColorScheme(
    primary = Color(0xFF007F99),
    secondary = Color(0xFF7040B0),
    background = Color(0xFFF4F6FA),
    surface = Color.White
)

val TypographyScheme = Typography(
    displayLarge = TextStyle(
        fontFamily = WestburyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 34.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = WestburyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 26.sp
    ),
    titleLarge = TextStyle(
        fontFamily = WestburyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp
    ),
    titleMedium = TextStyle(
        fontFamily = WestburyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = WestburyFont,
        fontSize = 15.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = WestburyFont,
        fontSize = 13.sp
    ),
    labelMedium = TextStyle(
        fontFamily = WestburyFont,
        fontSize = 11.sp
    )
)

@Composable
fun AURATheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) AuraDarkColors else AuraLightColors,
        typography = TypographyScheme,
        content = content
    )
}

@Composable
fun GlowText(
    text: String,
    color: Color,
    glowColor: Color = AURAColorScheme.electricBlue,
    fontSize: androidx.compose.ui.unit.TextUnit = 16.sp,
    fontWeight: FontWeight = FontWeight.Normal,
    useWestbury: Boolean = true
) {
    androidx.compose.material3.Text(
        text = text,
        color = color,
        style = TextStyle(
            fontFamily = if (useWestbury) WestburyFont else FontFamily.Default,
            fontWeight = fontWeight,
            fontSize = fontSize,
            shadow = androidx.compose.ui.graphics.Shadow(
                color = glowColor.copy(alpha = 0.65f),
                blurRadius = 12f
            )
        )
    )
}
