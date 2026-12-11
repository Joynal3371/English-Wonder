package com.example.ui.artwork

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.model.WordItem
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawRoadSignsArtwork(word: WordItem) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.46f
    val u = minOf(w, h) * 0.36f

    drawBackdrop(BackdropType.TOWN)
    // Sign post pole
    drawRoundRect(
        color = Color(0xFF64748B),
        topLeft = Offset(cx - u * 0.08f, cy + u * 0.40f),
        size = Size(u * 0.16f, u * 0.88f),
        cornerRadius = CornerRadius(6f)
    )
    drawGroundShadow(cx, cy + u * 1.24f, u * 0.46f, u * 0.09f)

    when (word.id) {
        // 521: Stop Sign (Red Octagon)
        521 -> {
            drawOctagonSign(cx, cy, u * 0.86f, Color(0xFFDC2626), Color.White)
            // Bold white octagon inner band / hand halt icon
            drawRoundRect(Color.White, Offset(cx - u * 0.40f, cy - u * 0.10f), Size(u * 0.80f, u * 0.20f), CornerRadius(8f))
        }

        // 522: Yield Sign (Inverted Red & White Triangle)
        522 -> {
            val outer = trianglePath(cx, cy, u * 0.90f, inverted = true)
            val inner = trianglePath(cx, cy - u * 0.03f, u * 0.62f, inverted = true)
            drawPath(outer, Color(0xFFDC2626))
            drawPath(outer, Color.White, style = Stroke(8f, join = StrokeJoin.Round))
            drawPath(inner, Color.White)
        }

        // 523: Traffic Light
        523 -> {
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.34f, cy - u * 0.82f), Size(u * 0.68f, u * 1.46f), CornerRadius(u * 0.18f))
            drawRoundRect(Color(0xFF475569), Offset(cx - u * 0.34f, cy - u * 0.82f), Size(u * 0.68f, u * 1.46f), CornerRadius(u * 0.18f), style = Stroke(6f))
            drawCircle(Color(0xFFEF4444), u * 0.17f, Offset(cx, cy - u * 0.48f))
            drawCircle(Color(0xFFFACC15), u * 0.17f, Offset(cx, cy - u * 0.08f))
            drawCircle(Color(0xFF22C55E), u * 0.17f, Offset(cx, cy + u * 0.32f))
        }

        // 524: Crosswalk
        524 -> {
            drawDiamondSign(cx, cy, u * 0.86f, Color(0xFFFACC15), Color(0xFF1E293B))
            // Zebra stripes
            for (i in -2..2) {
                drawRoundRect(Color(0xFF1E293B), Offset(cx + i * u * 0.19f - u * 0.05f, cy + u * 0.24f), Size(u * 0.10f, u * 0.18f), CornerRadius(3f))
            }
            // Walking person silhouette
            drawCircle(Color(0xFF1E293B), u * 0.10f, Offset(cx, cy - u * 0.34f))
            drawLine(Color(0xFF1E293B), Offset(cx, cy - u * 0.22f), Offset(cx - u * 0.04f, cy + u * 0.04f), u * 0.09f, StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.04f, cy + u * 0.02f), Offset(cx - u * 0.18f, cy + u * 0.22f), u * 0.08f, StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.02f, cy + u * 0.02f), Offset(cx + u * 0.16f, cy + u * 0.22f), u * 0.08f, StrokeCap.Round)
        }

        // 525: School Zone
        525 -> {
            val pentagon = Path().apply {
                moveTo(cx, cy - u * 0.86f)
                lineTo(cx + u * 0.78f, cy - u * 0.26f)
                lineTo(cx + u * 0.56f, cy + u * 0.66f)
                lineTo(cx - u * 0.56f, cy + u * 0.66f)
                lineTo(cx - u * 0.78f, cy - u * 0.26f)
                close()
            }
            drawPath(pentagon, Color(0xFFA3E635))
            drawPath(pentagon, Color(0xFF1E293B), style = Stroke(8f, join = StrokeJoin.Round))
            // Two kids walking silhouettes
            drawCircle(Color(0xFF1E293B), u * 0.10f, Offset(cx - u * 0.18f, cy - u * 0.30f))
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.18f, cy - u * 0.18f), Offset(cx - u * 0.18f, cy + u * 0.18f), u * 0.10f, StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.18f, cy + u * 0.16f), Offset(cx - u * 0.30f, cy + u * 0.42f), u * 0.08f, StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.18f, cy + u * 0.16f), Offset(cx - u * 0.06f, cy + u * 0.42f), u * 0.08f, StrokeCap.Round)

            drawCircle(Color(0xFF1E293B), u * 0.09f, Offset(cx + u * 0.18f, cy - u * 0.22f))
            drawLine(Color(0xFF1E293B), Offset(cx + u * 0.18f, cy - u * 0.11f), Offset(cx + u * 0.18f, cy + u * 0.20f), u * 0.09f, StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx + u * 0.18f, cy + u * 0.18f), Offset(cx + u * 0.08f, cy + u * 0.42f), u * 0.07f, StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx + u * 0.18f, cy + u * 0.18f), Offset(cx + u * 0.28f, cy + u * 0.42f), u * 0.07f, StrokeCap.Round)
        }

        // 526: One Way
        526 -> {
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.92f, cy - u * 0.42f), Size(u * 1.84f, u * 0.84f), CornerRadius(18f))
            drawRoundRect(Color.White, Offset(cx - u * 0.84f, cy - u * 0.34f), Size(u * 1.68f, u * 0.68f), CornerRadius(14f), style = Stroke(5f))
            drawBoldArrow(cx - u * 0.56f, cy, cx + u * 0.56f, cy, Color.White, u * 0.18f, u * 0.34f)
        }

        // 527: No Entry (Do Not Enter)
        527 -> {
            drawCircle(Color(0xFFDC2626), u * 0.84f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.84f, Offset(cx, cy), style = Stroke(8f))
            drawRoundRect(Color.White, Offset(cx - u * 0.54f, cy - u * 0.14f), Size(u * 1.08f, u * 0.28f), CornerRadius(8f))
        }

        // 528: Speed Limit (White square / Red speed circle)
        528 -> {
            drawCircle(Color.White, u * 0.84f, Offset(cx, cy))
            drawCircle(Color(0xFFDC2626), u * 0.78f, Offset(cx, cy), style = Stroke(u * 0.16f))
            // Clean "25" glyph
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.34f, cy - u * 0.24f), Size(u * 0.26f, u * 0.09f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.34f, cy - u * 0.04f), Size(u * 0.26f, u * 0.09f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.34f, cy + u * 0.16f), Size(u * 0.26f, u * 0.09f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.16f, cy - u * 0.24f), Size(u * 0.09f, u * 0.28f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.34f, cy - u * 0.04f), Size(u * 0.09f, u * 0.29f), CornerRadius(4f))

            drawRoundRect(Color(0xFF0F172A), Offset(cx + u * 0.08f, cy - u * 0.24f), Size(u * 0.26f, u * 0.09f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx + u * 0.08f, cy - u * 0.04f), Size(u * 0.26f, u * 0.09f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx + u * 0.08f, cy + u * 0.16f), Size(u * 0.26f, u * 0.09f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx + u * 0.08f, cy - u * 0.24f), Size(u * 0.09f, u * 0.28f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx + u * 0.25f, cy - u * 0.04f), Size(u * 0.09f, u * 0.29f), CornerRadius(4f))
        }

        // 529: Turn Left
        529 -> {
            drawCircle(Color(0xFF2563EB), u * 0.84f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.84f, Offset(cx, cy), style = Stroke(8f))
            drawLine(Color.White, Offset(cx + u * 0.16f, cy + u * 0.42f), Offset(cx + u * 0.16f, cy - u * 0.06f), u * 0.15f, StrokeCap.Round)
            drawBoldArrow(cx + u * 0.16f, cy - u * 0.06f, cx - u * 0.44f, cy - u * 0.06f, Color.White, u * 0.15f, u * 0.28f)
        }

        // 530: Turn Right
        530 -> {
            drawCircle(Color(0xFF2563EB), u * 0.84f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.84f, Offset(cx, cy), style = Stroke(8f))
            drawLine(Color.White, Offset(cx - u * 0.16f, cy + u * 0.42f), Offset(cx - u * 0.16f, cy - u * 0.06f), u * 0.15f, StrokeCap.Round)
            drawBoldArrow(cx - u * 0.16f, cy - u * 0.06f, cx + u * 0.44f, cy - u * 0.06f, Color.White, u * 0.15f, u * 0.28f)
        }

        // 531: Roundabout
        531 -> {
            drawCircle(Color(0xFF2563EB), u * 0.84f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.84f, Offset(cx, cy), style = Stroke(8f))
            for (angle in listOf(0f, 120f, 240f)) {
                rotate(angle, Offset(cx, cy)) {
                    drawArc(Color.White, -70f, 80f, false, Offset(cx - u * 0.42f, cy - u * 0.42f), Size(u * 0.84f, u * 0.84f), style = Stroke(u * 0.13f, cap = StrokeCap.Round))
                    drawTriangleHead(cx + u * 0.40f, cy + u * 0.08f, u * 0.18f, 95f, Color.White)
                }
            }
        }

        // 532: Bike Lane
        532 -> {
            drawCircle(Color(0xFF2563EB), u * 0.84f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.84f, Offset(cx, cy), style = Stroke(8f))
            // Bicycle silhouette
            drawCircle(Color.White, u * 0.22f, Offset(cx - u * 0.30f, cy + u * 0.16f), style = Stroke(8f))
            drawCircle(Color.White, u * 0.22f, Offset(cx + u * 0.30f, cy + u * 0.16f), style = Stroke(8f))
            drawLine(Color.White, Offset(cx - u * 0.30f, cy + u * 0.16f), Offset(cx - u * 0.04f, cy - u * 0.14f), 8f, StrokeCap.Round)
            drawLine(Color.White, Offset(cx - u * 0.04f, cy - u * 0.14f), Offset(cx + u * 0.22f, cy - u * 0.14f), 8f, StrokeCap.Round)
            drawLine(Color.White, Offset(cx + u * 0.22f, cy - u * 0.14f), Offset(cx + u * 0.30f, cy + u * 0.16f), 8f, StrokeCap.Round)
            drawLine(Color.White, Offset(cx - u * 0.30f, cy + u * 0.16f), Offset(cx + u * 0.02f, cy + u * 0.16f), 8f, StrokeCap.Round)
        }

        // 533: Parking Sign (Blue Square with bold white P)
        533 -> {
            drawSquareSign(cx, cy, u * 0.78f, Color(0xFF2563EB), Color.White)
            drawLetterP(cx, cy, u * 0.48f, Color.White)
        }

        // 534: Railroad Crossing (Yellow Circle with bold X)
        534 -> {
            drawCircle(Color(0xFFFACC15), u * 0.84f, Offset(cx, cy))
            drawCircle(Color(0xFF1E293B), u * 0.78f, Offset(cx, cy), style = Stroke(8f))
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.44f, cy - u * 0.44f), Offset(cx + u * 0.44f, cy + u * 0.44f), u * 0.15f, StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx + u * 0.44f, cy - u * 0.44f), Offset(cx - u * 0.44f, cy + u * 0.44f), u * 0.15f, StrokeCap.Round)
        }

        // 535: Hospital Sign (Blue Square with bold white H)
        535 -> {
            drawSquareSign(cx, cy, u * 0.78f, Color(0xFF0284C7), Color.White)
            drawRoundRect(Color.White, Offset(cx - u * 0.34f, cy - u * 0.44f), Size(u * 0.16f, u * 0.88f), CornerRadius(4f))
            drawRoundRect(Color.White, Offset(cx + u * 0.18f, cy - u * 0.44f), Size(u * 0.16f, u * 0.88f), CornerRadius(4f))
            drawRoundRect(Color.White, Offset(cx - u * 0.34f, cy - u * 0.08f), Size(u * 0.68f, u * 0.16f), CornerRadius(4f))
        }

        // 536: No U-Turn
        536 -> {
            drawCircle(Color.White, u * 0.84f, Offset(cx, cy))
            drawArc(Color(0xFF1E293B), 180f, 180f, false, Offset(cx - u * 0.28f, cy - u * 0.38f), Size(u * 0.56f, u * 0.56f), style = Stroke(u * 0.12f, cap = StrokeCap.Round))
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.28f, cy - u * 0.10f), Offset(cx - u * 0.28f, cy + u * 0.36f), u * 0.12f, StrokeCap.Round)
            drawBoldArrow(cx + u * 0.28f, cy - u * 0.10f, cx + u * 0.28f, cy + u * 0.36f, Color(0xFF1E293B), u * 0.12f, u * 0.22f)
            drawCircle(Color(0xFFDC2626), u * 0.78f, Offset(cx, cy), style = Stroke(u * 0.14f))
            drawLine(Color(0xFFDC2626), Offset(cx - u * 0.52f, cy - u * 0.52f), Offset(cx + u * 0.52f, cy + u * 0.52f), u * 0.14f, StrokeCap.Round)
        }

        // 537: No Parking
        537 -> {
            drawCircle(Color.White, u * 0.84f, Offset(cx, cy))
            drawLetterP(cx, cy, u * 0.42f, Color(0xFF1E293B))
            drawCircle(Color(0xFFDC2626), u * 0.78f, Offset(cx, cy), style = Stroke(u * 0.14f))
            drawLine(Color(0xFFDC2626), Offset(cx - u * 0.52f, cy - u * 0.52f), Offset(cx + u * 0.52f, cy + u * 0.52f), u * 0.14f, StrokeCap.Round)
        }

        // 538: Speed Bump
        538 -> {
            drawDiamondSign(cx, cy, u * 0.86f, Color(0xFFFACC15), Color(0xFF1E293B))
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.48f, cy + u * 0.18f), Offset(cx + u * 0.48f, cy + u * 0.18f), 8f, StrokeCap.Round)
            drawArc(Color(0xFF1E293B), 180f, 180f, true, Offset(cx - u * 0.28f, cy - u * 0.04f), Size(u * 0.56f, u * 0.44f))
        }

        // 539: Road Work (Orange diamond with cone/worker)
        539 -> {
            drawDiamondSign(cx, cy, u * 0.86f, Color(0xFFF97316), Color(0xFF1E293B))
            // Safety cone inside diamond
            val cone = Path().apply {
                moveTo(cx - u * 0.08f, cy - u * 0.40f)
                lineTo(cx + u * 0.08f, cy - u * 0.40f)
                lineTo(cx + u * 0.28f, cy + u * 0.34f)
                lineTo(cx - u * 0.28f, cy + u * 0.34f)
                close()
            }
            drawPath(cone, Color(0xFF1E293B))
            drawRoundRect(Color.White, Offset(cx - u * 0.15f, cy - u * 0.12f), Size(u * 0.30f, u * 0.11f), CornerRadius(3f))
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.36f, cy + u * 0.30f), Size(u * 0.72f, u * 0.10f), CornerRadius(4f))
        }

        // 540: Slippery Road
        540 -> {
            drawDiamondSign(cx, cy, u * 0.86f, Color(0xFFFACC15), Color(0xFF1E293B))
            // Car body
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.26f, cy - u * 0.32f), Size(u * 0.52f, u * 0.26f), CornerRadius(8f))
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.16f, cy - u * 0.46f), Size(u * 0.32f, u * 0.20f), CornerRadius(6f))
            // Wavy skid lines
            val skidL = Path().apply {
                moveTo(cx - u * 0.16f, cy)
                cubicTo(cx - u * 0.34f, cy + u * 0.14f, cx + u * 0.04f, cy + u * 0.24f, cx - u * 0.20f, cy + u * 0.42f)
            }
            val skidR = Path().apply {
                moveTo(cx + u * 0.16f, cy)
                cubicTo(cx - u * 0.02f, cy + u * 0.14f, cx + u * 0.34f, cy + u * 0.24f, cx + u * 0.12f, cy + u * 0.42f)
            }
            drawPath(skidL, Color(0xFF1E293B), style = Stroke(8f, cap = StrokeCap.Round))
            drawPath(skidR, Color(0xFF1E293B), style = Stroke(8f, cap = StrokeCap.Round))
        }
    }
}

