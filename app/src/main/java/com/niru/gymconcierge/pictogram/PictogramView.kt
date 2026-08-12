package com.niru.gymconcierge.pictogram

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.niru.gymconcierge.ui.theme.Ghost
import com.niru.gymconcierge.ui.theme.Ink2
import com.niru.gymconcierge.ui.theme.InkLine
import com.niru.gymconcierge.ui.theme.Mark
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

const val PICTOGRAM_ANIM_MS = 1150

/**
 * Draws one exercise pictogram and plays the concentric rep exactly once.
 *
 * [replayKey] drives playback: every distinct value replays the movement from
 * the start pose. Pass a counter that you bump from a replay button, seeded with
 * the exercise id so a queue advance also triggers one pass.
 */
@Composable
fun PictogramView(
    key: String,
    modifier: Modifier = Modifier,
    replayKey: Int = 0,
    animate: Boolean = true
) {
    val shapes = remember(key) { Pictograms.byKey[key].orEmpty() }
    val progress = remember { Animatable(1f) }

    LaunchedEffect(key, replayKey, animate) {
        if (!animate) {
            progress.snapTo(1f)
            return@LaunchedEffect
        }
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(PICTOGRAM_ANIM_MS, easing = FastOutSlowInEasing)
        )
    }

    Canvas(modifier = modifier) {
        val s = minOf(size.width, size.height) / Pictograms.CANVAS
        val ox = (size.width - Pictograms.CANVAS * s) / 2f
        val oy = (size.height - Pictograms.CANVAS * s) / 2f
        val t = progress.value
        shapes.forEach { drawShape(it, t, s, ox, oy, 0f, 0f) }
    }
}

private fun colorOf(ink: Ink): Color = when (ink) {
    Ink.FIG -> InkLine
    Ink.GHOST -> Ghost
    Ink.EQ, Ink.EQ_FILL -> Ink2
    Ink.MARK -> Mark
}

private fun lerp(a: Float, b: Float, t: Float) = a + (b - a) * t

private fun DrawScope.drawShape(
    sh: Sh, t: Float, s: Float, ox: Float, oy: Float, gx: Float, gy: Float
) {
    when (sh) {
        is Sh.Grp -> {
            // Equipment travels with the hands: offset at t=0, settled at t=1.
            val dx = lerp(sh.dx, 0f, t)
            val dy = lerp(sh.dy, 0f, t)
            sh.children.forEach { drawShape(it, t, s, ox, oy, gx + dx, gy + dy) }
        }

        is Sh.Poly -> {
            val path = Path()
            val n = sh.pts.size / 2
            for (i in 0 until n) {
                val fx = sh.pts[i * 2]
                val fy = sh.pts[i * 2 + 1]
                val x = if (sh.alt != null) lerp(sh.alt[i * 2], fx, t) else fx
                val y = if (sh.alt != null) lerp(sh.alt[i * 2 + 1], fy, t) else fy
                val px = ox + (x + gx) * s
                val py = oy + (y + gy) * s
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            drawPath(
                path = path,
                color = colorOf(sh.ink),
                style = Stroke(
                    width = sh.w * s,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                    pathEffect = if (sh.ink == Ink.GHOST)
                        PathEffect.dashPathEffect(floatArrayOf(5f * s, 4f * s)) else null
                )
            )
        }

        is Sh.Circ -> {
            val cx = if (sh.altCx != null) lerp(sh.altCx, sh.cx, t) else sh.cx
            val cy = if (sh.altCy != null) lerp(sh.altCy, sh.cy, t) else sh.cy
            val c = Offset(ox + (cx + gx) * s, oy + (cy + gy) * s)
            if (sh.filled) {
                drawCircle(colorOf(sh.ink), sh.r * s, c)
            } else {
                drawCircle(
                    color = colorOf(sh.ink),
                    radius = sh.r * s,
                    center = c,
                    style = Stroke(
                        width = sh.w * s,
                        pathEffect = if (sh.ink == Ink.GHOST)
                            PathEffect.dashPathEffect(floatArrayOf(5f * s, 4f * s)) else null
                    )
                )
            }
        }

        is Sh.Box -> {
            val topLeft = Offset(ox + (sh.x + gx) * s, oy + (sh.y + gy) * s)
            val sz = androidx.compose.ui.geometry.Size(sh.w * s, sh.h * s)
            if (sh.filled) drawRect(colorOf(sh.ink), topLeft, sz)
            else drawRect(colorOf(sh.ink), topLeft, sz, style = Stroke(2.6f * s))
        }

        is Sh.Arrow -> {
            val path = Path()
            val n = sh.pts.size / 2
            for (i in 0 until n) {
                val px = ox + sh.pts[i * 2] * s
                val py = oy + sh.pts[i * 2 + 1] * s
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            drawPath(path, Mark, style = Stroke(2.6f * s, cap = StrokeCap.Round))
            if (n >= 2) drawArrowHead(sh.pts, n, s, ox, oy)
        }
    }
}

private fun DrawScope.drawArrowHead(pts: FloatArray, n: Int, s: Float, ox: Float, oy: Float) {
    val x2 = pts[(n - 1) * 2]; val y2 = pts[(n - 1) * 2 + 1]
    var x1 = pts[(n - 2) * 2]; var y1 = pts[(n - 2) * 2 + 1]
    // Step back far enough that a flattened curve still yields a stable heading.
    var k = n - 2
    while (k > 0 && hypot(x2 - x1, y2 - y1) < 4f) {
        k--; x1 = pts[k * 2]; y1 = pts[k * 2 + 1]
    }
    val a = atan2(y2 - y1, x2 - x1)
    val tip = Offset(ox + x2 * s, oy + y2 * s)
    val len = 7f * s
    val spread = 0.42f
    val p = Path().apply {
        moveTo(tip.x, tip.y)
        lineTo(tip.x - len * cos(a - spread), tip.y - len * sin(a - spread))
        lineTo(tip.x - len * cos(a + spread), tip.y - len * sin(a + spread))
        close()
    }
    drawPath(p, Mark)
}
