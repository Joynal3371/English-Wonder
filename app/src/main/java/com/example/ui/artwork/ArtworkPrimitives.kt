package com.example.ui.artwork

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

enum class BackdropType {
    SAVANNA,
    FARM,
    OCEAN,
    SKY_MEADOW,
    TABLETOP,
    STUDIO_WARM,
    SPACE,
    SNOW,
    TOWN
}

fun DrawScope.drawBackdrop(type: BackdropType) {
    val w = size.width
    val h = size.height

    when (type) {
        BackdropType.SAVANNA -> {
            drawRect(
                Brush.verticalGradient(
                    listOf(Color(0xFFBAE6FD), Color(0xFFFEF3C7), Color(0xFFFDE68A))
                )
            )
            // Warm sun
            drawCircle(
                Brush.radialGradient(
                    listOf(Color(0xFFFFFBEB), Color(0xFFFCD34D).copy(alpha = 0.5f), Color.Transparent),
                    center = Offset(w * 0.82f, h * 0.2f),
                    radius = w * 0.28f
                ),
                center = Offset(w * 0.82f, h * 0.2f),
                radius = w * 0.28f
            )
            // Savanna hill
            val hill = Path().apply {
                moveTo(0f, h * 0.72f)
                cubicTo(w * 0.3f, h * 0.64f, w * 0.7f, h * 0.76f, w, h * 0.68f)
                lineTo(w, h); lineTo(0f, h); close()
            }
            drawPath(hill, Brush.verticalGradient(listOf(Color(0xFFD97706).copy(alpha = 0.25f), Color(0xFF84CC16).copy(alpha = 0.35f)), h * 0.64f, h))
        }

        BackdropType.FARM -> {
            drawRect(
                Brush.verticalGradient(
                    listOf(Color(0xFF7DD3FC), Color(0xFFE0F2FE), Color(0xFFDCFCE7))
                )
            )
            // Soft clouds
            drawCloudShape(w * 0.22f, h * 0.18f, w * 0.12f, Color.White.copy(alpha = 0.85f))
            drawCloudShape(w * 0.78f, h * 0.15f, w * 0.10f, Color.White.copy(alpha = 0.8f))
            val hill = Path().apply {
                moveTo(0f, h * 0.70f)
                cubicTo(w * 0.35f, h * 0.62f, w * 0.65f, h * 0.74f, w, h * 0.66f)
                lineTo(w, h); lineTo(0f, h); close()
            }
            drawPath(hill, Brush.verticalGradient(listOf(Color(0xFF86EFAC), Color(0xFF22C55E).copy(alpha = 0.6f)), h * 0.62f, h))
        }

        BackdropType.OCEAN -> {
            drawRect(
                Brush.verticalGradient(
                    listOf(Color(0xFF38BDF8), Color(0xFF0284C7), Color(0xFF075985))
                )
            )
            // Underwater sun rays
            val ray1 = Path().apply {
                moveTo(w * 0.25f, 0f); lineTo(w * 0.45f, 0f)
                lineTo(w * 0.60f, h * 0.85f); lineTo(w * 0.15f, h * 0.85f); close()
            }
            drawPath(ray1, Color.White.copy(alpha = 0.08f))
            // Sandy seafloor
            val floor = Path().apply {
                moveTo(0f, h * 0.82f)
                cubicTo(w * 0.3f, h * 0.76f, w * 0.7f, h * 0.86f, w, h * 0.80f)
                lineTo(w, h); lineTo(0f, h); close()
            }
            drawPath(floor, Color(0xFFFDE68A).copy(alpha = 0.55f))
            // Bubbles
            drawCircle(Color.White.copy(alpha = 0.35f), w * 0.025f, Offset(w * 0.15f, h * 0.25f))
            drawCircle(Color.White.copy(alpha = 0.28f), w * 0.016f, Offset(w * 0.19f, h * 0.18f))
            drawCircle(Color.White.copy(alpha = 0.32f), w * 0.022f, Offset(w * 0.84f, h * 0.30f))
        }

        BackdropType.SKY_MEADOW -> {
            drawRect(
                Brush.verticalGradient(
                    listOf(Color(0xFF60A5FA), Color(0xFFBAE6FD), Color(0xFFECFDF5))
                )
            )
            drawCloudShape(w * 0.2f, h * 0.16f, w * 0.11f, Color.White.copy(alpha = 0.88f))
            drawCloudShape(w * 0.76f, h * 0.20f, w * 0.12f, Color.White.copy(alpha = 0.82f))
            val meadow = Path().apply {
                moveTo(0f, h * 0.74f)
                cubicTo(w * 0.35f, h * 0.67f, w * 0.7f, h * 0.77f, w, h * 0.70f)
                lineTo(w, h); lineTo(0f, h); close()
            }
            drawPath(meadow, Brush.verticalGradient(listOf(Color(0xFF4ADE80), Color(0xFF16A34A)), h * 0.67f, h))
        }

        BackdropType.TABLETOP -> {
            drawRect(
                Brush.verticalGradient(
                    listOf(Color(0xFFFFFBEB), Color(0xFFFEF3C7).copy(alpha = 0.65f))
                )
            )
            // Soft warm wooden tabletop
            drawRect(
                Brush.verticalGradient(
                    listOf(Color(0xFFFDE68A), Color(0xFFF59E0B).copy(alpha = 0.45f)),
                    startY = h * 0.68f,
                    endY = h
                ),
                topLeft = Offset(0f, h * 0.68f),
                size = Size(w, h * 0.32f)
            )
            drawLine(
                color = Color(0xFFD97706).copy(alpha = 0.25f),
                start = Offset(0f, h * 0.68f),
                end = Offset(w, h * 0.68f),
                strokeWidth = 3f
            )
        }

        BackdropType.STUDIO_WARM -> {
            drawRect(
                Brush.radialGradient(
                    colors = listOf(Color(0xFFFFFFFF), Color(0xFFEFF6FF), Color(0xFFDBEAFE)),
                    center = Offset(w * 0.5f, h * 0.44f),
                    radius = w * 0.75f
                )
            )
        }

        BackdropType.SPACE -> {
            drawRect(
                Brush.verticalGradient(
                    listOf(Color(0xFF0F172A), Color(0xFF1E1B4B), Color(0xFF312E81))
                )
            )
            // Distant stars
            val starOffsets = listOf(
                0.12f to 0.14f, 0.28f to 0.09f, 0.48f to 0.16f, 0.72f to 0.11f,
                0.88f to 0.22f, 0.18f to 0.38f, 0.82f to 0.44f, 0.14f to 0.76f,
                0.76f to 0.82f, 0.35f to 0.86f, 0.90f to 0.70f
            )
            starOffsets.forEachIndexed { idx, (sx, sy) ->
                val r = if (idx % 3 == 0) 4.5f else 2.6f
                drawCircle(Color.White.copy(alpha = 0.85f), r, Offset(w * sx, h * sy))
            }
        }

        BackdropType.SNOW -> {
            drawRect(
                Brush.verticalGradient(
                    listOf(Color(0xFF93C5FD), Color(0xFFE0F2FE), Color(0xFFF8FAFC))
                )
            )
            val hill = Path().apply {
                moveTo(0f, h * 0.72f)
                cubicTo(w * 0.35f, h * 0.64f, w * 0.7f, h * 0.76f, w, h * 0.68f)
                lineTo(w, h); lineTo(0f, h); close()
            }
            drawPath(hill, Color.White)
        }

        BackdropType.TOWN -> {
            drawRect(
                Brush.verticalGradient(
                    listOf(Color(0xFFBAE6FD), Color(0xFFE0F2FE), Color(0xFFF1F5F9))
                )
            )
            drawCloudShape(w * 0.24f, h * 0.16f, w * 0.11f, Color.White.copy(alpha = 0.9f))
            drawCloudShape(w * 0.78f, h * 0.14f, w * 0.10f, Color.White.copy(alpha = 0.85f))
            drawRect(
                color = Color(0xFFCBD5E1),
                topLeft = Offset(0f, h * 0.76f),
                size = Size(w, h * 0.24f)
            )
            drawRect(
                color = Color(0xFF64748B),
                topLeft = Offset(0f, h * 0.82f),
                size = Size(w, h * 0.18f)
            )
        }
    }
}

