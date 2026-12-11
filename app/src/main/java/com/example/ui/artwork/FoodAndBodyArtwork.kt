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
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawFoodAndBodyArtwork(word: WordItem) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.50f
    val u = minOf(w, h) * 0.36f

    when (word.categoryId) {
        "fruits", "food" -> drawBackdrop(BackdropType.TABLETOP)
        "vegetables" -> drawBackdrop(if (word.id in listOf(101, 106, 112)) BackdropType.FARM else BackdropType.TABLETOP)
        else -> drawBackdrop(BackdropType.STUDIO_WARM)
    }

    drawGroundShadow(cx, cy + u * 1.05f, u * 0.85f, u * 0.14f)

    when (word.id) {
        // ==================== FRUITS (81-100) ====================
        // 81: Apple
        81 -> {
            drawShadedCircle(Offset(cx - u * 0.22f, cy + u * 0.05f), u * 0.62f, Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFB91C1C))
            drawShadedCircle(Offset(cx + u * 0.22f, cy + u * 0.05f), u * 0.62f, Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFB91C1C))
            drawLine(Color(0xFF78350F), Offset(cx, cy - u * 0.45f), Offset(cx + u * 0.08f, cy - u * 0.82f), u * 0.09f, StrokeCap.Round)
            drawLeaf(cx + u * 0.05f, cy - u * 0.65f, u * 0.45f, -25f, Color(0xFF22C55E))
        }
        // 82: Banana
        82 -> {
            val banana = Path().apply {
                moveTo(cx - u * 0.85f, cy - u * 0.35f)
                cubicTo(cx - u * 0.40f, cy + u * 0.85f, cx + u * 0.55f, cy + u * 0.70f, cx + u * 0.88f, cy - u * 0.20f)
                cubicTo(cx + u * 0.48f, cy + u * 0.32f, cx - u * 0.30f, cy + u * 0.38f, cx - u * 0.72f, cy - u * 0.45f)
                close()
            }
            drawPath(banana, Brush.linearGradient(listOf(Color(0xFFFEF08A), Color(0xFFFACC15), Color(0xFFEAB308))))
            drawCircle(Color(0xFF78350F), u * 0.07f, Offset(cx - u * 0.80f, cy - u * 0.40f))
            drawCircle(Color(0xFF78350F), u * 0.06f, Offset(cx + u * 0.86f, cy - u * 0.20f))
        }
        // 83: Orange
        83 -> {
            drawShadedCircle(Offset(cx, cy + u * 0.05f), u * 0.78f, Color(0xFFFDBA74), Color(0xFFF97316), Color(0xFFC2410C))
            drawCircle(Color(0xFFC2410C).copy(alpha = 0.28f), u * 0.03f, Offset(cx - u * 0.32f, cy + u * 0.12f))
            drawCircle(Color(0xFFC2410C).copy(alpha = 0.28f), u * 0.03f, Offset(cx + u * 0.28f, cy + u * 0.30f))
            drawLeaf(cx, cy - u * 0.72f, u * 0.42f, -20f, Color(0xFF16A34A))
        }
        // 84: Strawberry
        84 -> {
            val berry = Path().apply {
                moveTo(cx, cy + u * 0.88f)
                cubicTo(cx - u * 0.85f, cy + u * 0.35f, cx - u * 0.75f, cy - u * 0.55f, cx, cy - u * 0.48f)
                cubicTo(cx + u * 0.75f, cy - u * 0.55f, cx + u * 0.85f, cy + u * 0.35f, cx, cy + u * 0.88f)
                close()
            }
            drawPath(berry, Brush.radialGradient(listOf(Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFBE123C))))
            for (pt in listOf(-0.28f to -0.1f, 0.28f to -0.1f, 0f to 0.1f, -0.22f to 0.25f, 0.22f to 0.25f, 0f to 0.52f)) {
                drawOval(Color(0xFFFEF08A), Offset(cx + pt.first * u - 4f, cy + pt.second * u - 6f), Size(8f, 12f))
            }
            for (ang in listOf(-145f, -110f, -70f, -35f)) {
                drawLeaf(cx, cy - u * 0.48f, u * 0.38f, ang, Color(0xFF22C55E))
            }
        }
        // 85: Grapes
        85 -> {
            drawLine(Color(0xFF78350F), Offset(cx, cy - u * 0.92f), Offset(cx, cy - u * 0.50f), u * 0.08f, StrokeCap.Round)
            drawLeaf(cx, cy - u * 0.72f, u * 0.44f, -25f, Color(0xFF22C55E))
            val coords = listOf(
                -0.36f to -0.30f, 0f to -0.32f, 0.36f to -0.30f,
                -0.28f to 0.04f, 0.02f to 0.02f, 0.30f to 0.04f,
                -0.16f to 0.36f, 0.16f to 0.36f,
                0f to 0.66f
            )
            coords.forEach { (gx, gy) ->
                drawShadedCircle(Offset(cx + gx * u, cy + gy * u), u * 0.24f, Color(0xFFD8B4FE), Color(0xFF9333EA), Color(0xFF581C87))
            }
        }
        // 86: Watermelon
        86 -> {
            drawArc(Color(0xFF15803D), 0f, 180f, true, Offset(cx - u * 0.92f, cy - u * 0.40f), Size(u * 1.84f, u * 1.65f))
            drawArc(Color(0xFFDCFCE7), 0f, 180f, true, Offset(cx - u * 0.84f, cy - u * 0.34f), Size(u * 1.68f, u * 1.48f))
            drawArc(Color(0xFFEF4444), 0f, 180f, true, Offset(cx - u * 0.76f, cy - u * 0.28f), Size(u * 1.52f, u * 1.32f))
            for (sx in listOf(-0.38f, -0.15f, 0.12f, 0.38f)) {
                drawOval(Color(0xFF1E293B), Offset(cx + sx * u - 5f, cy + u * 0.56f), Size(10f, 16f))
            }
        }
        // 87: Pineapple
        87 -> {
            for (ang in listOf(-120f, -95f, -75f, -55f)) {
                drawLeaf(cx, cy - u * 0.48f, u * 0.62f, ang, Color(0xFF16A34A))
            }
            drawOval(Brush.verticalGradient(listOf(Color(0xFFFDE047), Color(0xFFEAB308), Color(0xFFCA8A04))), Offset(cx - u * 0.52f, cy - u * 0.45f), Size(u * 1.04f, u * 1.35f))
            for (i in -2..2) {
                drawLine(Color(0xFF92400E).copy(alpha = 0.45f), Offset(cx - u * 0.40f, cy + i * u * 0.22f), Offset(cx + u * 0.40f, cy + i * u * 0.22f + u * 0.22f), 3f)
                drawLine(Color(0xFF92400E).copy(alpha = 0.45f), Offset(cx + u * 0.40f, cy + i * u * 0.22f), Offset(cx - u * 0.40f, cy + i * u * 0.22f + u * 0.22f), 3f)
            }
        }
        // 88: Mango
        88 -> {
            rotate(-20f, Offset(cx, cy)) {
                drawOval(Brush.linearGradient(listOf(Color(0xFFEF4444), Color(0xFFF97316), Color(0xFFFACC15))), Offset(cx - u * 0.55f, cy - u * 0.72f), Size(u * 1.10f, u * 1.48f))
            }
            drawLeaf(cx + u * 0.1f, cy - u * 0.68f, u * 0.40f, -30f, Color(0xFF22C55E))
        }
        // 89: Peach
        89 -> {
            drawShadedCircle(Offset(cx - u * 0.16f, cy + u * 0.06f), u * 0.62f, Color(0xFFFDBA74), Color(0xFFFB7185), Color(0xFFE11D48))
            drawShadedCircle(Offset(cx + u * 0.16f, cy + u * 0.06f), u * 0.62f, Color(0xFFFED7AA), Color(0xFFF97316), Color(0xFFEA580C))
            drawLeaf(cx, cy - u * 0.55f, u * 0.42f, -25f, Color(0xFF22C55E))
        }
        // 90: Pear
        90 -> {
            drawShadedCircle(Offset(cx, cy + u * 0.28f), u * 0.58f, Color(0xFFBEF264), Color(0xFF84CC16), Color(0xFF4D7C0F))
            drawShadedCircle(Offset(cx, cy - u * 0.22f), u * 0.38f, Color(0xFFD9F99D), Color(0xFFA3E635), Color(0xFF65A30D))
            drawLine(Color(0xFF78350F), Offset(cx, cy - u * 0.58f), Offset(cx + u * 0.06f, cy - u * 0.88f), u * 0.07f, StrokeCap.Round)
            drawLeaf(cx, cy - u * 0.68f, u * 0.38f, -20f, Color(0xFF22C55E))
        }
        // 91: Cherry
        91 -> {
            drawLine(Color(0xFF15803D), Offset(cx, cy - u * 0.72f), Offset(cx - u * 0.38f, cy + u * 0.12f), u * 0.07f, StrokeCap.Round)
            drawLine(Color(0xFF15803D), Offset(cx, cy - u * 0.72f), Offset(cx + u * 0.38f, cy + u * 0.12f), u * 0.07f, StrokeCap.Round)
            drawLeaf(cx, cy - u * 0.72f, u * 0.42f, -15f, Color(0xFF22C55E))
            drawShadedCircle(Offset(cx - u * 0.38f, cy + u * 0.36f), u * 0.36f, Color(0xFFFCA5A5), Color(0xFFDC2626), Color(0xFF7F1D1D))
            drawShadedCircle(Offset(cx + u * 0.38f, cy + u * 0.36f), u * 0.36f, Color(0xFFFCA5A5), Color(0xFFDC2626), Color(0xFF7F1D1D))
        }
        // 92: Blueberry
        92 -> {
            drawShadedCircle(Offset(cx - u * 0.28f, cy + u * 0.22f), u * 0.40f, Color(0xFF93C5FD), Color(0xFF2563EB), Color(0xFF1E3A8A))
            drawShadedCircle(Offset(cx + u * 0.30f, cy + u * 0.24f), u * 0.38f, Color(0xFF93C5FD), Color(0xFF2563EB), Color(0xFF1E3A8A))
            drawShadedCircle(Offset(cx, cy - u * 0.18f), u * 0.44f, Color(0xFFBFDBFE), Color(0xFF3B82F6), Color(0xFF1E40AF))
            drawCircle(Color(0xFF1E3A8A), u * 0.10f, Offset(cx, cy - u * 0.56f))
        }
        // 93: Lemon
        93 -> {
            drawCircle(Color(0xFFFEF08A), u * 0.20f, Offset(cx - u * 0.75f, cy))
            drawCircle(Color(0xFFFACC15), u * 0.20f, Offset(cx + u * 0.75f, cy))
            drawOval(Brush.radialGradient(listOf(Color(0xFFFEF9C3), Color(0xFFFACC15), Color(0xFFCA8A04))), Offset(cx - u * 0.75f, cy - u * 0.52f), Size(u * 1.50f, u * 1.04f))
            drawLeaf(cx + u * 0.25f, cy - u * 0.48f, u * 0.42f, -25f, Color(0xFF22C55E))
        }
        // 94: Kiwi
        94 -> {
            drawShadedCircle(Offset(cx, cy), u * 0.78f, Color(0xFFA16207), Color(0xFF854D0E), Color(0xFF451A03))
            drawCircle(Color(0xFF84CC16), u * 0.66f, Offset(cx, cy))
            drawOval(Color(0xFFECFCCB), Offset(cx - u * 0.22f, cy - u * 0.28f), Size(u * 0.44f, u * 0.56f))
            for (i in 0 until 12) {
                val a = (i * 30.0) * PI / 180.0
                drawCircle(Color(0xFF1E293B), u * 0.035f, Offset(cx + (u * 0.34f * cos(a)).toFloat(), cy + (u * 0.34f * sin(a)).toFloat()))
            }
        }
        // 95: Coconut
        95 -> {
            drawShadedCircle(Offset(cx - u * 0.22f, cy + u * 0.08f), u * 0.62f, Color(0xFF92400E), Color(0xFF78350F), Color(0xFF451A03))
            drawShadedCircle(Offset(cx + u * 0.26f, cy + u * 0.14f), u * 0.56f, Color(0xFF78350F), Color(0xFF451A03), Color(0xFF292524))
            drawCircle(Color.White, u * 0.44f, Offset(cx + u * 0.26f, cy + u * 0.14f))
            drawCircle(Color(0xFFF1F5F9), u * 0.28f, Offset(cx + u * 0.26f, cy + u * 0.14f))
        }
        // 96: Papaya
        96 -> {
            drawOval(Brush.verticalGradient(listOf(Color(0xFF4ADE80), Color(0xFFFACC15), Color(0xFFF97316))), Offset(cx - u * 0.54f, cy - u * 0.78f), Size(u * 1.08f, u * 1.56f))
            drawOval(Color(0xFFFB923C), Offset(cx - u * 0.38f, cy - u * 0.58f), Size(u * 0.76f, u * 1.16f))
            for (dy in listOf(-0.25f, -0.08f, 0.08f, 0.25f)) {
                drawCircle(Color(0xFF1E293B), u * 0.055f, Offset(cx - u * 0.06f, cy + dy * u))
                drawCircle(Color(0xFF1E293B), u * 0.055f, Offset(cx + u * 0.06f, cy + dy * u))
            }
        }
        // 97: Pomegranate
        97 -> {
            val crown = Path().apply {
                moveTo(cx - u * 0.22f, cy - u * 0.62f); lineTo(cx - u * 0.26f, cy - u * 0.90f)
                lineTo(cx, cy - u * 0.75f); lineTo(cx + u * 0.26f, cy - u * 0.90f)
                lineTo(cx + u * 0.22f, cy - u * 0.62f); close()
            }
            drawPath(crown, Color(0xFFBE123C))
            drawShadedCircle(Offset(cx, cy + u * 0.04f), u * 0.74f, Color(0xFFFB7185), Color(0xFFE11D48), Color(0xFF881337))
        }
        // 98: Plum
        98 -> {
            drawShadedCircle(Offset(cx, cy + u * 0.05f), u * 0.72f, Color(0xFFC084FC), Color(0xFF7E22CE), Color(0xFF4C1D95))
            drawLine(Color(0xFF78350F), Offset(cx, cy - u * 0.62f), Offset(cx + u * 0.06f, cy - u * 0.88f), u * 0.07f, StrokeCap.Round)
            drawLeaf(cx, cy - u * 0.70f, u * 0.35f, -20f, Color(0xFF22C55E))
        }
        // 99: Avocado
        99 -> {
            drawOval(Color(0xFF166534), Offset(cx - u * 0.56f, cy - u * 0.78f), Size(u * 1.12f, u * 1.56f))
            drawOval(Color(0xFFBEF264), Offset(cx - u * 0.46f, cy - u * 0.66f), Size(u * 0.92f, u * 1.32f))
            drawShadedCircle(Offset(cx, cy + u * 0.22f), u * 0.28f, Color(0xFFB45309), Color(0xFF78350F), Color(0xFF451A03))
        }
        // 100: Raspberry
        100 -> {
            val pts = listOf(-0.28f to -0.25f, 0f to -0.28f, 0.28f to -0.25f, -0.34f to 0.05f, 0f to 0.05f, 0.34f to 0.05f, -0.20f to 0.36f, 0.20f to 0.36f, 0f to 0.62f)
            pts.forEach { (rx, ry) ->
                drawShadedCircle(Offset(cx + rx * u, cy + ry * u), u * 0.22f, Color(0xFFFDA4AF), Color(0xFFE11D48), Color(0xFF9F1239))
            }
            drawLeaf(cx, cy - u * 0.50f, u * 0.38f, -155f, Color(0xFF22C55E))
            drawLeaf(cx, cy - u * 0.50f, u * 0.38f, -25f, Color(0xFF22C55E))
        }

        // ==================== VEGETABLES (101-120) ====================
        // 101: Carrot
        101 -> {
            for (ang in listOf(-120f, -90f, -60f)) {
                drawLeaf(cx, cy - u * 0.56f, u * 0.52f, ang, Color(0xFF22C55E))
            }
            val carrot = Path().apply {
                moveTo(cx - u * 0.36f, cy - u * 0.55f)
                cubicTo(cx - u * 0.40f, cy - u * 0.72f, cx + u * 0.40f, cy - u * 0.72f, cx + u * 0.36f, cy - u * 0.55f)
                lineTo(cx, cy + u * 0.90f)
                close()
            }
            drawPath(carrot, Brush.horizontalGradient(listOf(Color(0xFFF97316), Color(0xFFFB923C), Color(0xFFEA580C))))
            drawLine(Color(0xFFC2410C), Offset(cx - u * 0.18f, cy - u * 0.22f), Offset(cx, cy - u * 0.22f), 4f, StrokeCap.Round)
            drawLine(Color(0xFFC2410C), Offset(cx + u * 0.02f, cy + u * 0.14f), Offset(cx + u * 0.16f, cy + u * 0.14f), 4f, StrokeCap.Round)
        }
        // 102: Broccoli
        102 -> {
            drawRoundRect(Color(0xFF4ADE80), Offset(cx - u * 0.20f, cy + u * 0.05f), Size(u * 0.40f, u * 0.80f), CornerRadius(u * 0.15f))
            drawShadedCircle(Offset(cx - u * 0.38f, cy - u * 0.12f), u * 0.38f, Color(0xFF4ADE80), Color(0xFF16A34A), Color(0xFF14532D))
            drawShadedCircle(Offset(cx + u * 0.38f, cy - u * 0.12f), u * 0.38f, Color(0xFF4ADE80), Color(0xFF16A34A), Color(0xFF14532D))
            drawShadedCircle(Offset(cx, cy - u * 0.36f), u * 0.46f, Color(0xFF86EFAC), Color(0xFF22C55E), Color(0xFF15803D))
        }
        // 103: Tomato
        103 -> {
            drawShadedCircle(Offset(cx, cy + u * 0.08f), u * 0.76f, Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFB91C1C))
            for (ang in listOf(-160f, -120f, -60f, -20f)) {
                drawLeaf(cx, cy - u * 0.62f, u * 0.36f, ang, Color(0xFF16A34A))
            }
        }
        // 104: Potato
        104 -> {
            rotate(-15f, Offset(cx, cy)) {
                drawOval(Brush.radialGradient(listOf(Color(0xFFE7D3B0), Color(0xFFC8A165), Color(0xFF926239))), Offset(cx - u * 0.78f, cy - u * 0.54f), Size(u * 1.56f, u * 1.08f))
            }
            drawCircle(Color(0xFF78350F).copy(alpha = 0.45f), u * 0.05f, Offset(cx - u * 0.25f, cy - u * 0.12f))
            drawCircle(Color(0xFF78350F).copy(alpha = 0.45f), u * 0.04f, Offset(cx + u * 0.22f, cy + u * 0.18f))
        }
        // 105: Cucumber
        105 -> {
            rotate(-35f, Offset(cx, cy)) {
                drawRoundRect(Brush.verticalGradient(listOf(Color(0xFF4ADE80), Color(0xFF15803D))), Offset(cx - u * 0.92f, cy - u * 0.28f), Size(u * 1.84f, u * 0.56f), CornerRadius(u * 0.28f))
                for (dx in listOf(-0.5f, 0f, 0.45f)) {
                    drawCircle(Color(0xFF14532D), u * 0.035f, Offset(cx + dx * u, cy - u * 0.08f))
                }
            }
        }
        // 106: Corn
        106 -> {
            drawOval(Brush.verticalGradient(listOf(Color(0xFFFEF08A), Color(0xFFFACC15), Color(0xFFEAB308))), Offset(cx - u * 0.38f, cy - u * 0.82f), Size(u * 0.76f, u * 1.52f))
            for (row in -3..1) {
                for (col in -1..1) {
                    drawCircle(Color(0xFFCA8A04).copy(alpha = 0.45f), u * 0.04f, Offset(cx + col * u * 0.18f, cy + row * u * 0.20f))
                }
            }
            drawLeaf(cx - u * 0.15f, cy + u * 0.75f, u * 0.82f, -125f, Color(0xFF22C55E))
            drawLeaf(cx + u * 0.15f, cy + u * 0.75f, u * 0.82f, -55f, Color(0xFF16A34A))
        }
        // 107: Spinach
        107 -> {
            drawLeaf(cx - u * 0.2f, cy + u * 0.6f, u * 1.1f, -110f, Color(0xFF15803D))
            drawLeaf(cx + u * 0.2f, cy + u * 0.6f, u * 1.1f, -70f, Color(0xFF22C55E))
            drawLeaf(cx, cy + u * 0.72f, u * 1.25f, -90f, Color(0xFF16A34A))
        }
        // 108: Onion
        108 -> {
            drawLeaf(cx, cy - u * 0.62f, u * 0.45f, -100f, Color(0xFF4ADE80))
            drawLeaf(cx, cy - u * 0.62f, u * 0.45f, -80f, Color(0xFF22C55E))
            drawShadedCircle(Offset(cx, cy + u * 0.14f), u * 0.72f, Color(0xFFF5D0FE), Color(0xFFC026D3), Color(0xFF701A75))
        }
        // 109: Garlic
        109 -> {
            drawRoundRect(Color(0xFFE2E8F0), Offset(cx - u * 0.10f, cy - u * 0.86f), Size(u * 0.20f, u * 0.44f), CornerRadius(u * 0.08f))
            drawShadedCircle(Offset(cx - u * 0.30f, cy + u * 0.18f), u * 0.44f, Color.White, Color(0xFFF1F5F9), Color(0xFFCBD5E1))
            drawShadedCircle(Offset(cx + u * 0.30f, cy + u * 0.18f), u * 0.44f, Color.White, Color(0xFFF1F5F9), Color(0xFFCBD5E1))
            drawShadedCircle(Offset(cx, cy + u * 0.12f), u * 0.50f, Color.White, Color(0xFFF8FAFC), Color(0xFFE2E8F0))
        }
        // 110: Bell Pepper
        110 -> {
            drawLine(Color(0xFF15803D), Offset(cx, cy - u * 0.55f), Offset(cx + u * 0.08f, cy - u * 0.85f), u * 0.12f, StrokeCap.Round)
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.66f, cy - u * 0.54f), Size(u * 0.56f, u * 1.24f), CornerRadius(u * 0.28f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx + u * 0.10f, cy - u * 0.54f), Size(u * 0.56f, u * 1.24f), CornerRadius(u * 0.28f))
            drawRoundRect(Color(0xFFF87171), Offset(cx - u * 0.34f, cy - u * 0.58f), Size(u * 0.68f, u * 1.32f), CornerRadius(u * 0.34f))
        }
        // 111: Eggplant
        111 -> {
            drawOval(Brush.verticalGradient(listOf(Color(0xFF7E22CE), Color(0xFF581C87), Color(0xFF3B0764))), Offset(cx - u * 0.46f, cy - u * 0.66f), Size(u * 0.92f, u * 1.48f))
            drawLeaf(cx, cy - u * 0.64f, u * 0.42f, -150f, Color(0xFF22C55E))
            drawLeaf(cx, cy - u * 0.64f, u * 0.42f, -30f, Color(0xFF16A34A))
        }
        // 112: Pumpkin
        112 -> {
            drawLine(Color(0xFF15803D), Offset(cx, cy - u * 0.50f), Offset(cx + u * 0.08f, cy - u * 0.86f), u * 0.14f, StrokeCap.Round)
            drawOval(Color(0xFFEA580C), Offset(cx - u * 0.88f, cy - u * 0.52f), Size(u * 0.80f, u * 1.20f))
            drawOval(Color(0xFFEA580C), Offset(cx + u * 0.08f, cy - u * 0.52f), Size(u * 0.80f, u * 1.20f))
            drawOval(Color(0xFFF97316), Offset(cx - u * 0.46f, cy - u * 0.55f), Size(u * 0.92f, u * 1.26f))
        }
        // 113: Cabbage
        113 -> {
            drawShadedCircle(Offset(cx, cy), u * 0.78f, Color(0xFF86EFAC), Color(0xFF22C55E), Color(0xFF15803D))
            drawArc(Color(0xFFDCFCE7), 200f, 140f, false, Offset(cx - u * 0.58f, cy - u * 0.58f), Size(u * 1.16f, u * 1.16f), style = Stroke(6f))
            drawArc(Color(0xFFDCFCE7), 10f, 130f, false, Offset(cx - u * 0.50f, cy - u * 0.45f), Size(u * 1.00f, u * 1.00f), style = Stroke(6f))
        }
        // 114: Lettuce
        114 -> {
            for (i in 0 until 7) {
                val a = (i * 51.0) * PI / 180.0
                drawShadedCircle(Offset(cx + (u * 0.34f * cos(a)).toFloat(), cy + (u * 0.30f * sin(a)).toFloat()), u * 0.46f, Color(0xFFBEF264), Color(0xFF4ADE80), Color(0xFF16A34A))
            }
            drawShadedCircle(Offset(cx, cy), u * 0.44f, Color(0xFFDCFCE7), Color(0xFF86EFAC), Color(0xFF22C55E))
        }
        // 115: Peas
        115 -> {
            rotate(-25f, Offset(cx, cy)) {
                drawOval(Color(0xFF15803D), Offset(cx - u * 0.92f, cy - u * 0.30f), Size(u * 1.84f, u * 0.62f))
                for (dx in listOf(-0.48f, -0.16f, 0.16f, 0.48f)) {
                    drawShadedCircle(Offset(cx + dx * u, cy), u * 0.16f, Color(0xFFBEF264), Color(0xFF84CC16), Color(0xFF4D7C0F))
                }
            }
        }
        // 116: Radish
        116 -> {
            drawLeaf(cx, cy - u * 0.42f, u * 0.52f, -120f, Color(0xFF22C55E))
            drawLeaf(cx, cy - u * 0.42f, u * 0.52f, -60f, Color(0xFF16A34A))
            drawShadedCircle(Offset(cx, cy + u * 0.14f), u * 0.58f, Color(0xFFFDA4AF), Color(0xFFE11D48), Color(0xFF9F1239))
            drawCircle(Color.White, u * 0.25f, Offset(cx, cy + u * 0.52f))
        }
        // 117: Mushroom
        117 -> {
            drawRoundRect(Color(0xFFFEF3C7), Offset(cx - u * 0.24f, cy), Size(u * 0.48f, u * 0.78f), CornerRadius(u * 0.20f))
            drawArc(Color(0xFFEF4444), 180f, 180f, true, Offset(cx - u * 0.84f, cy - u * 0.72f), Size(u * 1.68f, u * 1.50f))
            drawCircle(Color.White, u * 0.14f, Offset(cx - u * 0.34f, cy - u * 0.26f))
            drawCircle(Color.White, u * 0.16f, Offset(cx + u * 0.22f, cy - u * 0.38f))
            drawCircle(Color.White, u * 0.11f, Offset(cx + u * 0.44f, cy - u * 0.12f))
        }
        // 118: Celery
        118 -> {
            for (dx in listOf(-0.22f, 0f, 0.22f)) {
                drawRoundRect(Color(0xFF84CC16), Offset(cx + dx * u - u * 0.12f, cy - u * 0.40f), Size(u * 0.24f, u * 1.15f), CornerRadius(u * 0.12f))
                drawLeaf(cx + dx * u, cy - u * 0.36f, u * 0.34f, -100f + dx * 60f, Color(0xFF22C55E))
            }
        }
        // 119: Cauliflower
        119 -> {
            drawLeaf(cx - u * 0.2f, cy + u * 0.5f, u * 0.75f, -155f, Color(0xFF22C55E))
            drawLeaf(cx + u * 0.2f, cy + u * 0.5f, u * 0.75f, -25f, Color(0xFF16A34A))
            drawShadedCircle(Offset(cx - u * 0.34f, cy), u * 0.36f, Color.White, Color(0xFFF8FAFC), Color(0xFFE2E8F0))
            drawShadedCircle(Offset(cx + u * 0.34f, cy), u * 0.36f, Color.White, Color(0xFFF8FAFC), Color(0xFFE2E8F0))
            drawShadedCircle(Offset(cx, cy - u * 0.22f), u * 0.46f, Color.White, Color(0xFFFEFCE8), Color(0xFFE2E8F0))
        }
        // 120: Sweet Potato
        120 -> {
            rotate(-22f, Offset(cx, cy)) {
                drawOval(Brush.radialGradient(listOf(Color(0xFFFDBA74), Color(0xFFEA580C), Color(0xFF9A3412))), Offset(cx - u * 0.85f, cy - u * 0.44f), Size(u * 1.70f, u * 0.88f))
            }
        }

        // ==================== FOODS & DRINKS (121-140) ====================
        // 121: Bread
        121 -> {
            drawRoundRect(Color(0xFFD97706), Offset(cx - u * 0.78f, cy - u * 0.35f), Size(u * 1.56f, u * 0.88f), CornerRadius(u * 0.42f))
            drawRoundRect(Color(0xFFFDE68A), Offset(cx - u * 0.66f, cy - u * 0.22f), Size(u * 1.32f, u * 0.64f), CornerRadius(u * 0.32f))
            for (dx in listOf(-0.34f, 0f, 0.34f)) {
                drawLine(Color(0xFFB45309), Offset(cx + dx * u - u * 0.1f, cy - u * 0.30f), Offset(cx + dx * u + u * 0.1f, cy - u * 0.08f), 6f, StrokeCap.Round)
            }
        }
        // 122: Cheese
        122 -> {
            val wedge = Path().apply {
                moveTo(cx - u * 0.78f, cy + u * 0.45f)
                lineTo(cx + u * 0.78f, cy + u * 0.45f)
                lineTo(cx + u * 0.55f, cy - u * 0.45f)
                close()
            }
            drawPath(wedge, Color(0xFFFACC15))
            drawCircle(Color(0xFFCA8A04), u * 0.12f, Offset(cx + u * 0.12f, cy + u * 0.15f))
            drawCircle(Color(0xFFCA8A04), u * 0.09f, Offset(cx + u * 0.46f, cy + u * 0.24f))
            drawCircle(Color(0xFFCA8A04), u * 0.08f, Offset(cx + u * 0.36f, cy - u * 0.10f))
        }
        // 123: Milk
        123 -> {
            drawRoundRect(Color(0xFF60A5FA), Offset(cx - u * 0.46f, cy - u * 0.40f), Size(u * 0.92f, u * 1.15f), CornerRadius(u * 0.10f))
            drawRoundRect(Color.White, Offset(cx - u * 0.40f, cy - u * 0.18f), Size(u * 0.80f, u * 0.65f), CornerRadius(u * 0.06f))
            val top = Path().apply {
                moveTo(cx - u * 0.46f, cy - u * 0.40f); lineTo(cx, cy - u * 0.76f); lineTo(cx + u * 0.46f, cy - u * 0.40f); close()
            }
            drawPath(top, Color(0xFF3B82F6))
            drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.14f, cy - u * 0.88f), Size(u * 0.28f, u * 0.16f), CornerRadius(u * 0.05f))
        }
        // 124: Egg
        124 -> {
            drawOval(Brush.radialGradient(listOf(Color.White, Color(0xFFFEF3C7), Color(0xFFE5E7EB))), Offset(cx - u * 0.54f, cy - u * 0.74f), Size(u * 1.08f, u * 1.48f))
        }
        // 125: Rice
        125 -> {
            drawArc(Color.White, 180f, 180f, true, Offset(cx - u * 0.68f, cy - u * 0.54f), Size(u * 1.36f, u * 1.04f))
            drawArc(Color(0xFFEF4444), 0f, 180f, true, Offset(cx - u * 0.76f, cy - u * 0.58f), Size(u * 1.52f, u * 1.32f))
            drawRoundRect(Color(0xFFB91C1C), Offset(cx - u * 0.40f, cy + u * 0.68f), Size(u * 0.80f, u * 0.14f), CornerRadius(6f))
        }
        // 126: Pasta
        126 -> {
            drawOval(Color.White, Offset(cx - u * 0.88f, cy + u * 0.12f), Size(u * 1.76f, u * 0.58f))
            drawOval(Color(0xFFFDE047), Offset(cx - u * 0.66f, cy - u * 0.22f), Size(u * 1.32f, u * 0.65f))
            drawCircle(Color(0xFFEF4444), u * 0.16f, Offset(cx - u * 0.18f, cy - u * 0.04f))
            drawCircle(Color(0xFFEF4444), u * 0.14f, Offset(cx + u * 0.22f, cy + u * 0.04f))
            drawCircle(Color(0xFF78350F), u * 0.11f, Offset(cx, cy - u * 0.14f))
        }
        // 127: Pizza
        127 -> {
            val slice = Path().apply {
                moveTo(cx, cy + u * 0.82f)
                lineTo(cx - u * 0.74f, cy - u * 0.52f)
                lineTo(cx + u * 0.74f, cy - u * 0.52f)
                close()
            }
            drawPath(slice, Color(0xFFFACC15))
            drawLine(Color(0xFFD97706), Offset(cx - u * 0.74f, cy - u * 0.52f), Offset(cx + u * 0.74f, cy - u * 0.52f), u * 0.20f, StrokeCap.Round)
            drawCircle(Color(0xFFDC2626), u * 0.13f, Offset(cx - u * 0.22f, cy - u * 0.18f))
            drawCircle(Color(0xFFDC2626), u * 0.13f, Offset(cx + u * 0.22f, cy - u * 0.15f))
            drawCircle(Color(0xFFDC2626), u * 0.12f, Offset(cx, cy + u * 0.24f))
        }
        // 128: Sandwich
        128 -> {
            drawRoundRect(Color(0xFFFDE68A), Offset(cx - u * 0.76f, cy + u * 0.22f), Size(u * 1.52f, u * 0.28f), CornerRadius(u * 0.12f))
            drawRoundRect(Color(0xFF22C55E), Offset(cx - u * 0.80f, cy + u * 0.08f), Size(u * 1.60f, u * 0.16f), CornerRadius(u * 0.08f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.72f, cy - u * 0.06f), Size(u * 1.44f, u * 0.16f), CornerRadius(u * 0.08f))
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.74f, cy - u * 0.16f), Size(u * 1.48f, u * 0.12f), CornerRadius(4f))
            drawRoundRect(Color(0xFFF59E0B), Offset(cx - u * 0.76f, cy - u * 0.44f), Size(u * 1.52f, u * 0.30f), CornerRadius(u * 0.14f))
        }
        // 129: Soup
        129 -> {
            drawArc(Color(0xFF38BDF8), 0f, 180f, true, Offset(cx - u * 0.82f, cy - u * 0.36f), Size(u * 1.64f, u * 1.48f))
            drawOval(Color(0xFFFB923C), Offset(cx - u * 0.72f, cy - u * 0.16f), Size(u * 1.44f, u * 0.34f))
            drawLine(Color.White.copy(alpha = 0.7f), Offset(cx - u * 0.24f, cy - u * 0.38f), Offset(cx - u * 0.18f, cy - u * 0.74f), 6f, StrokeCap.Round)
            drawLine(Color.White.copy(alpha = 0.7f), Offset(cx + u * 0.18f, cy - u * 0.38f), Offset(cx + u * 0.24f, cy - u * 0.74f), 6f, StrokeCap.Round)
        }
        // 130: Salad
        130 -> {
            drawCircle(Color(0xFF22C55E), u * 0.32f, Offset(cx - u * 0.36f, cy - u * 0.14f))
            drawCircle(Color(0xFF4ADE80), u * 0.34f, Offset(cx + u * 0.34f, cy - u * 0.14f))
            drawCircle(Color(0xFF86EFAC), u * 0.38f, Offset(cx, cy - u * 0.26f))
            drawCircle(Color(0xFFEF4444), u * 0.14f, Offset(cx - u * 0.18f, cy - u * 0.22f))
            drawCircle(Color(0xFFEF4444), u * 0.14f, Offset(cx + u * 0.22f, cy - u * 0.18f))
            drawArc(Color(0xFF1E293B), 0f, 180f, true, Offset(cx - u * 0.82f, cy - u * 0.42f), Size(u * 1.64f, u * 1.42f))
        }
        // 131: Pancake
        131 -> {
            drawOval(Color(0xFFE2E8F0), Offset(cx - u * 0.90f, cy + u * 0.24f), Size(u * 1.80f, u * 0.48f))
            drawOval(Color(0xFFD97706), Offset(cx - u * 0.68f, cy + u * 0.12f), Size(u * 1.36f, u * 0.40f))
            drawOval(Color(0xFFF59E0B), Offset(cx - u * 0.66f, cy - u * 0.08f), Size(u * 1.32f, u * 0.38f))
            drawOval(Color(0xFFFBBF24), Offset(cx - u * 0.64f, cy - u * 0.28f), Size(u * 1.28f, u * 0.36f))
            drawRoundRect(Color(0xFFFEF08A), Offset(cx - u * 0.16f, cy - u * 0.34f), Size(u * 0.32f, u * 0.16f), CornerRadius(6f))
        }
        // 132: Yogurt
        132 -> {
            val cup = Path().apply {
                moveTo(cx - u * 0.52f, cy - u * 0.26f); lineTo(cx + u * 0.52f, cy - u * 0.26f)
                lineTo(cx + u * 0.38f, cy + u * 0.72f); lineTo(cx - u * 0.38f, cy + u * 0.72f); close()
            }
            drawPath(cup, Color(0xFFFDA4AF))
            drawOval(Color.White, Offset(cx - u * 0.52f, cy - u * 0.42f), Size(u * 1.04f, u * 0.34f))
            drawCircle(Color(0xFFEF4444), u * 0.14f, Offset(cx, cy - u * 0.28f))
        }
        // 133: Honey
        133 -> {
            drawRoundRect(Color(0xFFF59E0B), Offset(cx - u * 0.58f, cy - u * 0.35f), Size(u * 1.16f, u * 1.08f), CornerRadius(u * 0.34f))
            drawRoundRect(Color(0xFFFDE047), Offset(cx - u * 0.44f, cy - u * 0.14f), Size(u * 0.88f, u * 0.65f), CornerRadius(u * 0.22f))
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.40f, cy - u * 0.54f), Size(u * 0.80f, u * 0.22f), CornerRadius(8f))
        }
        // 134: Butter
        134 -> {
            drawOval(Color.White, Offset(cx - u * 0.90f, cy + u * 0.12f), Size(u * 1.80f, u * 0.54f))
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.54f, cy - u * 0.22f), Size(u * 1.08f, u * 0.52f), CornerRadius(12f))
            drawRoundRect(Color(0xFFFEF08A), Offset(cx - u * 0.48f, cy - u * 0.26f), Size(u * 0.96f, u * 0.22f), CornerRadius(8f))
        }
        // 135: Juice
        135 -> {
            drawRoundRect(Color(0xFFE0F2FE), Offset(cx - u * 0.42f, cy - u * 0.38f), Size(u * 0.84f, u * 1.12f), CornerRadius(16f))
            drawRoundRect(Color(0xFFF97316), Offset(cx - u * 0.36f, cy - u * 0.14f), Size(u * 0.72f, u * 0.82f), CornerRadius(12f))
            drawLine(Color(0xFF22C55E), Offset(cx + u * 0.14f, cy - u * 0.12f), Offset(cx + u * 0.34f, cy - u * 0.78f), u * 0.08f, StrokeCap.Round)
        }
        // 136: Water
        136 -> {
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx - u * 0.42f, cy - u * 0.38f), Size(u * 0.84f, u * 1.12f), CornerRadius(16f))
            drawRoundRect(Color(0xFF38BDF8), Offset(cx - u * 0.36f, cy - u * 0.08f), Size(u * 0.72f, u * 0.76f), CornerRadius(12f))
            drawCircle(Color.White.copy(alpha = 0.65f), u * 0.06f, Offset(cx - u * 0.12f, cy + u * 0.32f))
        }
        // 137: Ice Cream
        137 -> {
            val cone = Path().apply {
                moveTo(cx - u * 0.44f, cy + u * 0.02f); lineTo(cx + u * 0.44f, cy + u * 0.02f); lineTo(cx, cy + u * 0.92f); close()
            }
            drawPath(cone, Color(0xFFF59E0B))
            drawShadedCircle(Offset(cx - u * 0.26f, cy - u * 0.12f), u * 0.36f, Color(0xFFFDA4AF), Color(0xFFF43F5E), Color(0xFFBE123C))
            drawShadedCircle(Offset(cx + u * 0.26f, cy - u * 0.12f), u * 0.36f, Color(0xFFFEF9C3), Color(0xFFFDE047), Color(0xFFEAB308))
            drawShadedCircle(Offset(cx, cy - u * 0.46f), u * 0.38f, Color.White, Color(0xFFFEF3C7), Color(0xFFFDE68A))
        }
        // 138: Cookie
        138 -> {
            drawShadedCircle(Offset(cx, cy), u * 0.76f, Color(0xFFFDE68A), Color(0xFFD97706), Color(0xFF92400E))
            for (pt in listOf(-0.28f to -0.24f, 0.26f to -0.22f, -0.10f to 0.08f, 0.30f to 0.22f, -0.32f to 0.28f)) {
                drawCircle(Color(0xFF451A03), u * 0.09f, Offset(cx + pt.first * u, cy + pt.second * u))
            }
        }
        // 139: Muffin
        139 -> {
            val wrapper = Path().apply {
                moveTo(cx - u * 0.56f, cy + u * 0.06f); lineTo(cx + u * 0.56f, cy + u * 0.06f)
                lineTo(cx + u * 0.42f, cy + u * 0.76f); lineTo(cx - u * 0.42f, cy + u * 0.76f); close()
            }
            drawPath(wrapper, Color(0xFF3B82F6))
            drawArc(Color(0xFFD97706), 180f, 180f, true, Offset(cx - u * 0.66f, cy - u * 0.58f), Size(u * 1.32f, u * 1.28f))
            drawCircle(Color(0xFF451A03), u * 0.08f, Offset(cx - u * 0.24f, cy - u * 0.22f))
            drawCircle(Color(0xFF451A03), u * 0.08f, Offset(cx + u * 0.22f, cy - u * 0.24f))
        }
        // 140: Oatmeal
        140 -> {
            drawArc(Color(0xFF2563EB), 0f, 180f, true, Offset(cx - u * 0.80f, cy - u * 0.28f), Size(u * 1.60f, u * 1.34f))
            drawOval(Color(0xFFFEF3C7), Offset(cx - u * 0.70f, cy - u * 0.14f), Size(u * 1.40f, u * 0.38f))
            drawCircle(Color(0xFFEF4444), u * 0.09f, Offset(cx - u * 0.22f, cy - u * 0.02f))
            drawCircle(Color(0xFFEF4444), u * 0.09f, Offset(cx + u * 0.20f, cy - u * 0.02f))
            drawCircle(Color(0xFF2563EB), u * 0.08f, Offset(cx, cy + u * 0.04f))
        }

        // ==================== BODY PARTS (141-160) ====================
        // 141: Head
        141 -> drawCuteCharacterHead(cx, cy, u * 0.75f, skinColor = Color(0xFFFED7AA), hairColor = Color(0xFF78350F))
        // 142: Eye
        142 -> {
            drawOval(Color.White, Offset(cx - u * 0.88f, cy - u * 0.46f), Size(u * 1.76f, u * 0.92f))
            drawOval(Color(0xFF1E293B), Offset(cx - u * 0.88f, cy - u * 0.46f), Size(u * 1.76f, u * 0.92f), style = Stroke(8f))
            drawShadedCircle(Offset(cx, cy), u * 0.38f, Color(0xFF60A5FA), Color(0xFF2563EB), Color(0xFF1E3A8A))
            drawCircle(Color(0xFF0F172A), u * 0.18f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.08f, Offset(cx - u * 0.12f, cy - u * 0.12f))
        }
        // 143: Ear
        143 -> {
            drawOval(Color(0xFFFDBA74), Offset(cx - u * 0.44f, cy - u * 0.72f), Size(u * 0.88f, u * 1.44f))
            drawArc(Color(0xFF9A3412), -90f, 220f, false, Offset(cx - u * 0.24f, cy - u * 0.46f), Size(u * 0.48f, u * 0.88f), style = Stroke(10f, cap = StrokeCap.Round))
        }
        // 144: Nose
        144 -> {
            val nose = Path().apply {
                moveTo(cx, cy - u * 0.65f)
                cubicTo(cx - u * 0.15f, cy, cx - u * 0.46f, cy + u * 0.35f, cx - u * 0.28f, cy + u * 0.56f)
                quadraticTo(cx, cy + u * 0.68f, cx + u * 0.28f, cy + u * 0.56f)
                cubicTo(cx + u * 0.46f, cy + u * 0.35f, cx + u * 0.15f, cy, cx, cy - u * 0.65f)
                close()
            }
            drawPath(nose, Brush.verticalGradient(listOf(Color(0xFFFED7AA), Color(0xFFFDBA74), Color(0xFFFB923C))))
        }
        // 145: Mouth
        145 -> {
            drawOval(Color(0xFFEF4444), Offset(cx - u * 0.72f, cy - u * 0.36f), Size(u * 1.44f, u * 0.76f))
            drawArc(Color(0xFF7F1D1D), 0f, 180f, true, Offset(cx - u * 0.56f, cy - u * 0.10f), Size(u * 1.12f, u * 0.40f))
            drawRoundRect(Color.White, Offset(cx - u * 0.44f, cy - u * 0.08f), Size(u * 0.88f, u * 0.14f), CornerRadius(6f))
        }
        // 146: Tooth
        146 -> {
            val tooth = Path().apply {
                moveTo(cx - u * 0.54f, cy - u * 0.46f)
                quadraticTo(cx, cy - u * 0.72f, cx + u * 0.54f, cy - u * 0.46f)
                lineTo(cx + u * 0.40f, cy + u * 0.68f)
                lineTo(cx + u * 0.12f, cy + u * 0.22f)
                lineTo(cx - u * 0.12f, cy + u * 0.22f)
                lineTo(cx - u * 0.40f, cy + u * 0.68f)
                close()
            }
            drawPath(tooth, Brush.verticalGradient(listOf(Color.White, Color(0xFFE0F2FE))))
            drawPath(tooth, Color(0xFF93C5FD), style = Stroke(6f))
        }
        // 147: Tongue
        147 -> {
            drawRoundRect(Color(0xFF991B1B), Offset(cx - u * 0.68f, cy - u * 0.34f), Size(u * 1.36f, u * 0.42f), CornerRadius(u * 0.21f))
            drawRoundRect(Color(0xFFFB7185), Offset(cx - u * 0.38f, cy - u * 0.12f), Size(u * 0.76f, u * 0.82f), CornerRadius(u * 0.38f))
            drawLine(Color(0xFFE11D48), Offset(cx, cy - u * 0.04f), Offset(cx, cy + u * 0.44f), 6f, StrokeCap.Round)
        }
        // 148: Hand
        148 -> {
            drawRoundRect(Color(0xFFFDBA74), Offset(cx - u * 0.38f, cy - u * 0.08f), Size(u * 0.76f, u * 0.72f), CornerRadius(u * 0.24f))
            for (fx in listOf(-0.30f, -0.10f, 0.10f, 0.30f)) {
                drawRoundRect(Color(0xFFFDBA74), Offset(cx + fx * u - u * 0.08f, cy - u * 0.68f), Size(u * 0.16f, u * 0.68f), CornerRadius(u * 0.08f))
            }
            rotate(-35f, Offset(cx - u * 0.42f, cy + u * 0.22f)) {
                drawRoundRect(Color(0xFFFDBA74), Offset(cx - u * 0.50f, cy - u * 0.12f), Size(u * 0.18f, u * 0.50f), CornerRadius(u * 0.09f))
            }
        }
        // 149: Finger
        149 -> {
            drawRoundRect(Color(0xFFFED7AA), Offset(cx - u * 0.38f, cy + u * 0.06f), Size(u * 0.76f, u * 0.66f), CornerRadius(u * 0.24f))
            drawRoundRect(Color(0xFFFDBA74), Offset(cx - u * 0.14f, cy - u * 0.76f), Size(u * 0.28f, u * 0.96f), CornerRadius(u * 0.14f))
            drawRoundRect(Color(0xFFFECDD3), Offset(cx - u * 0.09f, cy - u * 0.72f), Size(u * 0.18f, u * 0.20f), CornerRadius(u * 0.06f))
        }
        // 150: Arm
        150 -> {
            drawLine(Color(0xFFFDBA74), Offset(cx - u * 0.65f, cy - u * 0.25f), Offset(cx + u * 0.10f, cy + u * 0.42f), u * 0.32f, StrokeCap.Round)
            drawLine(Color(0xFFFDBA74), Offset(cx + u * 0.10f, cy + u * 0.42f), Offset(cx + u * 0.58f, cy - u * 0.34f), u * 0.26f, StrokeCap.Round)
            drawCircle(Color(0xFFFDBA74), u * 0.20f, Offset(cx + u * 0.58f, cy - u * 0.42f))
        }
        // 151: Shoulder
        151 -> {
            drawRoundRect(Color(0xFF3B82F6), Offset(cx - u * 0.72f, cy - u * 0.10f), Size(u * 1.44f, u * 0.84f), CornerRadius(u * 0.42f))
            drawCuteCharacterHead(cx, cy - u * 0.38f, u * 0.34f, Color(0xFFFED7AA), Color(0xFF78350F))
            drawCircle(Color(0xFFF97316), u * 0.18f, Offset(cx - u * 0.52f, cy + u * 0.06f), style = Stroke(8f))
        }
        // 152: Elbow
        152 -> {
            drawLine(Color(0xFFFDBA74), Offset(cx - u * 0.55f, cy - u * 0.55f), Offset(cx - u * 0.15f, cy + u * 0.35f), u * 0.28f, StrokeCap.Round)
            drawLine(Color(0xFFFDBA74), Offset(cx - u * 0.15f, cy + u * 0.35f), Offset(cx + u * 0.65f, cy + u * 0.15f), u * 0.24f, StrokeCap.Round)
            drawCircle(Color(0xFFEF4444), u * 0.22f, Offset(cx - u * 0.15f, cy + u * 0.35f), style = Stroke(8f))
        }
        // 153: Leg
        153 -> {
            drawRoundRect(Color(0xFF3B82F6), Offset(cx - u * 0.26f, cy - u * 0.78f), Size(u * 0.52f, u * 0.42f), CornerRadius(12f))
            drawLine(Color(0xFFFDBA74), Offset(cx, cy - u * 0.38f), Offset(cx, cy + u * 0.58f), u * 0.30f, StrokeCap.Round)
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.14f, cy + u * 0.48f), Size(u * 0.56f, u * 0.26f), CornerRadius(u * 0.13f))
        }
        // 154: Knee
        154 -> {
            drawLine(Color(0xFFFDBA74), Offset(cx - u * 0.30f, cy - u * 0.65f), Offset(cx + u * 0.20f, cy), u * 0.28f, StrokeCap.Round)
            drawLine(Color(0xFFFDBA74), Offset(cx + u * 0.20f, cy), Offset(cx - u * 0.15f, cy + u * 0.72f), u * 0.24f, StrokeCap.Round)
            drawCircle(Color(0xFF2563EB), u * 0.20f, Offset(cx + u * 0.20f, cy), style = Stroke(8f))
        }
        // 155: Foot
        155 -> {
            drawRoundRect(Color(0xFFFDBA74), Offset(cx - u * 0.28f, cy - u * 0.58f), Size(u * 0.36f, u * 0.85f), CornerRadius(u * 0.16f))
            drawOval(Color(0xFFFDBA74), Offset(cx - u * 0.32f, cy + u * 0.10f), Size(u * 1.05f, u * 0.48f))
            for (i in 0..3) {
                drawCircle(Color(0xFFFDBA74), u * 0.08f, Offset(cx + u * 0.68f, cy + u * 0.20f + i * u * 0.07f))
            }
        }
        // 156: Toe
        156 -> {
            drawOval(Color(0xFFFED7AA), Offset(cx - u * 0.56f, cy - u * 0.10f), Size(u * 1.12f, u * 0.82f))
            drawCircle(Color(0xFFFDBA74), u * 0.18f, Offset(cx - u * 0.34f, cy - u * 0.24f))
            drawCircle(Color(0xFFEF4444), u * 0.24f, Offset(cx - u * 0.34f, cy - u * 0.24f), style = Stroke(7f))
            for (i in 1..4) {
                drawCircle(Color(0xFFFDBA74), u * 0.12f, Offset(cx - u * 0.30f + i * u * 0.20f, cy - u * 0.16f))
            }
        }
        // 157: Hair
        157 -> {
            drawShadedCircle(Offset(cx, cy + u * 0.12f), u * 0.62f, Color(0xFFFED7AA), Color(0xFFFDBA74), Color(0xFFFB923C))
            drawArc(Color(0xFF78350F), 165f, 210f, true, Offset(cx - u * 0.76f, cy - u * 0.68f), Size(u * 1.52f, u * 1.24f))
            drawCircle(Color(0xFF78350F), u * 0.28f, Offset(cx - u * 0.56f, cy - u * 0.28f))
            drawCircle(Color(0xFF78350F), u * 0.28f, Offset(cx + u * 0.56f, cy - u * 0.28f))
        }
        // 158: Neck
        158 -> {
            drawRoundRect(Color(0xFF22C55E), Offset(cx - u * 0.68f, cy + u * 0.28f), Size(u * 1.36f, u * 0.56f), CornerRadius(u * 0.28f))
            drawRoundRect(Color(0xFFFDBA74), Offset(cx - u * 0.22f, cy - u * 0.16f), Size(u * 0.44f, u * 0.54f), CornerRadius(12f))
            drawCircle(Color(0xFFEF4444), u * 0.26f, Offset(cx, cy + u * 0.10f), style = Stroke(8f))
            drawShadedCircle(Offset(cx, cy - u * 0.42f), u * 0.40f, Color(0xFFFED7AA), Color(0xFFFDBA74), Color(0xFFFB923C))
        }
        // 159: Back
        159 -> {
            drawRoundRect(Color(0xFF6366F1), Offset(cx - u * 0.56f, cy - u * 0.18f), Size(u * 1.12f, u * 0.92f), CornerRadius(u * 0.28f))
            drawCircle(Color(0xFF78350F), u * 0.36f, Offset(cx, cy - u * 0.48f))
        }
        // 160: Heart
        160 -> drawHeartPath(cx, cy, u * 1.50f, Color(0xFFEF4444))

        // ==================== CLOTHING & ACCESSORIES (161-180) ====================
        // 161: Shirt
        161 -> {
            val shirt = Path().apply {
                moveTo(cx - u * 0.32f, cy - u * 0.66f); lineTo(cx - u * 0.86f, cy - u * 0.32f)
                lineTo(cx - u * 0.66f, cy + u * 0.04f); lineTo(cx - u * 0.48f, cy - u * 0.06f)
                lineTo(cx - u * 0.48f, cy + u * 0.72f); lineTo(cx + u * 0.48f, cy + u * 0.72f)
                lineTo(cx + u * 0.48f, cy - u * 0.06f); lineTo(cx + u * 0.66f, cy + u * 0.04f)
                lineTo(cx + u * 0.86f, cy - u * 0.32f); lineTo(cx + u * 0.32f, cy - u * 0.66f)
                close()
            }
            drawPath(shirt, Brush.verticalGradient(listOf(Color(0xFF60A5FA), Color(0xFF2563EB))))
            drawCircle(Color.White, u * 0.20f, Offset(cx, cy - u * 0.68f))
        }
        // 162: Pants
        162 -> {
            val pants = Path().apply {
                moveTo(cx - u * 0.48f, cy - u * 0.72f); lineTo(cx + u * 0.48f, cy - u * 0.72f)
                lineTo(cx + u * 0.56f, cy + u * 0.78f); lineTo(cx + u * 0.14f, cy + u * 0.78f)
                lineTo(cx, cy - u * 0.10f); lineTo(cx - u * 0.14f, cy + u * 0.78f)
                lineTo(cx - u * 0.56f, cy + u * 0.78f); close()
            }
            drawPath(pants, Brush.verticalGradient(listOf(Color(0xFF3B82F6), Color(0xFF1D4ED8))))
        }
        // 163: Dress
        163 -> {
            val dress = Path().apply {
                moveTo(cx - u * 0.30f, cy - u * 0.72f); lineTo(cx + u * 0.30f, cy - u * 0.72f)
                lineTo(cx + u * 0.24f, cy - u * 0.18f); lineTo(cx + u * 0.72f, cy + u * 0.78f)
                lineTo(cx - u * 0.72f, cy + u * 0.78f); lineTo(cx - u * 0.24f, cy - u * 0.18f)
                close()
            }
            drawPath(dress, Brush.verticalGradient(listOf(Color(0xFFF472B6), Color(0xFFDB2777))))
        }
        // 164: Skirt
        164 -> {
            val skirt = Path().apply {
                moveTo(cx - u * 0.42f, cy - u * 0.46f); lineTo(cx + u * 0.42f, cy - u * 0.46f)
                lineTo(cx + u * 0.76f, cy + u * 0.56f); lineTo(cx - u * 0.76f, cy + u * 0.56f); close()
            }
            drawPath(skirt, Brush.verticalGradient(listOf(Color(0xFFA855F7), Color(0xFF7E22CE))))
        }
        // 165: Jacket
        165 -> {
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.78f, cy - u * 0.48f), Size(u * 1.56f, u * 0.48f), CornerRadius(u * 0.20f))
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.50f, cy - u * 0.62f), Size(u * 1.00f, u * 1.32f), CornerRadius(u * 0.18f))
            drawLine(Color(0xFFFACC15), Offset(cx, cy - u * 0.58f), Offset(cx, cy + u * 0.68f), 8f)
        }
        // 166: Sweater
        166 -> {
            drawRoundRect(Color(0xFF10B981), Offset(cx - u * 0.80f, cy - u * 0.46f), Size(u * 1.60f, u * 0.48f), CornerRadius(u * 0.20f))
            drawRoundRect(Color(0xFF059669), Offset(cx - u * 0.48f, cy - u * 0.62f), Size(u * 0.96f, u * 1.30f), CornerRadius(u * 0.16f))
            drawRoundRect(Color(0xFFFEF08A), Offset(cx - u * 0.48f, cy - u * 0.08f), Size(u * 0.96f, u * 0.22f), CornerRadius(4f))
        }
        // 167: Coat
        167 -> {
            drawRoundRect(Color(0xFFB45309), Offset(cx - u * 0.78f, cy - u * 0.48f), Size(u * 1.56f, u * 0.52f), CornerRadius(u * 0.20f))
            drawRoundRect(Color(0xFF92400E), Offset(cx - u * 0.52f, cy - u * 0.68f), Size(u * 1.04f, u * 1.52f), CornerRadius(u * 0.18f))
            drawCircle(Color(0xFFFDE68A), u * 0.06f, Offset(cx - u * 0.14f, cy - u * 0.10f))
            drawCircle(Color(0xFFFDE68A), u * 0.06f, Offset(cx - u * 0.14f, cy + u * 0.22f))
        }
        // 168: Socks
        168 -> {
            for (sx in listOf(-0.28f, 0.28f)) {
                drawRoundRect(Color(0xFFF43F5E), Offset(cx + sx * u - u * 0.16f, cy - u * 0.65f), Size(u * 0.32f, u * 1.05f), CornerRadius(u * 0.12f))
                drawRoundRect(Color(0xFFFB7185), Offset(cx + sx * u - u * 0.16f, cy + u * 0.24f), Size(u * 0.52f, u * 0.30f), CornerRadius(u * 0.15f))
                drawRoundRect(Color.White, Offset(cx + sx * u - u * 0.16f, cy - u * 0.45f), Size(u * 0.32f, u * 0.12f), CornerRadius(2f))
            }
        }
        // 169: Shoes
        169 -> {
            drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.62f, cy - u * 0.18f), Size(u * 1.24f, u * 0.58f), CornerRadius(u * 0.24f))
            drawRoundRect(Color.White, Offset(cx - u * 0.66f, cy + u * 0.28f), Size(u * 1.32f, u * 0.18f), CornerRadius(u * 0.08f))
            drawLine(Color.White, Offset(cx - u * 0.04f, cy - u * 0.12f), Offset(cx + u * 0.22f, cy - u * 0.04f), 6f, StrokeCap.Round)
        }
        // 170: Boots
        170 -> {
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.36f, cy - u * 0.72f), Size(u * 0.58f, u * 1.20f), CornerRadius(u * 0.16f))
            drawRoundRect(Color(0xFFEAB308), Offset(cx - u * 0.36f, cy + u * 0.22f), Size(u * 0.96f, u * 0.40f), CornerRadius(u * 0.20f))
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.38f, cy + u * 0.56f), Size(u * 1.00f, u * 0.14f), CornerRadius(6f))
        }
        // 171: Hat
        171 -> {
            drawOval(Color(0xFFFBBF24), Offset(cx - u * 0.92f, cy + u * 0.06f), Size(u * 1.84f, u * 0.48f))
            drawArc(Color(0xFFF59E0B), 180f, 180f, true, Offset(cx - u * 0.54f, cy - u * 0.58f), Size(u * 1.08f, u * 1.36f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.54f, cy - u * 0.02f), Size(u * 1.08f, u * 0.16f), CornerRadius(6f))
        }
        // 172: Cap
        172 -> {
            drawArc(Color(0xFF2563EB), 180f, 180f, true, Offset(cx - u * 0.62f, cy - u * 0.46f), Size(u * 1.24f, u * 1.12f))
            drawOval(Color(0xFF1D4ED8), Offset(cx - u * 0.12f, cy + u * 0.02f), Size(u * 1.04f, u * 0.30f))
        }
        // 173: Gloves
        173 -> {
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.42f, cy - u * 0.40f), Size(u * 0.84f, u * 0.96f), CornerRadius(u * 0.42f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx + u * 0.28f, cy - u * 0.08f), Size(u * 0.34f, u * 0.26f), CornerRadius(u * 0.13f))
            drawRoundRect(Color.White, Offset(cx - u * 0.46f, cy + u * 0.38f), Size(u * 0.92f, u * 0.24f), CornerRadius(12f))
        }
        // 174: Scarf
        174 -> {
            drawRoundRect(Color(0xFFEC4899), Offset(cx - u * 0.64f, cy - u * 0.46f), Size(u * 1.28f, u * 0.38f), CornerRadius(u * 0.18f))
            drawRoundRect(Color(0xFFDB2777), Offset(cx - u * 0.18f, cy - u * 0.20f), Size(u * 0.36f, u * 0.96f), CornerRadius(12f))
        }
        // 175: Belt
        175 -> {
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.88f, cy - u * 0.16f), Size(u * 1.76f, u * 0.32f), CornerRadius(12f))
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.22f, cy - u * 0.24f), Size(u * 0.44f, u * 0.48f), CornerRadius(10f), style = Stroke(12f))
        }
        // 176: Glasses
        176 -> {
            drawCircle(Color(0xFFBAE6FD).copy(alpha = 0.7f), u * 0.34f, Offset(cx - u * 0.44f, cy))
            drawCircle(Color(0xFFBAE6FD).copy(alpha = 0.7f), u * 0.34f, Offset(cx + u * 0.44f, cy))
            drawCircle(Color(0xFF1E293B), u * 0.34f, Offset(cx - u * 0.44f, cy), style = Stroke(12f))
            drawCircle(Color(0xFF1E293B), u * 0.34f, Offset(cx + u * 0.44f, cy), style = Stroke(12f))
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.10f, cy), Offset(cx + u * 0.10f, cy), 12f)
        }
        // 177: Watch
        177 -> {
            drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.24f, cy - u * 0.88f), Size(u * 0.48f, u * 1.76f), CornerRadius(16f))
            drawCircle(Color(0xFFE2E8F0), u * 0.46f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.38f, Offset(cx, cy))
            drawLine(Color(0xFF1E293B), Offset(cx, cy), Offset(cx, cy - u * 0.24f), 6f, StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx, cy), Offset(cx + u * 0.20f, cy), 5f, StrokeCap.Round)
        }
        // 178: Umbrella
        178 -> {
            drawLine(Color(0xFF78350F), Offset(cx, cy - u * 0.70f), Offset(cx, cy + u * 0.65f), u * 0.08f, StrokeCap.Round)
            drawArc(Color(0xFF78350F), 0f, 180f, false, Offset(cx - u * 0.26f, cy + u * 0.46f), Size(u * 0.26f, u * 0.28f), style = Stroke(u * 0.08f, cap = StrokeCap.Round))
            drawArc(Color(0xFF0EA5E9), 180f, 180f, true, Offset(cx - u * 0.86f, cy - u * 0.66f), Size(u * 1.72f, u * 1.32f))
        }
        // 179: Backpack
        179 -> {
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.58f, cy - u * 0.56f), Size(u * 1.16f, u * 1.34f), CornerRadius(u * 0.34f))
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.44f, cy + u * 0.10f), Size(u * 0.88f, u * 0.54f), CornerRadius(u * 0.18f))
            drawArc(Color(0xFF7F1D1D), 180f, 180f, false, Offset(cx - u * 0.22f, cy - u * 0.80f), Size(u * 0.44f, u * 0.40f), style = Stroke(12f, cap = StrokeCap.Round))
        }
        // 180: Pajamas
        180 -> {
            drawRoundRect(Color(0xFF818CF8), Offset(cx - u * 0.46f, cy - u * 0.66f), Size(u * 0.92f, u * 0.68f), CornerRadius(u * 0.16f))
            drawRoundRect(Color(0xFF6366F1), Offset(cx - u * 0.42f, cy + u * 0.06f), Size(u * 0.36f, u * 0.72f), CornerRadius(12f))
            drawRoundRect(Color(0xFF6366F1), Offset(cx + u * 0.06f, cy + u * 0.06f), Size(u * 0.36f, u * 0.72f), CornerRadius(12f))
            drawFivePointStar(cx, cy - u * 0.32f, u * 0.16f, u * 0.07f, Color(0xFFFEF08A))
        }

        // ==================== FAMILY & PEOPLE (181-200) ====================
        181 -> drawPersonPortrait(cx, cy, u, skin = Color(0xFFFED7AA), hair = Color(0xFF78350F), shirt = Color(0xFFEC4899), longHair = true)
        182 -> drawPersonPortrait(cx, cy, u, skin = Color(0xFFFED7AA), hair = Color(0xFF451A03), shirt = Color(0xFF2563EB), hasBeard = true)
        183 -> drawPersonPortrait(cx, cy, u * 0.90f, skin = Color(0xFFFDE68A), hair = Color(0xFFB45309), shirt = Color(0xFFA855F7), longHair = true)
        184 -> drawPersonPortrait(cx, cy, u * 0.90f, skin = Color(0xFFFDE68A), hair = Color(0xFF78350F), shirt = Color(0xFF10B981))
        185 -> drawPersonPortrait(cx, cy, u, skin = Color(0xFFFED7AA), hair = Color(0xFFE2E8F0), shirt = Color(0xFF8B5CF6), longHair = true, glasses = true)
        186 -> drawPersonPortrait(cx, cy, u, skin = Color(0xFFFED7AA), hair = Color(0xFFCBD5E1), shirt = Color(0xFF0284C7), glasses = true, hasBeard = true)
        187 -> {
            drawShadedCircle(Offset(cx, cy + u * 0.05f), u * 0.56f, Color(0xFFFEF3C7), Color(0xFFFED7AA), Color(0xFFFDBA74))
            drawCircle(Color(0xFF92400E), u * 0.12f, Offset(cx, cy - u * 0.54f))
            drawCuteEye(cx - u * 0.20f, cy - u * 0.04f, u * 0.08f)
            drawCuteEye(cx + u * 0.20f, cy - u * 0.04f, u * 0.08f)
            drawCircle(Color(0xFF38BDF8), u * 0.14f, Offset(cx, cy + u * 0.24f))
        }
        188 -> drawPersonPortrait(cx, cy, u, skin = Color(0xFFFDBA74), hair = Color(0xFF9A3412), shirt = Color(0xFF14B8A6), longHair = true)
        189 -> drawPersonPortrait(cx, cy, u, skin = Color(0xFFFDBA74), hair = Color(0xFF1E293B), shirt = Color(0xFFF97316))
        190 -> drawPersonPortrait(cx, cy, u * 0.92f, skin = Color(0xFFFED7AA), hair = Color(0xFFD97706), shirt = Color(0xFF0EA5E9))
        191 -> {
            drawPersonPortrait(cx - u * 0.42f, cy + u * 0.06f, u * 0.65f, Color(0xFFFED7AA), Color(0xFF78350F), Color(0xFF3B82F6))
            drawPersonPortrait(cx + u * 0.42f, cy + u * 0.06f, u * 0.65f, Color(0xFFFDBA74), Color(0xFF1E293B), Color(0xFFEF4444), longHair = true)
        }
        192 -> drawPersonPortrait(cx, cy, u, skin = Color(0xFFFED7AA), hair = Color(0xFF78350F), shirt = Color(0xFF059669), longHair = true, glasses = true)
        193 -> drawPersonPortrait(cx, cy, u, skin = Color(0xFFFED7AA), hair = Color(0xFFD97706), shirt = Color(0xFFF59E0B))
        194 -> drawPersonPortrait(cx, cy, u * 0.88f, skin = Color(0xFFFED7AA), hair = Color(0xFF451A03), shirt = Color(0xFF0284C7))
        195 -> drawPersonPortrait(cx, cy, u * 0.88f, skin = Color(0xFFFED7AA), hair = Color(0xFF78350F), shirt = Color(0xFFF43F5E), longHair = true)
        196 -> drawPersonPortrait(cx, cy, u * 0.84f, skin = Color(0xFFFED7AA), hair = Color(0xFF92400E), shirt = Color(0xFF22C55E))
        197 -> {
            drawPersonPortrait(cx - u * 0.40f, cy + u * 0.06f, u * 0.64f, Color(0xFFFED7AA), Color(0xFF92400E), Color(0xFF8B5CF6))
            drawPersonPortrait(cx + u * 0.40f, cy + u * 0.06f, u * 0.64f, Color(0xFFFED7AA), Color(0xFF92400E), Color(0xFF8B5CF6))
        }
        198 -> {
            drawPersonPortrait(cx - u * 0.46f, cy, u * 0.62f, Color(0xFFFED7AA), Color(0xFF451A03), Color(0xFF2563EB))
            drawPersonPortrait(cx + u * 0.46f, cy, u * 0.62f, Color(0xFFFED7AA), Color(0xFF78350F), Color(0xFFEC4899), longHair = true)
            drawPersonPortrait(cx, cy + u * 0.24f, u * 0.48f, Color(0xFFFED7AA), Color(0xFF92400E), Color(0xFF22C55E))
        }
        199 -> drawPersonPortrait(cx, cy + u * 0.06f, u * 0.76f, Color(0xFFFED7AA), Color(0xFFD97706), Color(0xFFFACC15))
        200 -> drawPersonPortrait(cx, cy, u, skin = Color(0xFFFED7AA), hair = Color(0xFF1E293B), shirt = Color(0xFF6366F1))
        else -> drawShadedCircle(Offset(cx, cy), u * 0.6f, Color.White, Color(0xFFCBD5E1), Color(0xFF94A3B8))
    }
}

