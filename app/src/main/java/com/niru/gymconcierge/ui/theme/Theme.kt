package com.niru.gymconcierge.ui.theme

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat

// Placard palette, inverted for a dark gym floor.
val Surface0 = Color(0xFF0E1417)   // app background
val Surface1 = Color(0xFF162027)   // cards
val Surface2 = Color(0xFF1E2C33)   // diagram plate
val InkLine = Color(0xFFE8EEEE)    // solid figure
val Ink2 = Color(0xFF8FA5AB)       // equipment
val Ghost = Color(0xFF54696F)      // dashed start pose
val Mark = Color(0xFFDC4127)       // motion / accent
val TextDim = Color(0xFF9BAFB4)

private val Scheme = darkColorScheme(
    primary = Mark,
    onPrimary = Color.White,
    secondary = Ink2,
    background = Surface0,
    onBackground = InkLine,
    surface = Surface1,
    onSurface = InkLine,
    surfaceVariant = Surface2,
    onSurfaceVariant = TextDim,
    outline = Ghost,
    error = Mark
)

private val AppTypography = Typography(
    displaySmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 32.sp, letterSpacing = (-0.4).sp),
    headlineSmall = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 24.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 17.sp),
    bodyMedium = TextStyle(fontSize = 15.sp),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        letterSpacing = 1.4.sp
    ),
    labelMedium = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 13.sp)
)

/** Dark is forced regardless of system setting, per the product spec. */
@Composable
fun GymConciergeTheme(
    @Suppress("UNUSED_PARAMETER") darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    SideEffect {
        context.findActivity()?.window?.let { w ->
            WindowCompat.getInsetsController(w, w.decorView).isAppearanceLightStatusBars = false
        }
    }
    MaterialTheme(colorScheme = Scheme, typography = AppTypography, content = content)
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
