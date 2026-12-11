package com.example.ui.artwork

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
import com.example.model.WordItem
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawHazardSignsArtwork(word: WordItem) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.50f
    val u = minOf(w, h) * 0.38f

    drawBackdrop(BackdropType.STUDIO_WARM)
    drawGroundShadow(cx, cy + u * 1.02f, u * 0.76f, u * 0.12f)

    when (word.id) {
        // 541: Danger (Yellow & black warning triangle with bold exclamation mark)
        541 -> {
            drawWarningTriangle(cx, cy, u * 0.94f)
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.08f, cy - u * 0.26f), Size(u * 0.16f, u * 0.54f), CornerRadius(8f))
            drawCircle(Color(0xFF0F172A), u * 0.095f, Offset(cx, cy + u * 0.44f))
        }

        // 542: Toxic (Skull and crossbones on hazard badge)
        542 -> {
            drawHazardDiamond(cx, cy, u * 0.90f, Color(0xFFFFFFFF), Color(0xFFDC2626))
            // Crossbones
            drawLine(Color(0xFF0F172A), Offset(cx - u * 0.36f, cy + u * 0.04f), Offset(cx + u * 0.36f, cy + u * 0.42f), u * 0.10f, StrokeCap.Round)
            drawLine(Color(0xFF0F172A), Offset(cx + u * 0.36f, cy + u * 0.04f), Offset(cx - u * 0.36f, cy + u * 0.42f), u * 0.10f, StrokeCap.Round)
            // Skull
            drawCircle(Color(0xFF0F172A), u * 0.24f, Offset(cx, cy - u * 0.14f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.14f, cy - u * 0.02f), Size(u * 0.28f, u * 0.18f), CornerRadius(6f))
            drawCircle(Color.White, u * 0.06f, Offset(cx - u * 0.09f, cy - u * 0.14f))
            drawCircle(Color.White, u * 0.06f, Offset(cx + u * 0.09f, cy - u * 0.14f))
        }

        // 543: Flammable (Red diamond / bright flame)
        543 -> {
            drawHazardDiamond(cx, cy, u * 0.90f, Color(0xFFEF4444), Color(0xFF991B1B))
            val outerFlame = Path().apply {
                moveTo(cx, cy - u * 0.46f)
                cubicTo(cx + u * 0.40f, cy - u * 0.14f, cx + u * 0.42f, cy + u * 0.38f, cx, cy + u * 0.42f)
                cubicTo(cx - u * 0.42f, cy + u * 0.38f, cx - u * 0.40f, cy - u * 0.14f, cx, cy - u * 0.46f)
                close()
            }
            val innerFlame = Path().apply {
                moveTo(cx, cy - u * 0.14f)
                cubicTo(cx + u * 0.20f, cy + u * 0.04f, cx + u * 0.20f, cy + u * 0.34f, cx, cy + u * 0.38f)
                cubicTo(cx - u * 0.20f, cy + u * 0.34f, cx - u * 0.20f, cy + u * 0.04f, cx, cy - u * 0.14f)
                close()
            }
            drawPath(outerFlame, Color.White)
            drawPath(innerFlame, Color(0xFFFACC15))
        }

        // 544: High Voltage (Warning triangle with lightning bolt)
        544 -> {
            drawWarningTriangle(cx, cy, u * 0.94f)
            val bolt = Path().apply {
                moveTo(cx + u * 0.08f, cy - u * 0.28f)
                lineTo(cx - u * 0.20f, cy + u * 0.10f)
                lineTo(cx + u * 0.02f, cy + u * 0.10f)
                lineTo(cx - u * 0.10f, cy + u * 0.50f)
                lineTo(cx + u * 0.22f, cy + u * 0.02f)
                lineTo(cx - u * 0.01f, cy + u * 0.02f)
                close()
            }
            drawPath(bolt, Color(0xFF0F172A))
        }

        // 545: Biohazard (Yellow warning badge with 3 interlocking crescents)
        545 -> {
            drawCircle(Color(0xFFFACC15), u * 0.88f, Offset(cx, cy))
            drawCircle(Color(0xFF0F172A), u * 0.88f, Offset(cx, cy), style = Stroke(8f))
            for (angle in listOf(-90f, 30f, 150f)) {
                val rad = (angle * PI / 180.0).toFloat()
                val ringCenter = Offset(cx + cos(rad) * u * 0.26f, cy + sin(rad) * u * 0.26f)
                drawCircle(Color(0xFF0F172A), u * 0.28f, ringCenter, style = Stroke(u * 0.11f))
            }
            drawCircle(Color(0xFFFACC15), u * 0.15f, Offset(cx, cy))
            drawCircle(Color(0xFF0F172A), u * 0.15f, Offset(cx, cy), style = Stroke(6f))
        }

        // 546: Radiation (Yellow circle with 3 black trefoil blades)
        546 -> {
            drawCircle(Color(0xFFFACC15), u * 0.88f, Offset(cx, cy))
            drawCircle(Color(0xFF0F172A), u * 0.88f, Offset(cx, cy), style = Stroke(8f))
            for (startAngle in listOf(-120f, 0f, 120f)) {
                drawArc(Color(0xFF0F172A), startAngle, 60f, true, Offset(cx - u * 0.62f, cy - u * 0.62f), Size(u * 1.24f, u * 1.24f))
            }
            drawCircle(Color(0xFFFACC15), u * 0.22f, Offset(cx, cy))
            drawCircle(Color(0xFF0F172A), u * 0.14f, Offset(cx, cy))
        }

        // 547: Explosive (Orange diamond with bursting star)
        547 -> {
            drawHazardDiamond(cx, cy, u * 0.90f, Color(0xFFF97316), Color(0xFF7C2D12))
            drawCircle(Color(0xFF0F172A), u * 0.22f, Offset(cx, cy))
            for (i in 0 until 8) {
                val angle = (i * 45.0 * PI / 180.0).toFloat()
                drawLine(
                    Color.White,
                    Offset(cx + cos(angle) * u * 0.26f, cy + sin(angle) * u * 0.26f),
                    Offset(cx + cos(angle) * u * 0.50f, cy + sin(angle) * u * 0.50f),
                    8f,
                    StrokeCap.Round
                )
            }
        }

        // 548: Corrosive (Droplets falling onto surface & hand)
        548 -> {
            drawHazardDiamond(cx, cy, u * 0.90f, Color.White, Color(0xFF0F172A))
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.42f, cy + u * 0.26f), Size(u * 0.84f, u * 0.14f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.34f, cy - u * 0.36f), Size(u * 0.22f, u * 0.12f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0F172A), Offset(cx + u * 0.12f, cy - u * 0.36f), Size(u * 0.22f, u * 0.12f), CornerRadius(4f))
            drawCircle(Color(0xFFEF4444), u * 0.08f, Offset(cx - u * 0.16f, cy + u * 0.04f))
            drawCircle(Color(0xFFEF4444), u * 0.08f, Offset(cx + u * 0.16f, cy + u * 0.04f))
        }

        // 549: Hot Surface (Warning triangle with rising wavy heat lines)
        549 -> {
            drawWarningTriangle(cx, cy, u * 0.94f)
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.44f, cy + u * 0.36f), Size(u * 0.88f, u * 0.12f), CornerRadius(4f))
            for (dx in listOf(-0.22f, 0f, 0.22f)) {
                val wave = Path().apply {
                    moveTo(cx + dx * u, cy + u * 0.26f)
                    cubicTo(cx + (dx - 0.10f) * u, cy + u * 0.08f, cx + (dx + 0.10f) * u, cy - u * 0.06f, cx + dx * u, cy - u * 0.20f)
                }
                drawPath(wave, Color(0xFFDC2626), style = Stroke(8f, cap = StrokeCap.Round))
            }
        }

        // 550: Slippery Floor (Yellow triangle with slipping figure)
        550 -> {
            drawWarningTriangle(cx, cy, u * 0.94f)
            drawCircle(Color(0xFF0F172A), u * 0.10f, Offset(cx + u * 0.10f, cy - u * 0.16f))
            drawLine(Color(0xFF0F172A), Offset(cx + u * 0.06f, cy - u * 0.04f), Offset(cx - u * 0.08f, cy + u * 0.22f), u * 0.10f, StrokeCap.Round)
            drawLine(Color(0xFF0F172A), Offset(cx - u * 0.08f, cy + u * 0.22f), Offset(cx - u * 0.32f, cy + u * 0.44f), u * 0.09f, StrokeCap.Round)
            drawLine(Color(0xFF0F172A), Offset(cx - u * 0.06f, cy + u * 0.22f), Offset(cx + u * 0.24f, cy + u * 0.44f), u * 0.09f, StrokeCap.Round)
        }

        // 551: Poison (Red circle with green toxic bottle & skull droplet)
        551 -> {
            drawCircle(Color(0xFFFEF08A), u * 0.86f, Offset(cx, cy))
            drawCircle(Color(0xFFDC2626), u * 0.86f, Offset(cx, cy), style = Stroke(12f))
            drawRoundRect(Color(0xFF16A34A), Offset(cx - u * 0.28f, cy - u * 0.24f), Size(u * 0.56f, u * 0.72f), CornerRadius(14f))
            drawRoundRect(Color(0xFF15803D), Offset(cx - u * 0.12f, cy - u * 0.46f), Size(u * 0.24f, u * 0.24f), CornerRadius(6f))
            drawCircle(Color.White, u * 0.14f, Offset(cx, cy + u * 0.08f))
            drawLine(Color(0xFF0F172A), Offset(cx - u * 0.08f, cy + u * 0.06f), Offset(cx + u * 0.08f, cy + u * 0.20f), 5f, StrokeCap.Round)
            drawLine(Color(0xFF0F172A), Offset(cx + u * 0.08f, cy + u * 0.06f), Offset(cx - u * 0.08f, cy + u * 0.20f), 5f, StrokeCap.Round)
        }

        // 552: Do Not Touch (Red prohibition circle with hand)
        552 -> {
            drawCircle(Color.White, u * 0.86f, Offset(cx, cy))
            // Hand silhouette
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.22f, cy - u * 0.06f), Size(u * 0.44f, u * 0.42f), CornerRadius(12f))
            for (dx in listOf(-0.16f, -0.05f, 0.06f, 0.17f)) {
                drawRoundRect(Color(0xFF0F172A), Offset(cx + dx * u - u * 0.04f, cy - u * 0.40f), Size(u * 0.08f, u * 0.36f), CornerRadius(4f))
            }
            drawCircle(Color(0xFFDC2626), u * 0.82f, Offset(cx, cy), style = Stroke(u * 0.14f))
            drawLine(Color(0xFFDC2626), Offset(cx - u * 0.56f, cy - u * 0.56f), Offset(cx + u * 0.56f, cy + u * 0.56f), u * 0.14f, StrokeCap.Round)
        }

        // 553: No Smoking (Red prohibition circle with cigarette)
        553 -> {
            drawCircle(Color.White, u * 0.86f, Offset(cx, cy))
            drawRoundRect(Color(0xFF334155), Offset(cx - u * 0.44f, cy - u * 0.08f), Size(u * 0.88f, u * 0.18f), CornerRadius(4f))
            drawRoundRect(Color(0xFFEA580C), Offset(cx + u * 0.26f, cy - u * 0.08f), Size(u * 0.18f, u * 0.18f), CornerRadius(4f))
            drawCircle(Color(0xFFDC2626), u * 0.82f, Offset(cx, cy), style = Stroke(u * 0.14f))
            drawLine(Color(0xFFDC2626), Offset(cx - u * 0.56f, cy - u * 0.56f), Offset(cx + u * 0.56f, cy + u * 0.56f), u * 0.14f, StrokeCap.Round)
        }

        // 554: Fragile (Cracked glass goblet icon)
        554 -> {
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.78f, cy - u * 0.78f), Size(u * 1.56f, u * 1.56f), CornerRadius(24f))
            drawArc(Color.White, 0f, 180f, true, Offset(cx - u * 0.36f, cy - u * 0.48f), Size(u * 0.72f, u * 0.68f))
            drawLine(Color.White, Offset(cx, cy + u * 0.16f), Offset(cx, cy + u * 0.50f), 10f, StrokeCap.Round)
            drawLine(Color.White, Offset(cx - u * 0.24f, cy + u * 0.50f), Offset(cx + u * 0.24f, cy + u * 0.50f), 10f, StrokeCap.Round)
            val crack = Path().apply {
                moveTo(cx - u * 0.04f, cy - u * 0.14f)
                lineTo(cx + u * 0.08f, cy - u * 0.02f)
                lineTo(cx - u * 0.04f, cy + u * 0.10f)
            }
            drawPath(crack, Color(0xFFDC2626), style = Stroke(6f, cap = StrokeCap.Round))
        }

        // 555: Keep Dry (Umbrella with falling raindrops)
        555 -> {
            drawRoundRect(Color(0xFF0284C7), Offset(cx - u * 0.78f, cy - u * 0.78f), Size(u * 1.56f, u * 1.56f), CornerRadius(24f))
            drawArc(Color.White, 180f, 180f, true, Offset(cx - u * 0.50f, cy - u * 0.26f), Size(u * 1.00f, u * 0.76f))
            drawLine(Color.White, Offset(cx, cy - u * 0.34f), Offset(cx, cy + u * 0.52f), 9f, StrokeCap.Round)
            for (dx in listOf(-0.34f, 0f, 0.34f)) {
                drawCircle(Color(0xFFBAE6FD), u * 0.07f, Offset(cx + dx * u, cy - u * 0.46f))
            }
        }

        // 556: Laser Hazard (Warning triangle with bright starburst & beam)
        556 -> {
            drawWarningTriangle(cx, cy, u * 0.94f)
            drawCircle(Color(0xFFDC2626), u * 0.16f, Offset(cx - u * 0.12f, cy + u * 0.20f))
            drawLine(Color(0xFFDC2626), Offset(cx - u * 0.12f, cy + u * 0.20f), Offset(cx + u * 0.42f, cy + u * 0.20f), 9f, StrokeCap.Round)
            for (angle in listOf(-45f, -135f, 45f, 135f, -90f, 90f)) {
                val rad = (angle * PI / 180.0).toFloat()
                drawLine(
                    Color(0xFF0F172A),
                    Offset(cx - u * 0.12f, cy + u * 0.20f),
                    Offset(cx - u * 0.12f + cos(rad) * u * 0.32f, cy + u * 0.20f + sin(rad) * u * 0.32f),
                    5f,
                    StrokeCap.Round
                )
            }
        }

        // 557: Magnetic Field (Warning triangle with U-magnet)
        557 -> {
            drawWarningTriangle(cx, cy, u * 0.94f)
            drawArc(Color(0xFF0F172A), 180f, 180f, false, Offset(cx - u * 0.28f, cy - u * 0.06f), Size(u * 0.56f, u * 0.56f), style = Stroke(u * 0.14f, cap = StrokeCap.Butt))
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.35f, cy + u * 0.22f), Size(u * 0.14f, u * 0.24f), CornerRadius(3f))
            drawRoundRect(Color(0xFF2563EB), Offset(cx + u * 0.21f, cy + u * 0.22f), Size(u * 0.14f, u * 0.24f), CornerRadius(3f))
        }

        // 558: Hard Hat Area (Blue mandatory circle with white safety helmet)
        558 -> {
            drawCircle(Color(0xFF2563EB), u * 0.86f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.86f, Offset(cx, cy), style = Stroke(8f))
            drawArc(Color.White, 180f, 180f, true, Offset(cx - u * 0.44f, cy - u * 0.34f), Size(u * 0.88f, u * 0.72f))
            drawRoundRect(Color.White, Offset(cx - u * 0.52f, cy + u * 0.02f), Size(u * 1.04f, u * 0.12f), CornerRadius(6f))
            drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.08f, cy - u * 0.34f), Size(u * 0.16f, u * 0.34f), CornerRadius(4f))
        }

        // 559: Emergency Exit (Green safety sign with running person & doorway)
        559 -> {
            drawRoundRect(Color(0xFF16A34A), Offset(cx - u * 0.86f, cy - u * 0.66f), Size(u * 1.72f, u * 1.32f), CornerRadius(20f))
            drawRoundRect(Color.White, Offset(cx + u * 0.16f, cy - u * 0.46f), Size(u * 0.48f, u * 0.92f), CornerRadius(6f))
            drawCircle(Color.White, u * 0.11f, Offset(cx - u * 0.28f, cy - u * 0.26f))
            drawLine(Color.White, Offset(cx - u * 0.28f, cy - u * 0.12f), Offset(cx - u * 0.18f, cy + u * 0.16f), u * 0.11f, StrokeCap.Round)
            drawLine(Color.White, Offset(cx - u * 0.18f, cy + u * 0.14f), Offset(cx + u * 0.08f, cy + u * 0.38f), u * 0.09f, StrokeCap.Round)
            drawLine(Color.White, Offset(cx - u * 0.20f, cy + u * 0.14f), Offset(cx - u * 0.44f, cy + u * 0.38f), u * 0.09f, StrokeCap.Round)
        }

        // 560: First Aid (Green safety square with crisp white medical cross)
        560 -> {
            drawRoundRect(Color(0xFF16A34A), Offset(cx - u * 0.80f, cy - u * 0.80f), Size(u * 1.60f, u * 1.60f), CornerRadius(24f))
            drawRoundRect(Color.White, Offset(cx - u * 0.16f, cy - u * 0.48f), Size(u * 0.32f, u * 0.96f), CornerRadius(8f))
            drawRoundRect(Color.White, Offset(cx - u * 0.48f, cy - u * 0.16f), Size(u * 0.96f, u * 0.32f), CornerRadius(8f))
        }
    }
}

private fun DrawScope.drawWarningTriangle(cx: Float, cy: Float, r: Float) {
    val outer = Path().apply {
        moveTo(cx, cy - r * 0.92f)
        lineTo(cx + r * 0.92f, cy + r * 0.70f)
        lineTo(cx - r * 0.92f, cy + r * 0.70f)
        close()
    }
    drawPath(outer, Color(0xFFFACC15))
    drawPath(outer, Color(0xFF0F172A), style = Stroke(12f, join = StrokeJoin.Round))
}

private fun DrawScope.drawHazardDiamond(cx: Float, cy: Float, r: Float, fill: Color, border: Color) {
    val diamond = Path().apply {
        moveTo(cx, cy - r)
        lineTo(cx + r, cy)
        lineTo(cx, cy + r)
        lineTo(cx - r, cy)
        close()
    }
    drawPath(diamond, fill)
    drawPath(diamond, border, style = Stroke(10f, join = StrokeJoin.Round))
}
