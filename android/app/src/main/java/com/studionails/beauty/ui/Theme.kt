package com.studionails.beauty.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.studionails.beauty.R

/** Paleta Aklim: lavanda / morado del mockup de bienvenida. */
val Paper = Color(0xFFF5EEFA)
val PaperDeep = Color(0xFFE8D5F5)
val Card = Color(0xFFFFFBF8)
val Ink = Color(0xFF3D2A4A)
val Soft = Color(0xFF6B5580)
val Faint = Color(0xFF9A8AA8)
val Line = Color(0xFFE0D0EC)
val Accent = Color(0xFF9B6BC9)
val AccentDeep = Color(0xFF7A4FA8)
val Peach = Color(0xFFE8D5F5)
val Champagne = Color(0xFFC9A9E8)
val Sage = Color(0xFF8A9B8A)
val OnAccent = Color(0xFFFFFBF8)
val Terracota = Color(0xFFB57EDC)
val RosaVino = Color(0xFFE89BB8)
val Borgoña = Color(0xFF9B6BC9)
val Dorado = Color(0xFFD4A574)
val GlassTop = Color(0x66FFFFFF)
val GlassBottom = Color(0x33FFFFFF)

val FontFraunces = FontFamily(Font(R.font.fraunces))
val FontSourceSans = FontFamily(Font(R.font.sourcesans3))
val FontSora = FontFamily(Font(R.font.sora))
val FontSpaceGrotesk = FontFamily(Font(R.font.space_grotesk))
val FontOutfit = FontFamily(Font(R.font.outfit))
val FontSyne = FontFamily(Font(R.font.syne))
val FontUnbounded = FontFamily(Font(R.font.unbounded))
val FontCinzel = FontFamily(Font(R.font.cinzel))
val FontDancingScript = FontFamily(Font(R.font.dancing_script))
val FontSacramento = FontFamily(Font(R.font.sacramento))

data class AppTypeStyle(
    val id: String,
    val label: String,
    val category: String,
    val display: FontFamily,
    val body: FontFamily,
)

val AppTypeStyles = listOf(
    AppTypeStyle("default", "Aklim (por defecto)", "Marca", FontFraunces, FontSourceSans),
    AppTypeStyle("sora", "Sora", "Sans · Geométrica", FontSora, FontSora),
    AppTypeStyle("space", "Space Grotesk", "Sans · Grotesca", FontSpaceGrotesk, FontSpaceGrotesk),
    AppTypeStyle("outfit", "Outfit", "Sans · Geométrica", FontOutfit, FontOutfit),
    AppTypeStyle("syne", "Syne", "Sans · Display", FontSyne, FontOutfit),
    AppTypeStyle("unbounded", "Unbounded", "Sans · Expandida", FontUnbounded, FontSora),
    AppTypeStyle("cinzel", "Cinzel", "Serif · Clásica", FontCinzel, FontSourceSans),
    AppTypeStyle("dancing", "Dancing Script", "Script · Manuscrita", FontDancingScript, FontSourceSans),
    AppTypeStyle("sacramento", "Sacramento", "Script · Caligráfica", FontSacramento, FontSourceSans),
)

var Display: FontFamily = FontFraunces
    private set
var Sans: FontFamily = FontSourceSans
    private set

fun applyTypeStyle(id: String) {
    val style = AppTypeStyles.find { it.id == id } ?: AppTypeStyles.first()
    Display = style.display
    Sans = style.body
}

private val Scheme = lightColorScheme(
    primary = Accent,
    onPrimary = OnAccent,
    primaryContainer = Peach,
    onPrimaryContainer = Ink,
    secondary = Champagne,
    onSecondary = OnAccent,
    secondaryContainer = Color(0xFFF0E4F8),
    onSecondaryContainer = Ink,
    tertiary = RosaVino,
    onTertiary = OnAccent,
    background = Paper,
    onBackground = Ink,
    surface = Card,
    onSurface = Ink,
    surfaceVariant = PaperDeep,
    onSurfaceVariant = Soft,
    outline = Line,
    outlineVariant = Color(0xFFE8D8F0),
)

@Composable
fun StudioTheme(typeStyleId: String = "default", content: @Composable () -> Unit) {
    applyTypeStyle(typeStyleId)
    val type = Typography(
        displayLarge = TextStyle(fontFamily = Display, fontWeight = FontWeight.Medium, fontSize = 48.sp, color = Ink),
        headlineLarge = TextStyle(fontFamily = Display, fontWeight = FontWeight.Medium, fontSize = 36.sp, color = Ink),
        headlineMedium = TextStyle(fontFamily = Display, fontWeight = FontWeight.Medium, fontSize = 28.sp, color = Ink),
        titleLarge = TextStyle(fontFamily = Sans, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Ink),
        bodyLarge = TextStyle(fontFamily = Sans, fontWeight = FontWeight.Normal, fontSize = 18.sp, color = Ink),
        bodyMedium = TextStyle(fontFamily = Sans, fontWeight = FontWeight.Normal, fontSize = 16.sp, color = Ink),
        labelLarge = TextStyle(fontFamily = Sans, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Ink),
    )
    MaterialTheme(colorScheme = Scheme, typography = type, content = content)
}
