package com.salawat.charger.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val EmeraldDeep = Color(0xFF042F2E)
val EmeraldSurface = Color(0xFF064E3B)
val EmeraldCard = Color(0xFF0B3B35)
val EmeraldLight = Color(0xFF10B981)
val GoldAccent = Color(0xFFFBBF24)
val GoldSoft = Color(0xFFFDE68A)
val CreamText = Color(0xFFF8FAFC)
val MutedMint = Color(0xFFA7F3D0)

private val SalawatColorScheme = darkColorScheme(
    primary = GoldAccent,
    onPrimary = EmeraldDeep,
    secondary = EmeraldLight,
    onSecondary = EmeraldDeep,
    background = EmeraldDeep,
    onBackground = CreamText,
    surface = EmeraldCard,
    onSurface = CreamText,
    surfaceVariant = EmeraldSurface,
    onSurfaceVariant = MutedMint
)

@Composable
fun SalawatChargerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SalawatColorScheme,
        content = content
    )
}
