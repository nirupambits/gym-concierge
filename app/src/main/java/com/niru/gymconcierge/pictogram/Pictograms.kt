package com.niru.gymconcierge.pictogram

/**
 * Exercise pictograms, generated from the source line-art set.
 * Canvas is a 120 x 120 unit square; the renderer scales to fit.
 *
 * Poly.alt / Circ.altCx hold the START pose. Shapes without an alt are static
 * scenery. Grp carries a start-pose offset for equipment that travels with the
 * hands (barbells, dumbbells, machine handles).
 */
object Pictograms {
    const val CANVAS = 120f

    val byKey: Map<String, List<Sh>> = mapOf(
    "ohp" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(58.0f, 42.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(58.0f, 50.0f, 58.0f, 78.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(58.0f, 78.0f, 48.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(58.0f, 78.0f, 68.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(48.0f, 56.0f, 40.0f, 68.0f, 46.0f, 54.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(68.0f, 56.0f, 76.0f, 68.0f, 70.0f, 54.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(34.0f, 53.0f, 82.0f, 53.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(48.0f, 56.0f, 42.0f, 38.0f, 44.0f, 24.0f), floatArrayOf(48.0f, 56.0f, 40.0f, 68.0f, 46.0f, 54.0f), Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(68.0f, 56.0f, 74.0f, 38.0f, 72.0f, 24.0f), floatArrayOf(68.0f, 56.0f, 76.0f, 68.0f, 70.0f, 54.0f), Ink.FIG, 3.0f),
        Sh.Grp(0.0f, 31.0f, listOf(
            Sh.Poly(floatArrayOf(30.0f, 22.0f, 86.0f, 22.0f), null, Ink.EQ, 3.4f),
            Sh.Box(26.0f, 14.0f, 5.0f, 16.0f, Ink.EQ_FILL, true),
            Sh.Box(85.0f, 14.0f, 5.0f, 16.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(96.0f, 58.0f, 96.0f, 32.0f))
    ),
    "inclinedb" to listOf(
        Sh.Poly(floatArrayOf(18.0f, 100.0f, 84.0f, 54.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(28.0f, 96.0f, 28.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(76.0f, 63.0f, 76.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(88.0f, 46.0f, 7.5f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(82.0f, 51.0f, 44.0f, 78.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(44.0f, 78.0f, 30.0f, 96.0f, 18.0f, 100.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(76.0f, 58.0f, 64.0f, 52.0f, 70.0f, 42.0f), null, Ink.GHOST, 2.6f),
        Sh.Box(64.0f, 36.0f, 12.0f, 5.0f, Ink.GHOST, false),
        Sh.Poly(floatArrayOf(76.0f, 58.0f, 80.0f, 40.0f, 78.0f, 26.0f), floatArrayOf(76.0f, 58.0f, 64.0f, 52.0f, 70.0f, 42.0f), Ink.FIG, 3.0f),
        Sh.Grp(-8.0f, 16.5f, listOf(
            Sh.Poly(floatArrayOf(66.0f, 22.0f, 90.0f, 22.0f), null, Ink.EQ, 3.2f),
            Sh.Box(63.0f, 16.0f, 5.0f, 13.0f, Ink.EQ_FILL, true),
            Sh.Box(88.0f, 16.0f, 5.0f, 13.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(50.0f, 46.0f, 50.74f, 42.76f, 51.61f, 39.72f, 52.62f, 36.88f, 53.78f, 34.22f, 55.07f, 31.76f, 56.5f, 29.5f, 58.07f, 27.43f, 59.78f, 25.56f, 61.62f, 23.88f, 63.61f, 22.39f, 65.74f, 21.1f, 68.0f, 20.0f))
    ),
    "machpress" to listOf(
        Sh.Poly(floatArrayOf(30.0f, 30.0f, 30.0f, 94.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(30.0f, 94.0f, 72.0f, 94.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(40.0f, 94.0f, 40.0f, 110.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(68.0f, 94.0f, 68.0f, 110.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(96.0f, 24.0f, 96.0f, 104.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(42.0f, 42.0f, 7.5f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(42.0f, 50.0f, 42.0f, 80.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(42.0f, 80.0f, 66.0f, 86.0f, 70.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(48.0f, 58.0f, 60.0f, 62.0f, 58.0f, 50.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(48.0f, 58.0f, 70.0f, 56.0f, 88.0f, 54.0f), floatArrayOf(48.0f, 58.0f, 60.0f, 62.0f, 58.0f, 50.0f), Ink.FIG, 3.0f),
        Sh.Grp(-30.0f, -4.0f, listOf(
            Sh.Box(88.0f, 44.0f, 6.0f, 22.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(58.0f, 34.0f, 84.0f, 34.0f))
    ),
    "cablelat" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(16.0f, 108.0f, 16.0f, 96.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(16.0f, 94.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Circ(66.0f, 34.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(66.0f, 42.0f, 66.0f, 72.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(66.0f, 72.0f, 58.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(66.0f, 72.0f, 76.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(76.0f, 48.0f, 86.0f, 48.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(56.0f, 48.0f, 52.0f, 66.0f, 54.0f, 78.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(16.0f, 94.0f, 54.0f, 78.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(16.0f, 94.0f, 26.0f, 48.0f), floatArrayOf(16.0f, 94.0f, 54.0f, 78.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(56.0f, 48.0f, 40.0f, 48.0f, 26.0f, 48.0f), floatArrayOf(56.0f, 48.0f, 52.0f, 66.0f, 54.0f, 78.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(42.0f, 84.0f, 40.07f, 82.29f, 38.28f, 80.5f, 36.62f, 78.62f, 35.11f, 76.67f, 33.74f, 74.62f, 32.5f, 72.5f, 31.4f, 70.29f, 30.44f, 68.0f, 29.62f, 65.62f, 28.94f, 63.17f, 28.4f, 60.62f, 28.0f, 58.0f))
    ),
    "ohtri" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(14.0f, 12.0f, 14.0f, 60.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(14.0f, 20.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Circ(70.0f, 38.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(70.0f, 46.0f, 70.0f, 76.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(70.0f, 76.0f, 62.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(70.0f, 76.0f, 80.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(64.0f, 52.0f, 54.0f, 40.0f, 60.0f, 30.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(14.0f, 20.0f, 60.0f, 30.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(14.0f, 20.0f, 64.0f, 20.0f), floatArrayOf(14.0f, 20.0f, 60.0f, 30.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(64.0f, 52.0f, 58.0f, 34.0f, 64.0f, 20.0f), floatArrayOf(64.0f, 52.0f, 54.0f, 40.0f, 60.0f, 30.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(40.0f, 44.0f, 40.74f, 41.07f, 41.61f, 38.28f, 42.62f, 35.62f, 43.78f, 33.11f, 45.07f, 30.74f, 46.5f, 28.5f, 48.07f, 26.4f, 49.78f, 24.44f, 51.62f, 22.62f, 53.61f, 20.94f, 55.74f, 19.4f, 58.0f, 18.0f))
    ),
    "pressdown" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(96.0f, 12.0f, 96.0f, 34.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(96.0f, 20.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Circ(52.0f, 34.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(52.0f, 42.0f, 52.0f, 72.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(52.0f, 72.0f, 44.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(52.0f, 72.0f, 62.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(52.0f, 50.0f, 58.0f, 62.0f, 74.0f, 58.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(96.0f, 20.0f, 74.0f, 58.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(96.0f, 20.0f, 66.0f, 78.0f), floatArrayOf(96.0f, 20.0f, 74.0f, 58.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(52.0f, 50.0f, 58.0f, 62.0f, 66.0f, 78.0f), floatArrayOf(52.0f, 50.0f, 58.0f, 62.0f, 74.0f, 58.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(84.0f, 54.0f, 84.0f, 80.0f))
    ),
    "pullup" to listOf(
        Sh.Poly(floatArrayOf(16.0f, 16.0f, 104.0f, 16.0f), null, Ink.EQ, 3.4f),
        Sh.Poly(floatArrayOf(20.0f, 16.0f, 20.0f, 30.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(100.0f, 16.0f, 100.0f, 30.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(40.0f, 18.0f, 42.0f, 46.0f, 52.0f, 58.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(80.0f, 18.0f, 78.0f, 46.0f, 68.0f, 58.0f), null, Ink.GHOST, 2.6f),
        Sh.Circ(60.0f, 66.0f, 7.5f, null, null, Ink.GHOST, 2.6f, false),
        Sh.Poly(floatArrayOf(60.0f, 74.0f, 60.0f, 96.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(40.0f, 18.0f, 32.0f, 34.0f, 48.0f, 42.0f), floatArrayOf(40.0f, 18.0f, 42.0f, 46.0f, 52.0f, 58.0f), Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(80.0f, 18.0f, 88.0f, 34.0f, 72.0f, 42.0f), floatArrayOf(80.0f, 18.0f, 78.0f, 46.0f, 68.0f, 58.0f), Ink.FIG, 3.0f),
        Sh.Grp(0.0f, 32.0f, listOf(
            Sh.Circ(60.0f, 34.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
            Sh.Poly(floatArrayOf(60.0f, 42.0f, 60.0f, 66.0f), null, Ink.FIG, 3.0f),
            Sh.Poly(floatArrayOf(60.0f, 66.0f, 52.0f, 88.0f, 56.0f, 100.0f), null, Ink.FIG, 3.0f),
            Sh.Poly(floatArrayOf(60.0f, 66.0f, 68.0f, 88.0f, 64.0f, 100.0f), null, Ink.FIG, 3.0f),
            Sh.Box(52.0f, 70.0f, 16.0f, 5.0f, Ink.EQ_FILL, true),
            Sh.Circ(60.0f, 84.0f, 7.0f, null, null, Ink.EQ, 2.4f, false)
        )),
        Sh.Arrow(floatArrayOf(100.0f, 78.0f, 100.0f, 46.0f))
    ),
    "csrow" to listOf(
        Sh.Poly(floatArrayOf(22.0f, 96.0f, 86.0f, 48.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(32.0f, 92.0f, 32.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(78.0f, 57.0f, 78.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(90.0f, 40.0f, 7.5f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(84.0f, 45.0f, 46.0f, 74.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(46.0f, 74.0f, 34.0f, 92.0f, 22.0f, 96.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(76.0f, 56.0f, 76.0f, 76.0f, 74.0f, 88.0f), null, Ink.GHOST, 2.6f),
        Sh.Box(68.0f, 88.0f, 12.0f, 5.0f, Ink.GHOST, false),
        Sh.Poly(floatArrayOf(76.0f, 56.0f, 86.0f, 70.0f, 74.0f, 74.0f), floatArrayOf(76.0f, 56.0f, 76.0f, 76.0f, 74.0f, 88.0f), Ink.FIG, 3.0f),
        Sh.Grp(-2.0f, 16.5f, listOf(
            Sh.Poly(floatArrayOf(66.0f, 74.0f, 86.0f, 74.0f), null, Ink.EQ, 3.2f),
            Sh.Box(63.0f, 68.0f, 5.0f, 13.0f, Ink.EQ_FILL, true),
            Sh.Box(84.0f, 68.0f, 5.0f, 13.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(52.0f, 96.0f, 52.68f, 93.71f, 53.39f, 91.5f, 54.12f, 89.38f, 54.89f, 87.33f, 55.68f, 85.38f, 56.5f, 83.5f, 57.35f, 81.71f, 58.22f, 80.0f, 59.12f, 78.38f, 60.06f, 76.83f, 61.01f, 75.38f, 62.0f, 74.0f))
    ),
    "pulldown" to listOf(
        Sh.Poly(floatArrayOf(60.0f, 8.0f, 60.0f, 16.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(30.0f, 16.0f, 90.0f, 16.0f), null, Ink.EQ, 3.4f),
        Sh.Poly(floatArrayOf(36.0f, 86.0f, 84.0f, 86.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(42.0f, 86.0f, 42.0f, 110.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(78.0f, 86.0f, 78.0f, 110.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(48.0f, 54.0f, 42.0f, 34.0f, 40.0f, 22.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(72.0f, 54.0f, 78.0f, 34.0f, 80.0f, 22.0f), null, Ink.GHOST, 2.6f),
        Sh.Circ(60.0f, 40.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(60.0f, 48.0f, 60.0f, 78.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(60.0f, 78.0f, 46.0f, 86.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(60.0f, 78.0f, 74.0f, 86.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(48.0f, 54.0f, 36.0f, 46.0f, 44.0f, 56.0f), floatArrayOf(48.0f, 54.0f, 42.0f, 34.0f, 40.0f, 22.0f), Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(72.0f, 54.0f, 84.0f, 46.0f, 76.0f, 56.0f), floatArrayOf(72.0f, 54.0f, 78.0f, 34.0f, 80.0f, 22.0f), Ink.FIG, 3.0f),
        Sh.Grp(0.0f, -32.0f, listOf(
            Sh.Poly(floatArrayOf(34.0f, 54.0f, 86.0f, 54.0f), null, Ink.EQ, 3.2f)
        )),
        Sh.Arrow(floatArrayOf(100.0f, 30.0f, 100.0f, 60.0f))
    ),
    "revpec" to listOf(
        Sh.Poly(floatArrayOf(60.0f, 84.0f, 60.0f, 110.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(44.0f, 84.0f, 76.0f, 84.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(60.0f, 34.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(60.0f, 42.0f, 60.0f, 78.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(50.0f, 50.0f, 44.0f, 60.0f, 52.0f, 66.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(70.0f, 50.0f, 76.0f, 60.0f, 68.0f, 66.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(50.0f, 50.0f, 28.0f, 50.0f, 18.0f, 44.0f), floatArrayOf(50.0f, 50.0f, 44.0f, 60.0f, 52.0f, 66.0f), Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(70.0f, 50.0f, 92.0f, 50.0f, 102.0f, 44.0f), floatArrayOf(70.0f, 50.0f, 76.0f, 60.0f, 68.0f, 66.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(40.0f, 76.0f, 20.0f, 76.0f)),
        Sh.Arrow(floatArrayOf(80.0f, 76.0f, 100.0f, 76.0f))
    ),
    "inclinecurl" to listOf(
        Sh.Poly(floatArrayOf(24.0f, 102.0f, 86.0f, 50.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(34.0f, 98.0f, 34.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(78.0f, 60.0f, 78.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(90.0f, 42.0f, 7.5f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(84.0f, 47.0f, 48.0f, 76.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(48.0f, 76.0f, 34.0f, 96.0f, 22.0f, 100.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(78.0f, 54.0f, 76.0f, 76.0f, 74.0f, 90.0f), null, Ink.GHOST, 2.6f),
        Sh.Box(68.0f, 90.0f, 12.0f, 5.0f, Ink.GHOST, false),
        Sh.Poly(floatArrayOf(78.0f, 54.0f, 76.0f, 74.0f, 84.0f, 62.0f), floatArrayOf(78.0f, 54.0f, 76.0f, 76.0f, 74.0f, 90.0f), Ink.FIG, 3.0f),
        Sh.Grp(-14.0f, 37.5f, listOf(
            Sh.Poly(floatArrayOf(78.0f, 58.0f, 94.0f, 52.0f), null, Ink.EQ, 3.2f),
            Sh.Box(74.0f, 54.0f, 5.0f, 12.0f, Ink.EQ_FILL, true),
            Sh.Box(92.0f, 47.0f, 5.0f, 12.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(56.0f, 94.0f, 57.0f, 91.38f, 58.0f, 88.83f, 59.0f, 86.38f, 60.0f, 84.0f, 61.0f, 81.71f, 62.0f, 79.5f, 63.0f, 77.38f, 64.0f, 75.33f, 65.0f, 73.38f, 66.0f, 71.5f, 67.0f, 69.71f, 68.0f, 68.0f))
    ),
    "hammercurl" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(60.0f, 96.0f, 60.0f, 88.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(60.0f, 98.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Circ(60.0f, 30.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(60.0f, 38.0f, 60.0f, 70.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(60.0f, 70.0f, 52.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(60.0f, 70.0f, 68.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(50.0f, 44.0f, 46.0f, 64.0f, 52.0f, 76.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(70.0f, 44.0f, 74.0f, 64.0f, 68.0f, 76.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(60.0f, 88.0f, 60.0f, 54.0f), floatArrayOf(60.0f, 88.0f, 60.0f, 78.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(50.0f, 44.0f, 46.0f, 62.0f, 54.0f, 52.0f), floatArrayOf(50.0f, 44.0f, 46.0f, 64.0f, 52.0f, 76.0f), Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(70.0f, 44.0f, 74.0f, 62.0f, 66.0f, 52.0f), floatArrayOf(70.0f, 44.0f, 74.0f, 64.0f, 68.0f, 76.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(32.0f, 76.0f, 31.75f, 73.06f, 31.67f, 70.22f, 31.75f, 67.5f, 32.0f, 64.89f, 32.42f, 62.39f, 33.0f, 60.0f, 33.75f, 57.72f, 34.67f, 55.56f, 35.75f, 53.5f, 37.0f, 51.56f, 38.42f, 49.72f, 40.0f, 48.0f))
    ),
    "bench" to listOf(
        Sh.Poly(floatArrayOf(18.0f, 76.0f, 92.0f, 76.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(28.0f, 76.0f, 28.0f, 104.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(84.0f, 76.0f, 84.0f, 104.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(14.0f, 30.0f, 14.0f, 76.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(104.0f, 30.0f, 104.0f, 76.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(82.0f, 66.0f, 7.5f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(75.0f, 70.0f, 40.0f, 70.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(40.0f, 70.0f, 26.0f, 84.0f, 14.0f, 88.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(68.0f, 68.0f, 74.0f, 56.0f, 66.0f, 48.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(44.0f, 48.0f, 90.0f, 48.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(68.0f, 68.0f, 70.0f, 50.0f, 66.0f, 34.0f), floatArrayOf(68.0f, 68.0f, 74.0f, 56.0f, 66.0f, 48.0f), Ink.FIG, 3.0f),
        Sh.Grp(0.0f, 18.0f, listOf(
            Sh.Poly(floatArrayOf(40.0f, 30.0f, 94.0f, 30.0f), null, Ink.EQ, 3.4f),
            Sh.Box(36.0f, 22.0f, 5.0f, 16.0f, Ink.EQ_FILL, true),
            Sh.Box(93.0f, 22.0f, 5.0f, 16.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(30.0f, 58.0f, 30.0f, 32.0f))
    ),
    "dbpress" to listOf(
        Sh.Poly(floatArrayOf(34.0f, 30.0f, 34.0f, 86.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(34.0f, 86.0f, 74.0f, 86.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(42.0f, 86.0f, 42.0f, 110.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(70.0f, 86.0f, 70.0f, 110.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(46.0f, 42.0f, 7.5f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(46.0f, 50.0f, 46.0f, 78.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(46.0f, 78.0f, 68.0f, 84.0f, 72.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(54.0f, 56.0f, 64.0f, 62.0f, 62.0f, 48.0f), null, Ink.GHOST, 2.6f),
        Sh.Box(56.0f, 42.0f, 12.0f, 5.0f, Ink.GHOST, false),
        Sh.Poly(floatArrayOf(54.0f, 56.0f, 64.0f, 40.0f, 62.0f, 24.0f), floatArrayOf(54.0f, 56.0f, 64.0f, 62.0f, 62.0f, 48.0f), Ink.FIG, 3.0f),
        Sh.Grp(0.0f, 22.5f, listOf(
            Sh.Poly(floatArrayOf(50.0f, 22.0f, 74.0f, 22.0f), null, Ink.EQ, 3.2f),
            Sh.Box(47.0f, 15.0f, 5.0f, 14.0f, Ink.EQ_FILL, true),
            Sh.Box(72.0f, 15.0f, 5.0f, 14.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(88.0f, 56.0f, 88.0f, 28.0f))
    ),
    "fly" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(10.0f, 20.0f, 10.0f, 56.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(10.0f, 30.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Poly(floatArrayOf(110.0f, 20.0f, 110.0f, 56.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(110.0f, 30.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Circ(60.0f, 34.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(60.0f, 42.0f, 60.0f, 72.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(60.0f, 72.0f, 52.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(60.0f, 72.0f, 68.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(50.0f, 50.0f, 30.0f, 44.0f, 16.0f, 34.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(70.0f, 50.0f, 90.0f, 44.0f, 104.0f, 34.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(10.0f, 30.0f, 56.0f, 66.0f), floatArrayOf(10.0f, 30.0f, 16.0f, 34.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(110.0f, 30.0f, 64.0f, 66.0f), floatArrayOf(110.0f, 30.0f, 104.0f, 34.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(50.0f, 50.0f, 44.0f, 62.0f, 56.0f, 66.0f), floatArrayOf(50.0f, 50.0f, 30.0f, 44.0f, 16.0f, 34.0f), Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(70.0f, 50.0f, 76.0f, 62.0f, 64.0f, 66.0f), floatArrayOf(70.0f, 50.0f, 90.0f, 44.0f, 104.0f, 34.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(28.0f, 84.0f, 48.0f, 84.0f)),
        Sh.Arrow(floatArrayOf(92.0f, 84.0f, 72.0f, 84.0f))
    ),
    "lateral" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(60.0f, 34.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(60.0f, 42.0f, 60.0f, 72.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(60.0f, 72.0f, 52.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(60.0f, 72.0f, 68.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(50.0f, 50.0f, 46.0f, 66.0f, 48.0f, 80.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(70.0f, 50.0f, 74.0f, 66.0f, 72.0f, 80.0f), null, Ink.GHOST, 2.6f),
        Sh.Box(42.0f, 80.0f, 12.0f, 5.0f, Ink.GHOST, false),
        Sh.Box(66.0f, 80.0f, 12.0f, 5.0f, Ink.GHOST, false),
        Sh.Poly(floatArrayOf(50.0f, 50.0f, 34.0f, 48.0f, 20.0f, 48.0f), floatArrayOf(50.0f, 50.0f, 46.0f, 66.0f, 48.0f, 80.0f), Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(70.0f, 50.0f, 86.0f, 48.0f, 100.0f, 48.0f), floatArrayOf(70.0f, 50.0f, 74.0f, 66.0f, 72.0f, 80.0f), Ink.FIG, 3.0f),
        Sh.Grp(27.0f, 34.5f, listOf(
            Sh.Poly(floatArrayOf(12.0f, 48.0f, 30.0f, 48.0f), null, Ink.EQ, 3.2f),
            Sh.Box(9.0f, 41.0f, 5.0f, 14.0f, Ink.EQ_FILL, true),
            Sh.Box(28.0f, 41.0f, 5.0f, 14.0f, Ink.EQ_FILL, true)
        )),
        Sh.Grp(-27.0f, 34.5f, listOf(
            Sh.Poly(floatArrayOf(90.0f, 48.0f, 108.0f, 48.0f), null, Ink.EQ, 3.2f),
            Sh.Box(87.0f, 41.0f, 5.0f, 14.0f, Ink.EQ_FILL, true),
            Sh.Box(106.0f, 41.0f, 5.0f, 14.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(40.0f, 84.0f, 38.07f, 82.32f, 36.28f, 80.61f, 34.62f, 78.88f, 33.11f, 77.11f, 31.74f, 75.32f, 30.5f, 73.5f, 29.4f, 71.65f, 28.44f, 69.78f, 27.62f, 67.88f, 26.94f, 65.94f, 26.4f, 63.99f, 26.0f, 62.0f)),
        Sh.Arrow(floatArrayOf(80.0f, 84.0f, 81.93f, 82.32f, 83.72f, 80.61f, 85.38f, 78.88f, 86.89f, 77.11f, 88.26f, 75.32f, 89.5f, 73.5f, 90.6f, 71.65f, 91.56f, 69.78f, 92.38f, 67.88f, 93.06f, 65.94f, 93.6f, 63.99f, 94.0f, 62.0f))
    ),
    "skull" to listOf(
        Sh.Poly(floatArrayOf(18.0f, 78.0f, 92.0f, 78.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(28.0f, 78.0f, 28.0f, 104.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(84.0f, 78.0f, 84.0f, 104.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(82.0f, 68.0f, 7.5f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(75.0f, 72.0f, 40.0f, 72.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(40.0f, 72.0f, 26.0f, 86.0f, 14.0f, 90.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(68.0f, 70.0f, 56.0f, 56.0f, 70.0f, 46.0f), null, Ink.GHOST, 2.6f),
        Sh.Box(64.0f, 40.0f, 12.0f, 5.0f, Ink.GHOST, false),
        Sh.Poly(floatArrayOf(68.0f, 70.0f, 64.0f, 52.0f, 60.0f, 36.0f), floatArrayOf(68.0f, 70.0f, 56.0f, 56.0f, 70.0f, 46.0f), Ink.FIG, 3.0f),
        Sh.Grp(10.0f, 8.5f, listOf(
            Sh.Poly(floatArrayOf(48.0f, 34.0f, 72.0f, 34.0f), null, Ink.EQ, 3.2f),
            Sh.Box(45.0f, 27.0f, 5.0f, 14.0f, Ink.EQ_FILL, true),
            Sh.Box(70.0f, 27.0f, 5.0f, 14.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(84.0f, 34.0f, 82.62f, 32.08f, 81.17f, 30.33f, 79.62f, 28.75f, 78.0f, 27.33f, 76.29f, 26.08f, 74.5f, 25.0f, 72.62f, 24.08f, 70.67f, 23.33f, 68.62f, 22.75f, 66.5f, 22.33f, 64.29f, 22.08f, 62.0f, 22.0f))
    ),
    "legpress" to listOf(
        Sh.Poly(floatArrayOf(12.0f, 44.0f, 12.0f, 96.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(12.0f, 96.0f, 44.0f, 96.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(24.0f, 52.0f, 7.5f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(30.0f, 58.0f, 52.0f, 74.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(52.0f, 74.0f, 74.0f, 62.0f, 70.0f, 88.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(62.0f, 96.0f, 86.0f, 80.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(52.0f, 74.0f, 80.0f, 76.0f, 100.0f, 82.0f), floatArrayOf(52.0f, 74.0f, 74.0f, 62.0f, 70.0f, 88.0f), Ink.FIG, 3.0f),
        Sh.Grp(-28.0f, 9.0f, listOf(
            Sh.Poly(floatArrayOf(94.0f, 60.0f, 110.0f, 98.0f), null, Ink.EQ, 3.4f)
        )),
        Sh.Arrow(floatArrayOf(56.0f, 40.0f, 86.0f, 52.0f))
    ),
    "row" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(30.0f, 40.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(37.0f, 44.0f, 72.0f, 62.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(72.0f, 62.0f, 74.0f, 86.0f, 70.0f, 106.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(46.0f, 52.0f, 44.0f, 74.0f, 46.0f, 90.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(24.0f, 90.0f, 70.0f, 90.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(46.0f, 52.0f, 58.0f, 62.0f, 46.0f, 68.0f), floatArrayOf(46.0f, 52.0f, 44.0f, 74.0f, 46.0f, 90.0f), Ink.FIG, 3.0f),
        Sh.Grp(0.0f, 22.0f, listOf(
            Sh.Poly(floatArrayOf(24.0f, 68.0f, 70.0f, 68.0f), null, Ink.EQ, 3.4f),
            Sh.Box(20.0f, 60.0f, 5.0f, 16.0f, Ink.EQ_FILL, true),
            Sh.Box(69.0f, 60.0f, 5.0f, 16.0f, Ink.EQ_FILL, true)
        )),
        Sh.Arrow(floatArrayOf(92.0f, 92.0f, 92.0f, 66.0f))
    ),
    "chinup" to listOf(
        Sh.Poly(floatArrayOf(16.0f, 16.0f, 104.0f, 16.0f), null, Ink.EQ, 3.4f),
        Sh.Poly(floatArrayOf(20.0f, 16.0f, 20.0f, 30.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(100.0f, 16.0f, 100.0f, 30.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(46.0f, 18.0f, 46.0f, 46.0f, 54.0f, 58.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(74.0f, 18.0f, 74.0f, 46.0f, 66.0f, 58.0f), null, Ink.GHOST, 2.6f),
        Sh.Circ(60.0f, 66.0f, 7.5f, null, null, Ink.GHOST, 2.6f, false),
        Sh.Poly(floatArrayOf(60.0f, 74.0f, 60.0f, 96.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(46.0f, 18.0f, 38.0f, 32.0f, 52.0f, 40.0f), floatArrayOf(46.0f, 18.0f, 46.0f, 46.0f, 54.0f, 58.0f), Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(74.0f, 18.0f, 82.0f, 32.0f, 68.0f, 40.0f), floatArrayOf(74.0f, 18.0f, 74.0f, 46.0f, 66.0f, 58.0f), Ink.FIG, 3.0f),
        Sh.Grp(0.0f, 34.0f, listOf(
            Sh.Circ(60.0f, 32.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
            Sh.Poly(floatArrayOf(60.0f, 40.0f, 60.0f, 66.0f), null, Ink.FIG, 3.0f),
            Sh.Poly(floatArrayOf(60.0f, 66.0f, 52.0f, 88.0f, 58.0f, 100.0f), null, Ink.FIG, 3.0f),
            Sh.Poly(floatArrayOf(60.0f, 66.0f, 68.0f, 88.0f, 62.0f, 100.0f), null, Ink.FIG, 3.0f)
        )),
        Sh.Arrow(floatArrayOf(100.0f, 78.0f, 100.0f, 46.0f))
    ),
    "cablerow" to listOf(
        Sh.Poly(floatArrayOf(20.0f, 92.0f, 62.0f, 92.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(26.0f, 92.0f, 26.0f, 110.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(56.0f, 92.0f, 56.0f, 110.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(108.0f, 40.0f, 108.0f, 80.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(108.0f, 58.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Circ(38.0f, 44.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(38.0f, 52.0f, 38.0f, 80.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(38.0f, 80.0f, 66.0f, 84.0f, 72.0f, 100.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(46.0f, 58.0f, 70.0f, 58.0f, 90.0f, 58.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(108.0f, 58.0f, 90.0f, 58.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(108.0f, 58.0f, 44.0f, 70.0f), floatArrayOf(108.0f, 58.0f, 90.0f, 58.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(46.0f, 58.0f, 34.0f, 66.0f, 44.0f, 70.0f), floatArrayOf(46.0f, 58.0f, 70.0f, 58.0f, 90.0f, 58.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(86.0f, 36.0f, 52.0f, 36.0f))
    ),
    "sapulldown" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(14.0f, 10.0f, 14.0f, 40.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(14.0f, 18.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Circ(66.0f, 40.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(66.0f, 48.0f, 62.0f, 76.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(62.0f, 76.0f, 54.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(62.0f, 76.0f, 70.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(58.0f, 54.0f, 40.0f, 38.0f, 26.0f, 26.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(14.0f, 18.0f, 26.0f, 26.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(14.0f, 18.0f, 48.0f, 84.0f), floatArrayOf(14.0f, 18.0f, 26.0f, 26.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(58.0f, 54.0f, 52.0f, 70.0f, 48.0f, 84.0f), floatArrayOf(58.0f, 54.0f, 40.0f, 38.0f, 26.0f, 26.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(28.0f, 40.0f, 27.76f, 44.26f, 27.72f, 48.39f, 27.88f, 52.38f, 28.22f, 56.22f, 28.76f, 59.93f, 29.5f, 63.5f, 30.43f, 66.93f, 31.56f, 70.22f, 32.88f, 73.38f, 34.39f, 76.39f, 36.1f, 79.26f, 38.0f, 82.0f))
    ),
    "cablecurl" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(96.0f, 100.0f, 96.0f, 90.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(96.0f, 102.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Circ(56.0f, 30.0f, 8.0f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(56.0f, 38.0f, 56.0f, 70.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(56.0f, 70.0f, 48.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(56.0f, 70.0f, 64.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(56.0f, 46.0f, 54.0f, 66.0f, 64.0f, 76.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(96.0f, 90.0f, 64.0f, 76.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(96.0f, 90.0f, 66.0f, 52.0f), floatArrayOf(96.0f, 90.0f, 64.0f, 76.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(56.0f, 46.0f, 54.0f, 64.0f, 66.0f, 52.0f), floatArrayOf(56.0f, 46.0f, 54.0f, 66.0f, 64.0f, 76.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(84.0f, 74.0f, 83.32f, 71.07f, 82.61f, 68.28f, 81.88f, 65.62f, 81.11f, 63.11f, 80.32f, 60.74f, 79.5f, 58.5f, 78.65f, 56.4f, 77.78f, 54.44f, 76.88f, 52.62f, 75.94f, 50.94f, 74.99f, 49.4f, 74.0f, 48.0f))
    ),
    "cablecrunch" to listOf(
        Sh.Poly(floatArrayOf(14.0f, 112.0f, 106.0f, 112.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(18.0f, 10.0f, 18.0f, 40.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(18.0f, 18.0f, 3.5f, null, null, Ink.EQ_FILL, 0.0f, true),
        Sh.Poly(floatArrayOf(64.0f, 88.0f, 84.0f, 100.0f, 64.0f, 104.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(64.0f, 88.0f, 64.0f, 72.0f, 64.0f, 56.0f), null, Ink.GHOST, 2.6f),
        Sh.Circ(64.0f, 46.0f, 7.5f, null, null, Ink.GHOST, 2.6f, false),
        Sh.Poly(floatArrayOf(60.0f, 54.0f, 44.0f, 42.0f, 34.0f, 30.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(18.0f, 18.0f, 34.0f, 30.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(18.0f, 18.0f, 30.0f, 28.0f), floatArrayOf(18.0f, 18.0f, 34.0f, 30.0f), Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(64.0f, 88.0f, 54.0f, 70.0f, 48.0f, 58.0f), floatArrayOf(64.0f, 88.0f, 64.0f, 72.0f, 64.0f, 56.0f), Ink.FIG, 3.0f),
        Sh.Circ(42.0f, 52.0f, 7.5f, 64.0f, 46.0f, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(46.0f, 46.0f, 36.0f, 36.0f, 30.0f, 28.0f), floatArrayOf(60.0f, 54.0f, 44.0f, 42.0f, 34.0f, 30.0f), Ink.FIG, 3.0f),
        Sh.Arrow(floatArrayOf(86.0f, 46.0f, 86.24f, 49.92f, 86.28f, 53.67f, 86.12f, 57.25f, 85.78f, 60.67f, 85.24f, 63.92f, 84.5f, 67.0f, 83.57f, 69.92f, 82.44f, 72.67f, 81.12f, 75.25f, 79.61f, 77.67f, 77.9f, 79.92f, 76.0f, 82.0f))
    ),
    "legcurl" to listOf(
        Sh.Poly(floatArrayOf(16.0f, 34.0f, 16.0f, 88.0f), null, Ink.EQ, 2.4f),
        Sh.Poly(floatArrayOf(16.0f, 88.0f, 56.0f, 88.0f), null, Ink.EQ, 2.4f),
        Sh.Circ(28.0f, 46.0f, 7.5f, null, null, Ink.FIG, 3.0f, false),
        Sh.Poly(floatArrayOf(34.0f, 52.0f, 58.0f, 66.0f), null, Ink.FIG, 3.0f),
        Sh.Poly(floatArrayOf(58.0f, 66.0f, 78.0f, 66.0f, 96.0f, 66.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(88.0f, 60.0f, 88.0f, 74.0f), null, Ink.GHOST, 2.6f),
        Sh.Poly(floatArrayOf(58.0f, 66.0f, 86.0f, 66.0f, 84.0f, 92.0f), floatArrayOf(58.0f, 66.0f, 78.0f, 66.0f, 96.0f, 66.0f), Ink.FIG, 3.0f),
        Sh.Grp(3.0f, -25.0f, listOf(
            Sh.Poly(floatArrayOf(76.0f, 92.0f, 94.0f, 92.0f), null, Ink.EQ, 3.2f)
        )),
        Sh.Arrow(floatArrayOf(104.0f, 60.0f, 104.53f, 63.9f, 104.78f, 67.61f, 104.75f, 71.12f, 104.44f, 74.44f, 103.86f, 77.57f, 103.0f, 80.5f, 101.86f, 83.24f, 100.44f, 85.78f, 98.75f, 88.12f, 96.78f, 90.28f, 94.53f, 92.24f, 92.0f, 94.0f))
    )
    )
}
