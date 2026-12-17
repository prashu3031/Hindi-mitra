package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val NunitoDisplayFont = FontFamily(
    Font(R.font.nunito, FontWeight.Normal),
    Font(R.font.nunito, FontWeight.Medium),
    Font(R.font.nunito, FontWeight.SemiBold),
    Font(R.font.nunito, FontWeight.Bold)
)

val JakartaBodyFont = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

fun buildHindiMitraTypography(scale: Float = 1.0f): Typography {
    fun s(v: Float) = (v * scale).sp
    return Typography(
        displaySmall = TextStyle(
            fontFamily = NunitoDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = s(34f),
            lineHeight = s(44f)
        ),
        headlineMedium = TextStyle(
            fontFamily = NunitoDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = s(26f),
            lineHeight = s(36f)
        ),
        headlineSmall = TextStyle(
            fontFamily = NunitoDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = s(22f),
            lineHeight = s(32f)
        ),
        titleLarge = TextStyle(
            fontFamily = NunitoDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = s(20f),
            lineHeight = s(28f)
        ),
        titleMedium = TextStyle(
            fontFamily = JakartaBodyFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = s(16f),
            lineHeight = s(24f)
        ),
        titleSmall = TextStyle(
            fontFamily = JakartaBodyFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = s(14f),
            lineHeight = s(20f)
        ),
        bodyLarge = TextStyle(
            fontFamily = JakartaBodyFont,
            fontWeight = FontWeight.Normal,
            fontSize = s(16f),
            lineHeight = s(25f)
        ),
        bodyMedium = TextStyle(
            fontFamily = JakartaBodyFont,
            fontWeight = FontWeight.Normal,
            fontSize = s(14f),
            lineHeight = s(22f)
        ),
        bodySmall = TextStyle(
            fontFamily = JakartaBodyFont,
            fontWeight = FontWeight.Normal,
            fontSize = s(12.5f),
            lineHeight = s(18f)
        ),
        labelLarge = TextStyle(
            fontFamily = JakartaBodyFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = s(14f),
            lineHeight = s(20f)
        ),
        labelMedium = TextStyle(
            fontFamily = JakartaBodyFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = s(12f),
            lineHeight = s(16f)
        ),
        labelSmall = TextStyle(
            fontFamily = JakartaBodyFont,
            fontWeight = FontWeight.Medium,
            fontSize = s(11f),
            lineHeight = s(15f)
        )
    )
}
