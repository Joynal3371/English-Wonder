package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.sin

/**
 * Gently blurred storybook wallpaper reserved exclusively for the category grid screens
 * ("Categories" and "Select a Category") so colorful category cards stand out clearly.
 */
@Composable
fun BlurredCategoriesBackground(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFC5E3FF),
                        Color(0xFFC7F4E8),
                        Color(0xFFE2D8FF),
                        Color(0xFFFFE3C2)
                    )
                )
            )
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .blur(radius = 2.dp)
        ) {
            drawIntricateCategoriesBackground(blurred = true)
        }
    }
}

/**
 * Rich, playful storybook wallpaper built from attractive miniature illustrations:
 * kites, sailboats, aeroplanes, toy cars, cute cats, guitars, open books, and rockets.
 *
 * @param subtle Uses a softer translucent tint for study/quiz screens so foreground word visuals
 *               stay effortlessly clear while preserving the cohesive app motif.
 * @param blurred Uses softer diffused alphas for blurred category picker backdrops.
 */
fun DrawScope.drawIntricateCategoriesBackground(
    subtle: Boolean = false,
    blurred: Boolean = false
) {
    val w = size.width
    val h = size.height

    // 1. Cheerful pastel daylight gradient base (never flat white)
    val gradientColors = if (subtle) {
        listOf(
            Color(0xFFE6F2FF),
            Color(0xFFE8FAF3),
            Color(0xFFF1ECFF),
            Color(0xFFFFF2E2)
        )
    } else {
        listOf(
            Color(0xFFC5E3FF),
            Color(0xFFC7F4E8),
            Color(0xFFE2D8FF),
            Color(0xFFFFE3C2)
        )
    }
    drawRect(
        brush = Brush.linearGradient(
            colors = gradientColors,
            start = Offset(0f, 0f),
            end = Offset(w, h)
        )
    )

    // 2. Soft luminous sky/meadow glow accents
    val haloAlpha = if (subtle) 0.14f else 0.24f
    listOf(
        Triple(Offset(w * 0.90f, h * 0.12f), w * 0.42f, Color(0xFF60A5FA).copy(alpha = haloAlpha)),
        Triple(Offset(w * 0.08f, h * 0.38f), w * 0.36f, Color(0xFF34D399).copy(alpha = haloAlpha)),
        Triple(Offset(w * 0.90f, h * 0.68f), w * 0.38f, Color(0xFFA78BFA).copy(alpha = haloAlpha)),
        Triple(Offset(w * 0.15f, h * 0.92f), w * 0.42f, Color(0xFFFBBF24).copy(alpha = haloAlpha))
    ).forEach { (center, radius, color) ->
        drawCircle(color = color, radius = radius, center = center)
    }

    // 3. Soft flowing ribbon trails across the background
    val ribbonStroke = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round)
    val stepY = 108.dp.toPx()
    var rowIdx = 0
    var y = 36.dp.toPx()
    while (y < h + stepY) {
        val wavePath = Path().apply {
            moveTo(0f, y)
            val segments = 6
            val segW = w / segments
            for (s in 0 until segments) {
                val x1 = s * segW + segW * 0.5f
                val x2 = (s + 1) * segW
                val amp = if ((s + rowIdx) % 2 == 0) 18.dp.toPx() else -18.dp.toPx()
                quadraticTo(x1, y + amp, x2, y)
            }
        }
        drawPath(
            path = wavePath,
            color = Color.White.copy(alpha = if (subtle) 0.42f else 0.52f),
            style = ribbonStroke
        )
        y += stepY
        rowIdx++
    }

    // 4. Intricate staggered wallpaper of tiny kites, boats, aeroplanes, cars, cats, guitars, books, rockets
    val cell = 72.dp.toPx()
    val motifScale = 13.5.dp.toPx()
    val fillAlpha = when {
        subtle -> 0.22f
        blurred -> 0.31f
        else -> 0.36f
    }
    val outlineAlpha = when {
        subtle -> 0.24f
        blurred -> 0.32f
        else -> 0.38f
    }

    val palettePairs = listOf(
        Color(0xFFEF4444) to Color(0xFFFBBF24), // Coral & Sunny Gold
        Color(0xFF0284C7) to Color(0xFF38BDF8), // Cobalt & Sky
        Color(0xFF10B981) to Color(0xFFF59E0B), // Emerald & Amber
        Color(0xFF7C3AED) to Color(0xFFF472B6), // Violet & Pink
        Color(0xFFEA580C) to Color(0xFF0EA5E9), // Orange & Cyan
        Color(0xFFD97706) to Color(0xFFEC4899)  // Honey & Rose
    )

    val cols = (w / cell).toInt() + 2
    val rows = (h / cell).toInt() + 2
    for (r in 0..rows) {
        for (c in 0..cols) {
            val offsetX = if (r % 2 == 1) cell * 0.5f else 0f
            val jitterX = sin((r * 13 + c * 7).toFloat()) * 4.dp.toPx()
            val jitterY = sin((r * 5 + c * 17).toFloat()) * 4.dp.toPx()
            val cx = c * cell + offsetX + jitterX
            val cy = r * cell + jitterY

            val (pRaw, sRaw) = palettePairs[(r * 5 + c * 3) % palettePairs.size]
            val primary = pRaw.copy(alpha = fillAlpha)
            val secondary = sRaw.copy(alpha = fillAlpha)
            val outline = pRaw.copy(alpha = outlineAlpha)
            val tilt = ((r * 19 + c * 13) % 29 - 14).toFloat()
            val kind = (r * 3 + c) % 8

            rotate(degrees = tilt, pivot = Offset(cx, cy)) {
                when (kind) {
                    0 -> drawMiniKite(cx, cy, motifScale, primary, secondary, outline)
                    1 -> drawMiniSailboat(cx, cy, motifScale, primary, secondary, outline)
                    2 -> drawMiniAeroplane(cx, cy, motifScale, primary, secondary, outline)
                    3 -> drawMiniCar(cx, cy, motifScale, primary, secondary, outline)
                    4 -> drawMiniCat(cx, cy, motifScale, primary, secondary, outline)
                    5 -> drawMiniGuitar(cx, cy, motifScale, primary, secondary, outline)
                    6 -> drawMiniBook(cx, cy, motifScale, primary, secondary, outline)
                    else -> drawMiniRocket(cx, cy, motifScale, primary, secondary, outline)
                }
            }

            // Tiny companion star dot between motifs for extra intricacy
            drawCircle(
                color = Color.White.copy(alpha = if (subtle) 0.45f else 0.65f),
                radius = 2.dp.toPx(),
                center = Offset(cx + cell * 0.34f, cy + cell * 0.28f)
            )
        }
    }
}

