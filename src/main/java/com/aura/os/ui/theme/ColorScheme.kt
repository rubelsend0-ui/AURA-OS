package com.aura.os.ui.theme

import androidx.compose.ui.graphics.Color

object AURAColorScheme {
    val background = Color(0xFF05060B)
    val surface = Color(0xFF10131D)
    val glassDark = Color(0xFF151A27)
    val glassLight = Color(0xFFFFFFFF)
    val glassSurface = Color(0xFF080B13)

    val electricBlue = Color(0xFF00D9FF)
    val neonCyan = Color(0xFF00F0FF)
    val neonGreen = Color(0xFF00E6A0)
    val goldenYellow = Color(0xFFFFC857)
    val coralRed = Color(0xFFFF647C)
    val skyBlue = Color(0xFF80D8FF)
    val purple = Color(0xFFB388FF)
    val warmYellow = Color(0xFFFFE082)
    val neonRed = Color(0xFFFF5252)
    val violet = Color(0xFFD0A5FF)
    val amber = Color(0xFFFFAB70)
    val blueGray = Color(0xFF90A4AE)

    val electricBlueGradient = Color(0xFF00FFCC)
    val neonCyanGradient = Color(0xFF00CCFF)
    val neonGreenGradient = Color(0xFF00FF66)
    val goldenYellowGradient = Color(0xFFFFD700)
    val coralRedGradient = Color(0xFFFF5F75)
    val skyBlueGradient = Color(0xFF6CC2FF)
    val purpleGradient = Color(0xFFBCAAFF)
    val warmYellowGradient = Color(0xFFFFF59D)
    val neonRedGradient = Color(0xFFFF5F5F)
    val violetGradient = Color(0xFFD1B3FF)
    val amberGradient = Color(0xFFFFC078)
    val blueGrayGradient = Color(0xFF78909C)

    val activeTile = electricBlue.copy(alpha = 0.9f)
    val inactiveTile = electricBlue.copy(alpha = 0.15f)
    val activeTileGlow = electricBlue.copy(alpha = 0.3f)
    val inactiveTileGlow = electricBlue.copy(alpha = 0.08f)
}
