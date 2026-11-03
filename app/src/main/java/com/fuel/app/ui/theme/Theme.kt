package com.fuel.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fuel.app.R

object FuelColors {
    val Background = Color(0xFF030908)
    val Surface = Color(0xFF0A1214)
    val Raised = Color(0xFF101A1D)
    val GreenSurface = Color(0xFF071A11)
    val Green = Color(0xFF75FF63)
    val GreenDim = Color(0xFF183E25)
    val Text = Color(0xFFF5F7F6)
    val Muted = Color(0xFFA4B2B7)
    val Faint = Color(0xFF788A92)
    val Border = Color(0xFF26342F)
    val Track = Color(0xFF202D32)
    val Protein = Color(0xFFFF5E7D)
    val Carbs = Color(0xFFFFBE32)
    val Fat = Color(0xFF429BFF)
    val Fibre = Color(0xFF59EE6B)
    val Orange = Color(0xFFFF9B3E)
    val Purple = Color(0xFFA98AFF)
}

@OptIn(ExperimentalTextApi::class)
private val Manrope = FontFamily(*listOf(400, 500, 600, 700, 800).map { weight ->
    Font(R.font.manrope, weight = FontWeight(weight), variationSettings = FontVariation.Settings(FontVariation.weight(weight)))
}.toTypedArray())

private fun type(size: Int, height: Int, weight: FontWeight = FontWeight.Medium) = TextStyle(
    fontFamily = Manrope, fontWeight = weight, fontSize = size.sp, lineHeight = height.sp, letterSpacing = (-0.25).sp,
)

val FuelTypography = Typography(
    displayLarge = type(42, 49, FontWeight.ExtraBold),
    displayMedium = type(36, 43, FontWeight.ExtraBold),
    displaySmall = type(32, 39, FontWeight.Bold),
    headlineLarge = type(28, 35, FontWeight.Bold),
    headlineMedium = type(25, 32, FontWeight.Bold),
    headlineSmall = type(22, 29, FontWeight.Bold),
    titleLarge = type(20, 27, FontWeight.Bold),
    titleMedium = type(17, 24, FontWeight.Bold),
    titleSmall = type(14, 21, FontWeight.SemiBold),
    bodyLarge = type(14, 22),
    bodyMedium = type(12, 19),
    bodySmall = type(10, 16),
    labelLarge = type(14, 21, FontWeight.Bold),
    labelMedium = type(11, 18, FontWeight.SemiBold),
    labelSmall = type(9, 15, FontWeight.SemiBold),
)

@Composable
fun FuelTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = FuelColors.Green, onPrimary = FuelColors.Background,
            primaryContainer = FuelColors.GreenDim, onPrimaryContainer = FuelColors.Green,
            secondary = FuelColors.Fat, onSecondary = FuelColors.Background,
            secondaryContainer = FuelColors.Raised, onSecondaryContainer = FuelColors.Text,
            background = FuelColors.Background, onBackground = FuelColors.Text,
            surface = FuelColors.Surface, onSurface = FuelColors.Text,
            surfaceVariant = FuelColors.Raised, onSurfaceVariant = FuelColors.Muted,
            surfaceContainer = FuelColors.Raised, surfaceContainerLow = FuelColors.Surface,
            outline = FuelColors.Faint, outlineVariant = FuelColors.Border,
        ),
        typography = FuelTypography,
        shapes = Shapes(small = RoundedCornerShape(12.dp), medium = RoundedCornerShape(18.dp), large = RoundedCornerShape(22.dp), extraLarge = RoundedCornerShape(28.dp)),
        content = content,
    )
}