fun DrawScope.drawGroundShadow(cx: Float, cy: Float, rx: Float, ry: Float) {
    drawOval(
        color = Color.Black.copy(alpha = 0.15f),
        topLeft = Offset(cx - rx, cy - ry),
        size = Size(rx * 2f, ry * 2f)
    )
}

fun DrawScope.drawShadedCircle(
    center: Offset,
    radius: Float,
    highlight: Color,
    base: Color,
    shadow: Color
) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(highlight, base, shadow),
            center = Offset(center.x - radius * 0.28f, center.y - radius * 0.28f),
            radius = radius * 1.35f
        ),
        radius = radius,
        center = center
    )
    // Specular shine
    drawCircle(
        color = Color.White.copy(alpha = 0.28f),
        radius = radius * 0.22f,
        center = Offset(center.x - radius * 0.34f, center.y - radius * 0.34f)
    )
}

fun DrawScope.drawCuteEye(x: Float, y: Float, radius: Float, irisColor: Color = Color(0xFF1E293B)) {
    drawCircle(Color.White, radius * 1.2f, Offset(x, y))
    drawCircle(irisColor, radius * 0.82f, Offset(x, y))
    drawCircle(Color.White, radius * 0.30f, Offset(x - radius * 0.24f, y - radius * 0.24f))
}

