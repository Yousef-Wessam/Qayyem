package com.qayyem.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.qayyem.app.R

/**
 * ألوان التصميم في مكان واحد. أي شاشة بتستخدم الألوان دي بدل ما تكتب كود اللون بنفسها.
 */
val Orange = Color(0xFFF47820)
val OrangeDark = Color(0xFFD9620F)
val Peach = Color(0xFFFFF0E2)
val Background = Color(0xFFF7F8FA)
val Sand = Color(0xFFEEEFF1)
val White = Color(0xFFFFFFFF)
val Border = Color(0xFFE1E4E8)
val Ink = Color(0xFF252525)
val Muted = Color(0xFF6E7277)
val Star = Color(0xFFF2AB21)
val Gold = Color(0xFFD9A133)
val Silver = Color(0xFF8D939A)
val Bronze = Color(0xFFB5754C)
val GreenOk = Color(0xFF38664F)
val GreenSoft = Color(0xFFE3F2E8)
val CafeSoft = Color(0xFFEFE6DA)
val ErrorRed = Color(0xFFDF3032)
val HeroStart = Color(0xFFF17128)
val HeroEnd = Color(0xFFF99541)

/**
 * مقاسات ثابتة في التصميم: الهامش 18، الكروت 8، الأزرار 6، الشرائح 5،
 * والشريطين العلوي والسفلي 70.
 */
object Dims {
    val Gutter = 18.dp
    val CardRadius = 8.dp
    val ButtonRadius = 6.dp
    val ChipRadius = 5.dp
    val TopBar = 70.dp
    val BottomBar = 70.dp
}

/** خط Cairo اللي جاي مع المشروع بثلاث أوزان. */
val Cairo = FontFamily(
    Font(R.font.cairo_regular, FontWeight.Normal),
    Font(R.font.cairo_semibold, FontWeight.SemiBold),
    Font(R.font.cairo_bold, FontWeight.Bold)
)

// كل أنماط النص بتستخدم Cairo، عشان أي Text في التطبيق يطلع بنفس الخط.
private val Base = Typography()

private val QayyemTypography = Typography(
    displayLarge = Base.displayLarge.copy(fontFamily = Cairo),
    displayMedium = Base.displayMedium.copy(fontFamily = Cairo),
    displaySmall = Base.displaySmall.copy(fontFamily = Cairo),
    headlineLarge = Base.headlineLarge.copy(fontFamily = Cairo),
    headlineMedium = Base.headlineMedium.copy(fontFamily = Cairo),
    headlineSmall = Base.headlineSmall.copy(fontFamily = Cairo),
    titleLarge = Base.titleLarge.copy(fontFamily = Cairo),
    titleMedium = Base.titleMedium.copy(fontFamily = Cairo),
    titleSmall = Base.titleSmall.copy(fontFamily = Cairo),
    bodyLarge = Base.bodyLarge.copy(fontFamily = Cairo),
    bodyMedium = Base.bodyMedium.copy(fontFamily = Cairo),
    bodySmall = Base.bodySmall.copy(fontFamily = Cairo),
    labelLarge = Base.labelLarge.copy(fontFamily = Cairo),
    labelMedium = Base.labelMedium.copy(fontFamily = Cairo),
    labelSmall = Base.labelSmall.copy(fontFamily = Cairo)
)

/** الثيم العام: بيوصل الألوان والخطوط لكل الشاشات اللي جواه. */
@Composable
fun QayyemTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Orange,
            onPrimary = White,
            primaryContainer = Peach,
            onPrimaryContainer = OrangeDark,
            background = Background,
            onBackground = Ink,
            surface = White,
            onSurface = Ink,
            surfaceVariant = Sand,
            onSurfaceVariant = Muted,
            outline = Border,
            error = ErrorRed
        ),
        typography = QayyemTypography,
        content = content
    )
}
