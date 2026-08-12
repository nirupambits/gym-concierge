package com.niru.gymconcierge.pictogram

/** Stroke roles in a pictogram. */
enum class Ink { FIG, GHOST, EQ, EQ_FILL, MARK }

/**
 * Primitive shapes on a 120 x 120 canvas.
 *
 * Anything carrying a start pose (Poly.alt, Circ.altCx/altCy, Grp.dx/dy) is
 * animated: at progress 0 it sits on the start pose, at progress 1 on the
 * declared finish pose. Everything else is static scenery.
 */
sealed interface Sh {

    /** Polyline. [alt] holds the same point count in the start position, or null. */
    class Poly(
        val pts: FloatArray,
        val alt: FloatArray?,
        val ink: Ink,
        val w: Float
    ) : Sh

    class Circ(
        val cx: Float,
        val cy: Float,
        val r: Float,
        val altCx: Float?,
        val altCy: Float?,
        val ink: Ink,
        val w: Float,
        val filled: Boolean
    ) : Sh

    class Box(
        val x: Float,
        val y: Float,
        val w: Float,
        val h: Float,
        val ink: Ink,
        val filled: Boolean
    ) : Sh

    /** Direction-of-travel indicator, drawn with an arrowhead on the last segment. */
    class Arrow(val pts: FloatArray) : Sh

    /** Children translated by ([dx], [dy]) at progress 0, settling to origin at 1. */
    class Grp(val dx: Float, val dy: Float, val children: List<Sh>) : Sh
}
