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
import com.example.model.WordItem

fun DrawScope.drawInternalOrgansArtwork(word: WordItem) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.50f
    val u = minOf(w, h) * 0.36f

    drawBackdrop(BackdropType.STUDIO_WARM)
    drawGroundShadow(cx, cy + u * 1.06f, u * 0.82f, u * 0.13f)

    when (word.id) {
        // 160: Heart (fallback vector if photo missing)
        160 -> {
            val heart = Path().apply {
                moveTo(cx, cy + u * 0.78f)
                cubicTo(cx - u * 0.96f, cy + u * 0.16f, cx - u * 0.88f, cy - u * 0.66f, cx, cy - u * 0.24f)
                cubicTo(cx + u * 0.88f, cy - u * 0.66f, cx + u * 0.96f, cy + u * 0.16f, cx, cy + u * 0.78f)
                close()
            }
            drawPath(heart, Brush.radialGradient(listOf(Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFB91C1C))))
        }

        // 501: Brain
        501 -> {
            drawShadedCircle(Offset(cx - u * 0.28f, cy - u * 0.08f), u * 0.54f, Color(0xFFFBCFE8), Color(0xFFF472B6), Color(0xFFDB2777))
            drawShadedCircle(Offset(cx + u * 0.28f, cy - u * 0.08f), u * 0.54f, Color(0xFFFBCFE8), Color(0xFFF472B6), Color(0xFFDB2777))
            drawRoundRect(Color(0xFFF9A8D4), Offset(cx - u * 0.68f, cy - u * 0.04f), Size(u * 1.36f, u * 0.46f), CornerRadius(u * 0.24f))
            drawLine(Color(0xFF9D174D), Offset(cx, cy - u * 0.58f), Offset(cx, cy + u * 0.36f), 6f, StrokeCap.Round)
            // Brain folds
            drawArc(Color(0xFFBE185D), 190f, 150f, false, Offset(cx - u * 0.54f, cy - u * 0.42f), Size(u * 0.44f, u * 0.34f), style = Stroke(6f, cap = StrokeCap.Round))
            drawArc(Color(0xFFBE185D), 200f, 150f, false, Offset(cx + u * 0.10f, cy - u * 0.42f), Size(u * 0.44f, u * 0.34f), style = Stroke(6f, cap = StrokeCap.Round))
            drawArc(Color(0xFFBE185D), 10f, 160f, false, Offset(cx - u * 0.52f, cy - u * 0.02f), Size(u * 0.40f, u * 0.30f), style = Stroke(6f, cap = StrokeCap.Round))
            drawArc(Color(0xFFBE185D), 10f, 160f, false, Offset(cx + u * 0.12f, cy - u * 0.02f), Size(u * 0.40f, u * 0.30f), style = Stroke(6f, cap = StrokeCap.Round))
            // Brainstem
            drawRoundRect(Color(0xFFF472B6), Offset(cx - u * 0.12f, cy + u * 0.32f), Size(u * 0.24f, u * 0.42f), CornerRadius(u * 0.10f))
        }

        // 502: Lungs
        502 -> {
            // Trachea & bronchi
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.09f, cy - u * 0.84f), Size(u * 0.18f, u * 0.54f), CornerRadius(8f))
            drawLine(Color(0xFF94A3B8), Offset(cx, cy - u * 0.32f), Offset(cx - u * 0.36f, cy - u * 0.04f), u * 0.11f, StrokeCap.Round)
            drawLine(Color(0xFF94A3B8), Offset(cx, cy - u * 0.32f), Offset(cx + u * 0.36f, cy - u * 0.04f), u * 0.11f, StrokeCap.Round)
            // Left and right lung lobes
            val leftLung = Path().apply {
                moveTo(cx - u * 0.12f, cy - u * 0.40f)
                cubicTo(cx - u * 0.78f, cy - u * 0.42f, cx - u * 0.94f, cy + u * 0.36f, cx - u * 0.72f, cy + u * 0.70f)
                cubicTo(cx - u * 0.42f, cy + u * 0.80f, cx - u * 0.10f, cy + u * 0.60f, cx - u * 0.12f, cy - u * 0.40f)
                close()
            }
            val rightLung = Path().apply {
                moveTo(cx + u * 0.12f, cy - u * 0.40f)
                cubicTo(cx + u * 0.78f, cy - u * 0.42f, cx + u * 0.94f, cy + u * 0.36f, cx + u * 0.72f, cy + u * 0.70f)
                cubicTo(cx + u * 0.42f, cy + u * 0.80f, cx + u * 0.10f, cy + u * 0.60f, cx + u * 0.12f, cy - u * 0.40f)
                close()
            }
            val lungBrush = Brush.verticalGradient(listOf(Color(0xFFFDA4AF), Color(0xFFFB7185), Color(0xFFE11D48)))
            drawPath(leftLung, lungBrush)
            drawPath(rightLung, lungBrush)
            // Bronchiole branches
            drawLine(Color(0xFFFFE4E6), Offset(cx - u * 0.24f, cy - u * 0.04f), Offset(cx - u * 0.56f, cy + u * 0.30f), 6f, StrokeCap.Round)
            drawLine(Color(0xFFFFE4E6), Offset(cx + u * 0.24f, cy - u * 0.04f), Offset(cx + u * 0.56f, cy + u * 0.30f), 6f, StrokeCap.Round)
        }

        // 503: Stomach
        503 -> {
            drawRoundRect(Color(0xFFFDBA74), Offset(cx - u * 0.24f, cy - u * 0.86f), Size(u * 0.18f, u * 0.42f), CornerRadius(8f))
            val stomach = Path().apply {
                moveTo(cx - u * 0.14f, cy - u * 0.50f)
                cubicTo(cx + u * 0.72f, cy - u * 0.52f, cx + u * 0.88f, cy + u * 0.34f, cx + u * 0.14f, cy + u * 0.66f)
                cubicTo(cx - u * 0.56f, cy + u * 0.86f, cx - u * 0.84f, cy + u * 0.24f, cx - u * 0.42f, cy - u * 0.10f)
                cubicTo(cx - u * 0.22f, cy - u * 0.22f, cx - u * 0.28f, cy - u * 0.46f, cx - u * 0.14f, cy - u * 0.50f)
                close()
            }
            drawPath(stomach, Brush.radialGradient(listOf(Color(0xFFFED7AA), Color(0xFFFB923C), Color(0xFFEA580C))))
            drawArc(Color(0xFFFFEDD5), 20f, 120f, false, Offset(cx - u * 0.20f, cy - u * 0.18f), Size(u * 0.64f, u * 0.52f), style = Stroke(6f, cap = StrokeCap.Round))
        }

        // 504: Liver
        504 -> {
            val liver = Path().apply {
                moveTo(cx - u * 0.84f, cy - u * 0.22f)
                cubicTo(cx - u * 0.82f, cy - u * 0.72f, cx + u * 0.78f, cy - u * 0.64f, cx + u * 0.84f, cy - u * 0.18f)
                cubicTo(cx + u * 0.72f, cy + u * 0.18f, cx - u * 0.14f, cy + u * 0.34f, cx - u * 0.56f, cy + u * 0.68f)
                cubicTo(cx - u * 0.88f, cy + u * 0.54f, cx - u * 0.86f, cy + u * 0.08f, cx - u * 0.84f, cy - u * 0.22f)
                close()
            }
            drawPath(liver, Brush.linearGradient(listOf(Color(0xFFB91C1C), Color(0xFF991B1B), Color(0xFF7F1D1D))))
            drawLine(Color(0xFFFCA5A5).copy(alpha = 0.55f), Offset(cx - u * 0.10f, cy - u * 0.54f), Offset(cx - u * 0.18f, cy + u * 0.22f), 6f, StrokeCap.Round)
        }

        // 505: Kidneys
        505 -> {
            // Central vessels
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.09f, cy - u * 0.72f), Size(u * 0.10f, u * 1.24f), CornerRadius(5f))
            drawRoundRect(Color(0xFF2563EB), Offset(cx + u * 0.02f, cy - u * 0.72f), Size(u * 0.10f, u * 1.24f), CornerRadius(5f))
            // Left bean kidney
            rotate(-12f, Offset(cx - u * 0.46f, cy)) {
                drawOval(Brush.radialGradient(listOf(Color(0xFFFCA5A5), Color(0xFFDC2626), Color(0xFF991B1B))), Offset(cx - u * 0.78f, cy - u * 0.48f), Size(u * 0.58f, u * 0.94f))
            }
            // Right bean kidney
            rotate(12f, Offset(cx + u * 0.46f, cy + u * 0.06f)) {
                drawOval(Brush.radialGradient(listOf(Color(0xFFFCA5A5), Color(0xFFDC2626), Color(0xFF991B1B))), Offset(cx + u * 0.20f, cy - u * 0.42f), Size(u * 0.58f, u * 0.94f))
            }
            // Ureters
            drawLine(Color(0xFFFDE68A), Offset(cx - u * 0.24f, cy + u * 0.04f), Offset(cx - u * 0.18f, cy + u * 0.78f), 7f, StrokeCap.Round)
            drawLine(Color(0xFFFDE68A), Offset(cx + u * 0.24f, cy + u * 0.10f), Offset(cx + u * 0.18f, cy + u * 0.78f), 7f, StrokeCap.Round)
        }

        // 506: Small Intestine
        506 -> {
            val coils = Path().apply {
                moveTo(cx - u * 0.56f, cy - u * 0.46f)
                cubicTo(cx + u * 0.68f, cy - u * 0.48f, cx + u * 0.68f, cy - u * 0.16f, cx - u * 0.48f, cy - u * 0.16f)
                cubicTo(cx - u * 0.66f, cy - u * 0.16f, cx - u * 0.66f, cy + u * 0.18f, cx + u * 0.50f, cy + u * 0.18f)
                cubicTo(cx + u * 0.66f, cy + u * 0.18f, cx + u * 0.66f, cy + u * 0.52f, cx - u * 0.46f, cy + u * 0.52f)
            }
            drawPath(coils, Color(0xFFDB2777), style = Stroke(width = u * 0.28f, cap = StrokeCap.Round))
            drawPath(coils, Color(0xFFFBCFE8), style = Stroke(width = u * 0.20f, cap = StrokeCap.Round))
        }

        // 507: Large Intestine
        507 -> {
            val colon = Path().apply {
                moveTo(cx - u * 0.60f, cy + u * 0.62f)
                lineTo(cx - u * 0.60f, cy - u * 0.46f)
                cubicTo(cx - u * 0.60f, cy - u * 0.68f, cx + u * 0.60f, cy - u * 0.68f, cx + u * 0.60f, cy - u * 0.46f)
                lineTo(cx + u * 0.60f, cy + u * 0.48f)
                cubicTo(cx + u * 0.60f, cy + u * 0.64f, cx + u * 0.04f, cy + u * 0.42f, cx, cy + u * 0.78f)
            }
            drawPath(colon, Color(0xFF9D174D), style = Stroke(width = u * 0.34f, cap = StrokeCap.Round))
            drawPath(colon, Color(0xFFF472B6), style = Stroke(width = u * 0.26f, cap = StrokeCap.Round))
        }

        // 508: Esophagus
        508 -> {
            // Throat funnel to tube leading to top of stomach
            drawRoundRect(Color(0xFFFB7185), Offset(cx - u * 0.16f, cy - u * 0.86f), Size(u * 0.32f, u * 1.18f), CornerRadius(14f))
            drawRoundRect(Color(0xFFFECDD3), Offset(cx - u * 0.07f, cy - u * 0.82f), Size(u * 0.14f, u * 1.10f), CornerRadius(8f))
            // Faint lower stomach pouch
            drawOval(Color(0xFFFB923C), Offset(cx - u * 0.26f, cy + u * 0.20f), Size(u * 0.76f, u * 0.56f))
        }

        // 509: Trachea
        509 -> {
            drawRoundRect(Color(0xFF38BDF8), Offset(cx - u * 0.18f, cy - u * 0.82f), Size(u * 0.36f, u * 1.16f), CornerRadius(12f))
            // Cartilage rings
            for (i in 0..5) {
                val y = cy - u * 0.70f + i * u * 0.18f
                drawRoundRect(Color(0xFFE0F2FE), Offset(cx - u * 0.21f, y), Size(u * 0.42f, u * 0.09f), CornerRadius(6f))
            }
            // Fork into bronchi
            drawLine(Color(0xFF0284C7), Offset(cx, cy + u * 0.28f), Offset(cx - u * 0.46f, cy + u * 0.68f), u * 0.16f, StrokeCap.Round)
            drawLine(Color(0xFF0284C7), Offset(cx, cy + u * 0.28f), Offset(cx + u * 0.46f, cy + u * 0.68f), u * 0.16f, StrokeCap.Round)
        }

        // 510: Bladder
        510 -> {
            drawLine(Color(0xFFFACC15), Offset(cx - u * 0.56f, cy - u * 0.72f), Offset(cx - u * 0.26f, cy - u * 0.10f), 10f, StrokeCap.Round)
            drawLine(Color(0xFFFACC15), Offset(cx + u * 0.56f, cy - u * 0.72f), Offset(cx + u * 0.26f, cy - u * 0.10f), 10f, StrokeCap.Round)
            drawOval(Brush.radialGradient(listOf(Color(0xFFFDE68A), Color(0xFFF59E0B), Color(0xFFD97706))), Offset(cx - u * 0.52f, cy - u * 0.34f), Size(u * 1.04f, u * 0.88f))
            drawRoundRect(Color(0xFFD97706), Offset(cx - u * 0.08f, cy + u * 0.46f), Size(u * 0.16f, u * 0.34f), CornerRadius(8f))
        }

        // 511: Pancreas
        511 -> {
            rotate(-18f, Offset(cx, cy)) {
                val pancreas = Path().apply {
                    moveTo(cx - u * 0.78f, cy + u * 0.22f)
                    cubicTo(cx - u * 0.86f, cy - u * 0.34f, cx - u * 0.20f, cy - u * 0.38f, cx + u * 0.82f, cy - u * 0.10f)
                    cubicTo(cx + u * 0.90f, cy + u * 0.08f, cx + u * 0.14f, cy + u * 0.36f, cx - u * 0.56f, cy + u * 0.44f)
                    close()
                }
                drawPath(pancreas, Brush.linearGradient(listOf(Color(0xFFFDE047), Color(0xFFEAB308), Color(0xFFCA8A04))))
                drawLine(Color(0xFFFEF9C3), Offset(cx - u * 0.52f, cy + u * 0.12f), Offset(cx + u * 0.66f, cy - u * 0.02f), 6f, StrokeCap.Round)
            }
        }

        // 512: Spleen
        512 -> {
            rotate(24f, Offset(cx, cy)) {
                drawOval(Brush.radialGradient(listOf(Color(0xFFD8B4FE), Color(0xFF9333EA), Color(0xFF6B21A8))), Offset(cx - u * 0.52f, cy - u * 0.70f), Size(u * 1.04f, u * 1.40f))
            }
            drawLine(Color(0xFFEF4444), Offset(cx + u * 0.44f, cy + u * 0.12f), Offset(cx + u * 0.16f, cy + u * 0.02f), 8f, StrokeCap.Round)
        }

        // 513: Gallbladder
        513 -> {
            drawLine(Color(0xFF15803D), Offset(cx - u * 0.24f, cy - u * 0.74f), Offset(cx + u * 0.10f, cy - u * 0.22f), 10f, StrokeCap.Round)
            rotate(-18f, Offset(cx + u * 0.06f, cy + u * 0.14f)) {
                drawOval(Brush.radialGradient(listOf(Color(0xFF86EFAC), Color(0xFF22C55E), Color(0xFF15803D))), Offset(cx - u * 0.34f, cy - u * 0.30f), Size(u * 0.76f, u * 1.02f))
            }
        }

        // 514: Diaphragm
        514 -> {
            // Soft lung silhouettes above the muscular dome
            drawOval(Color(0xFFFDA4AF).copy(alpha = 0.70f), Offset(cx - u * 0.74f, cy - u * 0.74f), Size(u * 0.64f, u * 0.80f))
            drawOval(Color(0xFFFDA4AF).copy(alpha = 0.70f), Offset(cx + u * 0.10f, cy - u * 0.74f), Size(u * 0.64f, u * 0.80f))
            val dome = Path().apply {
                moveTo(cx - u * 0.88f, cy + u * 0.48f)
                cubicTo(cx - u * 0.48f, cy - u * 0.16f, cx + u * 0.48f, cy - u * 0.16f, cx + u * 0.88f, cy + u * 0.48f)
                cubicTo(cx + u * 0.46f, cy + u * 0.18f, cx - u * 0.46f, cy + u * 0.18f, cx - u * 0.88f, cy + u * 0.48f)
                close()
            }
            drawPath(dome, Brush.horizontalGradient(listOf(Color(0xFFB91C1C), Color(0xFFEF4444), Color(0xFFB91C1C))))
        }

        // 515: Thyroid
        515 -> {
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.14f, cy - u * 0.82f), Size(u * 0.28f, u * 1.56f), CornerRadius(10f))
            // Butterfly-shaped gland lobes
            drawOval(Brush.radialGradient(listOf(Color(0xFFFECACA), Color(0xFFF87171), Color(0xFFDC2626))), Offset(cx - u * 0.68f, cy - u * 0.44f), Size(u * 0.56f, u * 0.88f))
            drawOval(Brush.radialGradient(listOf(Color(0xFFFECACA), Color(0xFFF87171), Color(0xFFDC2626))), Offset(cx + u * 0.12f, cy - u * 0.44f), Size(u * 0.56f, u * 0.88f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.24f, cy - u * 0.12f), Size(u * 0.48f, u * 0.24f), CornerRadius(8f))
        }

        // 516: Appendix
        516 -> {
            drawRoundRect(Color(0xFFF472B6), Offset(cx - u * 0.52f, cy - u * 0.68f), Size(u * 0.72f, u * 0.92f), CornerRadius(u * 0.34f))
            val appendix = Path().apply {
                moveTo(cx - u * 0.10f, cy + u * 0.16f)
                cubicTo(cx + u * 0.12f, cy + u * 0.56f, cx + u * 0.56f, cy + u * 0.48f, cx + u * 0.62f, cy + u * 0.72f)
            }
            drawPath(appendix, Color(0xFFBE185D), style = Stroke(width = u * 0.16f, cap = StrokeCap.Round))
            drawPath(appendix, Color(0xFFFBCFE8), style = Stroke(width = u * 0.10f, cap = StrokeCap.Round))
        }

        // 517: Larynx
        517 -> {
            drawRoundRect(Color(0xFF93C5FD), Offset(cx - u * 0.20f, cy + u * 0.16f), Size(u * 0.40f, u * 0.62f), CornerRadius(10f))
            // Voice box cartilage shield
            val shield = Path().apply {
                moveTo(cx - u * 0.46f, cy - u * 0.52f)
                lineTo(cx, cy - u * 0.36f)
                lineTo(cx + u * 0.46f, cy - u * 0.52f)
                lineTo(cx + u * 0.36f, cy + u * 0.22f)
                lineTo(cx, cy + u * 0.34f)
                lineTo(cx - u * 0.36f, cy + u * 0.22f)
                close()
            }
            drawPath(shield, Brush.verticalGradient(listOf(Color(0xFFDBEAFE), Color(0xFF60A5FA), Color(0xFF2563EB))))
            drawLine(Color.White, Offset(cx - u * 0.16f, cy - u * 0.18f), Offset(cx, cy + u * 0.08f), 6f, StrokeCap.Round)
            drawLine(Color.White, Offset(cx + u * 0.16f, cy - u * 0.18f), Offset(cx, cy + u * 0.08f), 6f, StrokeCap.Round)
        }

        // 518: Pharynx
        518 -> {
            val throat = Path().apply {
                moveTo(cx - u * 0.46f, cy - u * 0.72f)
                cubicTo(cx + u * 0.42f, cy - u * 0.72f, cx + u * 0.48f, cy - u * 0.04f, cx + u * 0.22f, cy + u * 0.76f)
                lineTo(cx - u * 0.22f, cy + u * 0.76f)
                cubicTo(cx - u * 0.20f, cy + u * 0.10f, cx - u * 0.48f, cy - u * 0.16f, cx - u * 0.46f, cy - u * 0.72f)
                close()
            }
            drawPath(throat, Brush.verticalGradient(listOf(Color(0xFFFDA4AF), Color(0xFFFB7185), Color(0xFFE11D48))))
            drawArc(Color(0xFFFFE4E6), 0f, 180f, false, Offset(cx - u * 0.14f, cy - u * 0.48f), Size(u * 0.28f, u * 0.36f), style = Stroke(8f, cap = StrokeCap.Round))
        }

        // 519: Tonsils
        519 -> {
            // Open mouth arch with glowing twin tonsils on each side
            drawOval(Color(0xFF9F1239), Offset(cx - u * 0.72f, cy - u * 0.54f), Size(u * 1.44f, u * 1.12f))
            drawArc(Color(0xFFFB7185), 180f, 180f, false, Offset(cx - u * 0.56f, cy - u * 0.40f), Size(u * 1.12f, u * 0.64f), style = Stroke(10f, cap = StrokeCap.Round))
            // Uvula
            drawOval(Color(0xFFF43F5E), Offset(cx - u * 0.09f, cy - u * 0.40f), Size(u * 0.18f, u * 0.34f))
            // Twin tonsils
            drawShadedCircle(Offset(cx - u * 0.42f, cy + u * 0.02f), u * 0.22f, Color(0xFFFDE68A), Color(0xFFFCA5A5), Color(0xFFEF4444))
            drawShadedCircle(Offset(cx + u * 0.42f, cy + u * 0.02f), u * 0.22f, Color(0xFFFDE68A), Color(0xFFFCA5A5), Color(0xFFEF4444))
            // Tongue base
            drawArc(Color(0xFFF472B6), 180f, 180f, true, Offset(cx - u * 0.46f, cy + u * 0.22f), Size(u * 0.92f, u * 0.56f))
        }

        else -> drawShadedCircle(Offset(cx, cy), u * 0.6f, Color(0xFFFECACA), Color(0xFFEF4444), Color(0xFFB91C1C))
    }
}