private fun DrawScope.drawMiniKite(
    cx: Float,
    cy: Float,
    s: Float,
    primary: Color,
    secondary: Color,
    outline: Color
) {
    val stroke = Stroke(width = 1.25.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    val leftHalf = Path().apply {
        moveTo(cx, cy - s * 0.95f)
        lineTo(cx - s * 0.68f, cy - s * 0.1f)
        lineTo(cx, cy + s * 0.85f)
        close()
    }
    val rightHalf = Path().apply {
        moveTo(cx, cy - s * 0.95f)
        lineTo(cx + s * 0.68f, cy - s * 0.1f)
        lineTo(cx, cy + s * 0.85f)
        close()
    }
    drawPath(leftHalf, color = primary)
    drawPath(rightHalf, color = secondary)
    drawLine(outline, Offset(cx, cy - s * 0.95f), Offset(cx, cy + s * 0.85f), strokeWidth = stroke.width)
    drawLine(outline, Offset(cx - s * 0.68f, cy - s * 0.1f), Offset(cx + s * 0.68f, cy - s * 0.1f), strokeWidth = stroke.width)

    // Flowing kite tail ribbon
    val tail = Path().apply {
        moveTo(cx, cy + s * 0.85f)
        quadraticTo(cx - s * 0.45f, cy + s * 1.25f, cx + s * 0.2f, cy + s * 1.65f)
    }
    drawPath(tail, color = outline, style = stroke)
    drawCircle(color = secondary, radius = 2.dp.toPx(), center = Offset(cx - s * 0.15f, cy + s * 1.22f))
}

private fun DrawScope.drawMiniSailboat(
    cx: Float,
    cy: Float,
    s: Float,
    hullColor: Color,
    sailColor: Color,
    outline: Color
) {
    val stroke = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    // Mast
    drawLine(outline, Offset(cx, cy - s * 0.95f), Offset(cx, cy + s * 0.35f), strokeWidth = stroke.width)
    // Main sail
    val mainSail = Path().apply {
        moveTo(cx, cy - s * 0.9f)
        lineTo(cx + s * 0.78f, cy + s * 0.22f)
        lineTo(cx, cy + s * 0.22f)
        close()
    }
    drawPath(mainSail, color = sailColor)
    drawPath(mainSail, color = outline, style = stroke)
    // Front jib sail
    val jib = Path().apply {
        moveTo(cx - s * 0.08f, cy - s * 0.65f)
        lineTo(cx - s * 0.62f, cy + s * 0.22f)
        lineTo(cx - s * 0.08f, cy + s * 0.22f)
        close()
    }
    drawPath(jib, color = Color.White.copy(alpha = 0.55f))
    drawPath(jib, color = outline, style = stroke)
    // Curved boat hull
    val hull = Path().apply {
        moveTo(cx - s * 0.88f, cy + s * 0.35f)
        lineTo(cx + s * 0.88f, cy + s * 0.35f)
        lineTo(cx + s * 0.56f, cy + s * 0.78f)
        lineTo(cx - s * 0.56f, cy + s * 0.78f)
        close()
    }
    drawPath(hull, color = hullColor)
    drawPath(hull, color = outline, style = stroke)
    // Tiny water ripple
    drawLine(
        color = outline,
        start = Offset(cx - s * 0.72f, cy + s * 0.98f),
        end = Offset(cx + s * 0.72f, cy + s * 0.98f),
        strokeWidth = 1.1.dp.toPx(),
        cap = StrokeCap.Round
    )
}

private fun DrawScope.drawMiniAeroplane(
    cx: Float,
    cy: Float,
    s: Float,
    bodyColor: Color,
    wingColor: Color,
    outline: Color
) {
    val stroke = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    // Top & bottom swept wings
    val wing = Path().apply {
        moveTo(cx - s * 0.1f, cy - s * 0.18f)
        lineTo(cx - s * 0.38f, cy - s * 0.88f)
        lineTo(cx + s * 0.05f, cy - s * 0.88f)
        lineTo(cx + s * 0.32f, cy - s * 0.18f)
        close()
    }
    val bottomWing = Path().apply {
        moveTo(cx - s * 0.1f, cy + s * 0.18f)
        lineTo(cx - s * 0.38f, cy + s * 0.88f)
        lineTo(cx + s * 0.05f, cy + s * 0.88f)
        lineTo(cx + s * 0.32f, cy + s * 0.18f)
        close()
    }
    drawPath(wing, color = wingColor)
    drawPath(bottomWing, color = wingColor)

    // Fuselage & tail fin
    val tail = Path().apply {
        moveTo(cx - s * 0.78f, cy)
        lineTo(cx - s * 0.98f, cy - s * 0.45f)
        lineTo(cx - s * 0.62f, cy - s * 0.45f)
        lineTo(cx - s * 0.48f, cy)
        close()
    }
    drawPath(tail, color = wingColor)
    drawRoundRect(
        color = bodyColor,
        topLeft = Offset(cx - s * 0.82f, cy - s * 0.24f),
        size = Size(s * 1.68f, s * 0.48f),
        cornerRadius = CornerRadius(s * 0.24f, s * 0.24f)
    )
    drawRoundRect(
        color = outline,
        topLeft = Offset(cx - s * 0.82f, cy - s * 0.24f),
        size = Size(s * 1.68f, s * 0.48f),
        cornerRadius = CornerRadius(s * 0.24f, s * 0.24f),
        style = stroke
    )
    // Cockpit window + nose propeller
    drawCircle(color = Color.White.copy(alpha = 0.72f), radius = s * 0.13f, center = Offset(cx + s * 0.42f, cy))
    drawLine(outline, Offset(cx + s * 0.90f, cy - s * 0.36f), Offset(cx + s * 0.90f, cy + s * 0.36f), strokeWidth = 1.4.dp.toPx(), cap = StrokeCap.Round)
}

private fun DrawScope.drawMiniCar(
    cx: Float,
    cy: Float,
    s: Float,
    carColor: Color,
    glassColor: Color,
    outline: Color
) {
    val stroke = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    // Upper cabin
    drawRoundRect(
        color = carColor,
        topLeft = Offset(cx - s * 0.56f, cy - s * 0.52f),
        size = Size(s * 1.12f, s * 0.62f),
        cornerRadius = CornerRadius(s * 0.26f, s * 0.26f)
    )
    // Windshield
    drawRoundRect(
        color = glassColor,
        topLeft = Offset(cx - s * 0.40f, cy - s * 0.40f),
        size = Size(s * 0.80f, s * 0.32f),
        cornerRadius = CornerRadius(s * 0.14f, s * 0.14f)
    )
    // Lower car body
    drawRoundRect(
        color = carColor,
        topLeft = Offset(cx - s * 0.92f, cy - s * 0.08f),
        size = Size(s * 1.84f, s * 0.56f),
        cornerRadius = CornerRadius(s * 0.24f, s * 0.24f)
    )
    drawRoundRect(
        color = outline,
        topLeft = Offset(cx - s * 0.92f, cy - s * 0.08f),
        size = Size(s * 1.84f, s * 0.56f),
        cornerRadius = CornerRadius(s * 0.24f, s * 0.24f),
        style = stroke
    )
    // Wheels with bright hubcaps
    listOf(cx - s * 0.50f, cx + s * 0.50f).forEach { wx ->
        drawCircle(color = outline, radius = s * 0.26f, center = Offset(wx, cy + s * 0.50f))
        drawCircle(color = Color.White.copy(alpha = 0.8f), radius = s * 0.11f, center = Offset(wx, cy + s * 0.50f))
    }
}

private fun DrawScope.drawMiniCat(
    cx: Float,
    cy: Float,
    s: Float,
    furColor: Color,
    pinkAccent: Color,
    outline: Color
) {
    val stroke = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    // Curled tail beside head
    val tail = Path().apply {
        moveTo(cx + s * 0.45f, cy + s * 0.55f)
        quadraticTo(cx + s * 1.05f, cy + s * 0.45f, cx + s * 0.88f, cy - s * 0.15f)
    }
    drawPath(tail, color = outline, style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round))

    // Left & Right pointed cat ears
    val leftEar = Path().apply {
        moveTo(cx - s * 0.62f, cy - s * 0.12f)
        lineTo(cx - s * 0.56f, cy - s * 0.84f)
        lineTo(cx - s * 0.12f, cy - s * 0.46f)
        close()
    }
    val rightEar = Path().apply {
        moveTo(cx + s * 0.62f, cy - s * 0.12f)
        lineTo(cx + s * 0.56f, cy - s * 0.84f)
        lineTo(cx + s * 0.12f, cy - s * 0.46f)
        close()
    }
    drawPath(leftEar, color = furColor)
    drawPath(rightEar, color = furColor)
    drawPath(leftEar, color = outline, style = stroke)
    drawPath(rightEar, color = outline, style = stroke)

    // Cute round face
    drawOval(
        color = furColor,
        topLeft = Offset(cx - s * 0.70f, cy - s * 0.52f),
        size = Size(s * 1.40f, s * 1.15f)
    )
    drawOval(
        color = outline,
        topLeft = Offset(cx - s * 0.70f, cy - s * 0.52f),
        size = Size(s * 1.40f, s * 1.15f),
        style = stroke
    )
    // Eyes & tiny nose
    drawCircle(color = outline, radius = 1.5.dp.toPx(), center = Offset(cx - s * 0.25f, cy - s * 0.05f))
    drawCircle(color = outline, radius = 1.5.dp.toPx(), center = Offset(cx + s * 0.25f, cy - s * 0.05f))
    drawCircle(color = pinkAccent, radius = 1.7.dp.toPx(), center = Offset(cx, cy + s * 0.14f))
    // Whiskers
    drawLine(outline, Offset(cx - s * 0.45f, cy + s * 0.10f), Offset(cx - s * 0.88f, cy + s * 0.04f), strokeWidth = 1.dp.toPx())
    drawLine(outline, Offset(cx - s * 0.45f, cy + s * 0.22f), Offset(cx - s * 0.88f, cy + s * 0.28f), strokeWidth = 1.dp.toPx())
    drawLine(outline, Offset(cx + s * 0.45f, cy + s * 0.10f), Offset(cx + s * 0.88f, cy + s * 0.04f), strokeWidth = 1.dp.toPx())
    drawLine(outline, Offset(cx + s * 0.45f, cy + s * 0.22f), Offset(cx + s * 0.88f, cy + s * 0.28f), strokeWidth = 1.dp.toPx())
}