fun DrawScope.drawCuteCharacterHead(
    cx: Float,
    cy: Float,
    r: Float,
    skinColor: Color,
    hairColor: Color
) {
    drawShadedCircle(Offset(cx, cy), r, Color(0xFFFFF7ED), skinColor, Color(0xFFFDBA74))
    drawArc(hairColor, 180f, 180f, true, Offset(cx - r * 1.02f, cy - r * 1.05f), Size(r * 2.04f, r * 1.15f))
    drawCuteEye(cx - r * 0.34f, cy - r * 0.05f, r * 0.12f)
    drawCuteEye(cx + r * 0.34f, cy - r * 0.05f, r * 0.12f)
    drawArc(Color(0xFF9A3412), 15f, 150f, false, Offset(cx - r * 0.30f, cy + r * 0.14f), Size(r * 0.60f, r * 0.34f), style = Stroke(6f, cap = StrokeCap.Round))
}

fun DrawScope.drawPersonPortrait(
    cx: Float,
    cy: Float,
    u: Float,
    skin: Color,
    hair: Color,
    shirt: Color,
    longHair: Boolean = false,
    glasses: Boolean = false,
    hasBeard: Boolean = false
) {
    if (longHair) {
        drawRoundRect(hair, Offset(cx - u * 0.56f, cy - u * 0.58f), Size(u * 1.12f, u * 0.96f), CornerRadius(u * 0.48f))
    }
    drawRoundRect(shirt, Offset(cx - u * 0.56f, cy + u * 0.24f), Size(u * 1.12f, u * 0.56f), CornerRadius(u * 0.28f))
    drawCuteCharacterHead(cx, cy - u * 0.18f, u * 0.48f, skin, hair)
    if (glasses) {
        drawCircle(Color(0xFF1E293B), u * 0.13f, Offset(cx - u * 0.16f, cy - u * 0.20f), style = Stroke(4f))
        drawCircle(Color(0xFF1E293B), u * 0.13f, Offset(cx + u * 0.16f, cy - u * 0.20f), style = Stroke(4f))
    }
    if (hasBeard) {
        drawArc(hair, 10f, 160f, true, Offset(cx - u * 0.36f, cy - u * 0.16f), Size(u * 0.72f, u * 0.48f))
    }
}