private fun DrawScope.drawOctagonSign(cx: Float, cy: Float, r: Float, fill: Color, border: Color) {
    val path = Path().apply {
        for (i in 0 until 8) {
            val angle = ((22.5 + i * 45.0) * PI / 180.0).toFloat()
            val px = cx + r * cos(angle)
            val py = cy + r * sin(angle)
            if (i == 0) moveTo(px, py) else lineTo(px, py)
        }
        close()
    }
    drawPath(path, fill)
    drawPath(path, border, style = Stroke(8f, join = StrokeJoin.Round))
}

private fun trianglePath(cx: Float, cy: Float, r: Float, inverted: Boolean): Path {
    return Path().apply {
        val sign = if (inverted) -1f else 1f
        moveTo(cx, cy - r * sign)
        lineTo(cx + r * 0.92f, cy + r * 0.72f * sign)
        lineTo(cx - r * 0.92f, cy + r * 0.72f * sign)
        close()
    }
}

private fun DrawScope.drawDiamondSign(cx: Float, cy: Float, r: Float, fill: Color, border: Color) {
    val path = Path().apply {
        moveTo(cx, cy - r)
        lineTo(cx + r, cy)
        lineTo(cx, cy + r)
        lineTo(cx - r, cy)
        close()
    }
    drawPath(path, fill)
    drawPath(path, border, style = Stroke(8f, join = StrokeJoin.Round))
}