private fun DrawScope.drawMiniGuitar(
    cx: Float,
    cy: Float,
    s: Float,
    woodColor: Color,
    accentColor: Color,
    outline: Color
) {
    val stroke = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round)
    // Figure-8 acoustic guitar body
    drawCircle(color = woodColor, radius = s * 0.48f, center = Offset(cx, cy + s * 0.42f))
    drawCircle(color = woodColor, radius = s * 0.36f, center = Offset(cx, cy - s * 0.02f))
    drawCircle(color = outline, radius = s * 0.48f, center = Offset(cx, cy + s * 0.42f), style = stroke)
    // Sound hole & bridge
    drawCircle(color = outline, radius = s * 0.16f, center = Offset(cx, cy + s * 0.08f))
    drawLine(accentColor, Offset(cx - s * 0.18f, cy + s * 0.52f), Offset(cx + s * 0.18f, cy + s * 0.52f), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
    // Guitar neck & headstock
    drawLine(outline, Offset(cx, cy - s * 0.34f), Offset(cx, cy - s * 1.02f), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
    drawRoundRect(
        color = accentColor,
        topLeft = Offset(cx - s * 0.12f, cy - s * 1.15f),
        size = Size(s * 0.24f, s * 0.22f),
        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
    )
}

private fun DrawScope.drawMiniBook(
    cx: Float,
    cy: Float,
    s: Float,
    coverColor: Color,
    ribbonColor: Color,
    outline: Color
) {
    val stroke = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    // Cover backing
    drawRoundRect(
        color = coverColor,
        topLeft = Offset(cx - s * 0.88f, cy - s * 0.56f),
        size = Size(s * 1.76f, s * 1.16f),
        cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
    )
    // Left & right open pages
    val leftPage = Path().apply {
        moveTo(cx, cy - s * 0.44f)
        quadraticTo(cx - s * 0.44f, cy - s * 0.60f, cx - s * 0.78f, cy - s * 0.44f)
        lineTo(cx - s * 0.78f, cy + s * 0.46f)
        quadraticTo(cx - s * 0.44f, cy + s * 0.32f, cx, cy + s * 0.46f)
        close()
    }
    val rightPage = Path().apply {
        moveTo(cx, cy - s * 0.44f)
        quadraticTo(cx + s * 0.44f, cy - s * 0.60f, cx + s * 0.78f, cy - s * 0.44f)
        lineTo(cx + s * 0.78f, cy + s * 0.46f)
        quadraticTo(cx + s * 0.44f, cy + s * 0.32f, cx, cy + s * 0.46f)
        close()
    }
    drawPath(leftPage, color = Color.White.copy(alpha = 0.78f))
    drawPath(rightPage, color = Color.White.copy(alpha = 0.78f))
    drawPath(leftPage, color = outline, style = stroke)
    drawPath(rightPage, color = outline, style = stroke)
    // Bookmark ribbon + tiny text lines
    drawLine(ribbonColor, Offset(cx + s * 0.24f, cy + s * 0.40f), Offset(cx + s * 0.24f, cy + s * 0.78f), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
    drawLine(outline, Offset(cx - s * 0.60f, cy - s * 0.14f), Offset(cx - s * 0.18f, cy - s * 0.14f), strokeWidth = 1.dp.toPx())
    drawLine(outline, Offset(cx - s * 0.60f, cy + s * 0.08f), Offset(cx - s * 0.20f, cy + s * 0.08f), strokeWidth = 1.dp.toPx())
    drawLine(outline, Offset(cx + s * 0.18f, cy - s * 0.14f), Offset(cx + s * 0.60f, cy - s * 0.14f), strokeWidth = 1.dp.toPx())
    drawLine(outline, Offset(cx + s * 0.18f, cy + s * 0.08f), Offset(cx + s * 0.56f, cy + s * 0.08f), strokeWidth = 1.dp.toPx())
}

private fun DrawScope.drawMiniRocket(
    cx: Float,
    cy: Float,
    s: Float,
    bodyColor: Color,
    finColor: Color,
    outline: Color
) {
    val stroke = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    // Side fins
    val leftFin = Path().apply {
        moveTo(cx - s * 0.28f, cy + s * 0.15f)
        lineTo(cx - s * 0.62f, cy + s * 0.66f)
        lineTo(cx - s * 0.22f, cy + s * 0.52f)
        close()
    }
    val rightFin = Path().apply {
        moveTo(cx + s * 0.28f, cy + s * 0.15f)
        lineTo(cx + s * 0.62f, cy + s * 0.66f)
        lineTo(cx + s * 0.22f, cy + s * 0.52f)
        close()
    }
    drawPath(leftFin, color = finColor)
    drawPath(rightFin, color = finColor)

    // Rocket capsule
    val body = Path().apply {
        moveTo(cx, cy - s * 0.96f)
        quadraticTo(cx + s * 0.42f, cy - s * 0.30f, cx + s * 0.28f, cy + s * 0.56f)
        lineTo(cx - s * 0.28f, cy + s * 0.56f)
        quadraticTo(cx - s * 0.42f, cy - s * 0.30f, cx, cy - s * 0.96f)
        close()
    }
    drawPath(body, color = bodyColor)
    drawPath(body, color = outline, style = stroke)
    // Porthole window & flame
    drawCircle(color = Color.White.copy(alpha = 0.80f), radius = s * 0.16f, center = Offset(cx, cy - s * 0.16f))
    drawCircle(color = outline, radius = s * 0.16f, center = Offset(cx, cy - s * 0.16f), style = stroke)
    val flame = Path().apply {
        moveTo(cx - s * 0.14f, cy + s * 0.58f)
        lineTo(cx, cy + s * 0.96f)
        lineTo(cx + s * 0.14f, cy + s * 0.58f)
        close()
    }
    drawPath(flame, color = finColor)
}