fun DrawScope.drawCloudShape(cx: Float, cy: Float, r: Float, color: Color) {
    drawCircle(color, r * 0.75f, Offset(cx - r * 0.65f, cy + r * 0.1f))
    drawCircle(color, r, Offset(cx, cy - r * 0.15f))
    drawCircle(color, r * 0.78f, Offset(cx + r * 0.7f, cy + r * 0.1f))
    drawRoundRect(
        color = color,
        topLeft = Offset(cx - r * 1.0f, cy - r * 0.1f),
        size = Size(r * 2.0f, r * 0.85f),
        cornerRadius = CornerRadius(r * 0.4f, r * 0.4f)
    )
}

fun DrawScope.drawLeaf(cx: Float, cy: Float, length: Float, angleDeg: Float, color: Color = Color(0xFF22C55E)) {
    rotate(angleDeg, Offset(cx, cy)) {
        val path = Path().apply {
            moveTo(cx, cy)
            quadraticTo(cx + length * 0.5f, cy - length * 0.42f, cx + length, cy)
            quadraticTo(cx + length * 0.5f, cy + length * 0.42f, cx, cy)
            close()
        }
        drawPath(
            path,
            Brush.linearGradient(
                listOf(color, color.copy(alpha = 0.75f)),
                Offset(cx, cy - length * 0.3f),
                Offset(cx + length, cy + length * 0.3f)
            )
        )
        drawLine(
            color = Color(0xFF14532D).copy(alpha = 0.35f),
            start = Offset(cx + length * 0.08f, cy),
            end = Offset(cx + length * 0.85f, cy),
            strokeWidth = 2.5f,
            cap = StrokeCap.Round
        )
    }
}

fun DrawScope.drawFivePointStar(cx: Float, cy: Float, outerR: Float, innerR: Float, color: Color) {
    val path = Path()
    for (i in 0 until 10) {
        val r = if (i % 2 == 0) outerR else innerR
        val angle = (-90.0 + i * 36.0) * PI / 180.0
        val px = cx + (r * cos(angle)).toFloat()
        val py = cy + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
    }
    path.close()
    drawPath(path, color)
}

fun DrawScope.drawWheel(cx: Float, cy: Float, r: Float) {
    drawCircle(Color(0xFF1E293B), r, Offset(cx, cy))
    drawCircle(Color(0xFFE2E8F0), r * 0.55f, Offset(cx, cy))
    drawCircle(Color(0xFF94A3B8), r * 0.22f, Offset(cx, cy))
}

fun DrawScope.drawHeartPath(cx: Float, cy: Float, sizePx: Float, color: Color) {
    val path = Path().apply {
        moveTo(cx, cy + sizePx * 0.42f)
        cubicTo(
            cx - sizePx * 0.65f, cy + sizePx * 0.02f,
            cx - sizePx * 0.55f, cy - sizePx * 0.55f,
            cx, cy - sizePx * 0.16f
        )
        cubicTo(
            cx + sizePx * 0.55f, cy - sizePx * 0.55f,
            cx + sizePx * 0.65f, cy + sizePx * 0.02f,
            cx, cy + sizePx * 0.42f
        )
        close()
    }
    drawPath(path, color)
}

fun DrawScope.drawSoftOutlineCircle(center: Offset, radius: Float, strokeColor: Color, width: Float = 3f) {
    drawCircle(strokeColor, radius, center, style = Stroke(width = width))
}