private fun DrawScope.drawSquareSign(cx: Float, cy: Float, r: Float, fill: Color, border: Color) {
    drawRoundRect(fill, Offset(cx - r, cy - r), Size(r * 2f, r * 2f), CornerRadius(r * 0.22f))
    drawRoundRect(border, Offset(cx - r * 0.92f, cy - r * 0.92f), Size(r * 1.84f, r * 1.84f), CornerRadius(r * 0.18f), style = Stroke(6f))
}

private fun DrawScope.drawBoldArrow(
    sx: Float,
    sy: Float,
    ex: Float,
    ey: Float,
    color: Color,
    strokeW: Float,
    headR: Float
) {
    drawLine(color, Offset(sx, sy), Offset(ex, ey), strokeW, StrokeCap.Round)
    val angle = kotlin.math.atan2((ey - sy).toDouble(), (ex - sx).toDouble()).toFloat() * 180f / PI.toFloat()
    drawTriangleHead(ex, ey, headR, angle, color)
}

private fun DrawScope.drawTriangleHead(cx: Float, cy: Float, r: Float, angleDeg: Float, color: Color) {
    rotate(angleDeg, Offset(cx, cy)) {
        val head = Path().apply {
            moveTo(cx + r * 0.6f, cy)
            lineTo(cx - r * 0.55f, cy - r * 0.62f)
            lineTo(cx - r * 0.55f, cy + r * 0.62f)
            close()
        }
        drawPath(head, color)
    }
}

private fun DrawScope.drawLetterP(cx: Float, cy: Float, r: Float, color: Color) {
    drawRoundRect(color, Offset(cx - r * 0.56f, cy - r * 0.88f), Size(r * 0.28f, r * 1.76f), CornerRadius(4f))
    drawArc(color, -90f, 180f, false, Offset(cx - r * 0.52f, cy - r * 0.78f), Size(r * 1.04f, r * 0.92f), style = Stroke(r * 0.28f, cap = StrokeCap.Round))
}
