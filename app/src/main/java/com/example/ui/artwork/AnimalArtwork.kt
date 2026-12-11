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

fun DrawScope.drawAnimalArtwork(word: WordItem) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.52f
    val u = minOf(w, h) * 0.36f

    when (word.categoryId) {
        "wild_animals" -> drawBackdrop(if (word.id in listOf(8, 9, 10, 11, 15, 20)) BackdropType.SKY_MEADOW else BackdropType.SAVANNA)
        "farm_animals", "pets" -> drawBackdrop(BackdropType.FARM)
        "ocean_life" -> drawBackdrop(if (word.id == 51 || word.id == 54) BackdropType.SNOW else BackdropType.OCEAN)
        else -> drawBackdrop(BackdropType.SKY_MEADOW)
    }

    if (word.categoryId != "ocean_life") {
        drawGroundShadow(cx, cy + u * 1.05f, u * 0.9f, u * 0.16f)
    }

    when (word.id) {
        // 1: Lion
        1 -> {
            for (i in 0 until 12) {
                val a = (i * 30.0) * PI / 180.0
                drawShadedCircle(
                    Offset(cx + (u * 0.72f * cos(a)).toFloat(), cy + (u * 0.72f * sin(a)).toFloat()),
                    u * 0.34f, Color(0xFFD97706), Color(0xFFB45309), Color(0xFF78350F)
                )
            }
            drawAnimalFaceBase(cx, cy, u * 0.78f, Color(0xFFFDE68A), Color(0xFFF59E0B), Color(0xFFD97706), earRound = true)
            drawCatMuzzle(cx, cy + u * 0.20f, u * 0.32f, Color(0xFFFFFBEB), Color(0xFF78350F))
        }
        // 2: Elephant
        2 -> {
            // Big ears
            drawOval(Color(0xFF94A3B8), Offset(cx - u * 1.25f, cy - u * 0.65f), Size(u * 0.85f, u * 1.15f))
            drawOval(Color(0xFFCBD5E1), Offset(cx - u * 1.12f, cy - u * 0.45f), Size(u * 0.55f, u * 0.80f))
            drawOval(Color(0xFF94A3B8), Offset(cx + u * 0.40f, cy - u * 0.65f), Size(u * 0.85f, u * 1.15f))
            drawOval(Color(0xFFCBD5E1), Offset(cx + u * 0.57f, cy - u * 0.45f), Size(u * 0.55f, u * 0.80f))
            drawShadedCircle(Offset(cx, cy - u * 0.05f), u * 0.78f, Color(0xFFCBD5E1), Color(0xFF94A3B8), Color(0xFF64748B))
            // Tusks
            val leftTusk = Path().apply { moveTo(cx - u * 0.3f, cy + u * 0.25f); quadraticTo(cx - u * 0.55f, cy + u * 0.55f, cx - u * 0.42f, cy + u * 0.68f) }
            val rightTusk = Path().apply { moveTo(cx + u * 0.3f, cy + u * 0.25f); quadraticTo(cx + u * 0.55f, cy + u * 0.55f, cx + u * 0.42f, cy + u * 0.68f) }
            drawPath(leftTusk, Color(0xFFFFFBEB), style = Stroke(width = u * 0.12f, cap = StrokeCap.Round))
            drawPath(rightTusk, Color(0xFFFFFBEB), style = Stroke(width = u * 0.12f, cap = StrokeCap.Round))
            // Trunk
            val trunk = Path().apply {
                moveTo(cx, cy + u * 0.08f)
                cubicTo(cx, cy + u * 0.65f, cx + u * 0.35f, cy + u * 0.85f, cx + u * 0.48f, cy + u * 0.58f)
            }
            drawPath(trunk, Color(0xFF94A3B8), style = Stroke(width = u * 0.24f, cap = StrokeCap.Round))
            drawCuteEye(cx - u * 0.28f, cy - u * 0.15f, u * 0.10f)
            drawCuteEye(cx + u * 0.28f, cy - u * 0.15f, u * 0.10f)
        }
        // 3: Giraffe
        3 -> {
            // Long spotted neck + head
            drawRoundRect(Color(0xFFFBBF24), Offset(cx - u * 0.26f, cy - u * 0.1f), Size(u * 0.52f, u * 1.1f), CornerRadius(u * 0.2f))
            drawCircle(Color(0xFFB45309), u * 0.11f, Offset(cx - u * 0.08f, cy + u * 0.35f))
            drawCircle(Color(0xFFB45309), u * 0.09f, Offset(cx + u * 0.10f, cy + u * 0.65f))
            // Ossicones (horns)
            drawLine(Color(0xFF92400E), Offset(cx - u * 0.18f, cy - u * 0.5f), Offset(cx - u * 0.25f, cy - u * 0.82f), u * 0.08f, StrokeCap.Round)
            drawLine(Color(0xFF92400E), Offset(cx + u * 0.18f, cy - u * 0.5f), Offset(cx + u * 0.25f, cy - u * 0.82f), u * 0.08f, StrokeCap.Round)
            drawCircle(Color(0xFF78350F), u * 0.09f, Offset(cx - u * 0.25f, cy - u * 0.84f))
            drawCircle(Color(0xFF78350F), u * 0.09f, Offset(cx + u * 0.25f, cy - u * 0.84f))
            // Ears
            drawOval(Color(0xFFF59E0B), Offset(cx - u * 0.68f, cy - u * 0.55f), Size(u * 0.38f, u * 0.22f))
            drawOval(Color(0xFFF59E0B), Offset(cx + u * 0.30f, cy - u * 0.55f), Size(u * 0.38f, u * 0.22f))
            drawShadedCircle(Offset(cx, cy - u * 0.28f), u * 0.45f, Color(0xFFFDE68A), Color(0xFFFBBF24), Color(0xFFD97706))
            drawOval(Color(0xFFFEF3C7), Offset(cx - u * 0.30f, cy - u * 0.18f), Size(u * 0.60f, u * 0.34f))
            drawCircle(Color(0xFF78350F), u * 0.05f, Offset(cx - u * 0.12f, cy - u * 0.02f))
            drawCircle(Color(0xFF78350F), u * 0.05f, Offset(cx + u * 0.12f, cy - u * 0.02f))
            drawCuteEye(cx - u * 0.20f, cy - u * 0.36f, u * 0.08f)
            drawCuteEye(cx + u * 0.20f, cy - u * 0.36f, u * 0.08f)
        }
        // 4: Tiger
        4 -> {
            drawAnimalFaceBase(cx, cy, u * 0.82f, Color(0xFFFB923C), Color(0xFFF97316), Color(0xFFC2410C), earRound = true)
            // Black stripes
            for (s in listOf(-1f, 1f)) {
                drawLine(Color(0xFF1E293B), Offset(cx + s * u * 0.72f, cy - u * 0.05f), Offset(cx + s * u * 0.44f, cy - u * 0.10f), u * 0.07f, StrokeCap.Round)
                drawLine(Color(0xFF1E293B), Offset(cx + s * u * 0.70f, cy + u * 0.15f), Offset(cx + s * u * 0.44f, cy + u * 0.10f), u * 0.07f, StrokeCap.Round)
            }
            drawLine(Color(0xFF1E293B), Offset(cx, cy - u * 0.72f), Offset(cx, cy - u * 0.42f), u * 0.08f, StrokeCap.Round)
            drawCatMuzzle(cx, cy + u * 0.18f, u * 0.34f, Color.White, Color(0xFF1E293B))
        }
        // 5: Zebra
        5 -> {
            drawOval(Color.White, Offset(cx - u * 0.48f, cy - u * 0.65f), Size(u * 0.96f, u * 1.32f))
            // Stripes
            for (i in -2..2) {
                drawLine(Color(0xFF1E293B), Offset(cx - u * 0.42f, cy + i * u * 0.2f), Offset(cx - u * 0.12f, cy + i * u * 0.2f + u * 0.06f), u * 0.07f, StrokeCap.Round)
                drawLine(Color(0xFF1E293B), Offset(cx + u * 0.42f, cy + i * u * 0.2f), Offset(cx + u * 0.12f, cy + i * u * 0.2f + u * 0.06f), u * 0.07f, StrokeCap.Round)
            }
            // Ears
            drawOval(Color(0xFF1E293B), Offset(cx - u * 0.42f, cy - u * 0.92f), Size(u * 0.22f, u * 0.42f))
            drawOval(Color(0xFF1E293B), Offset(cx + u * 0.20f, cy - u * 0.92f), Size(u * 0.22f, u * 0.42f))
            // Snout
            drawOval(Color(0xFF475569), Offset(cx - u * 0.32f, cy + u * 0.18f), Size(u * 0.64f, u * 0.42f))
            drawCircle(Color(0xFF0F172A), u * 0.05f, Offset(cx - u * 0.12f, cy + u * 0.34f))
            drawCircle(Color(0xFF0F172A), u * 0.05f, Offset(cx + u * 0.12f, cy + u * 0.34f))
            drawCuteEye(cx - u * 0.22f, cy - u * 0.20f, u * 0.09f)
            drawCuteEye(cx + u * 0.22f, cy - u * 0.20f, u * 0.09f)
        }
        // 6: Monkey
        6 -> {
            drawCircle(Color(0xFF92400E), u * 0.28f, Offset(cx - u * 0.78f, cy - u * 0.05f))
            drawCircle(Color(0xFFFDE68A), u * 0.18f, Offset(cx - u * 0.78f, cy - u * 0.05f))
            drawCircle(Color(0xFF92400E), u * 0.28f, Offset(cx + u * 0.78f, cy - u * 0.05f))
            drawCircle(Color(0xFFFDE68A), u * 0.18f, Offset(cx + u * 0.78f, cy - u * 0.05f))
            drawShadedCircle(Offset(cx, cy), u * 0.78f, Color(0xFFB45309), Color(0xFF92400E), Color(0xFF78350F))
            drawCircle(Color(0xFFFDE68A), u * 0.38f, Offset(cx - u * 0.22f, cy - u * 0.14f))
            drawCircle(Color(0xFFFDE68A), u * 0.38f, Offset(cx + u * 0.22f, cy - u * 0.14f))
            drawOval(Color(0xFFFDE68A), Offset(cx - u * 0.56f, cy - u * 0.02f), Size(u * 1.12f, u * 0.72f))
            drawCuteEye(cx - u * 0.22f, cy - u * 0.16f, u * 0.10f)
            drawCuteEye(cx + u * 0.22f, cy - u * 0.16f, u * 0.10f)
            drawArc(Color(0xFF78350F), 20f, 140f, false, Offset(cx - u * 0.28f, cy + u * 0.12f), Size(u * 0.56f, u * 0.32f), style = Stroke(u * 0.06f, cap = StrokeCap.Round))
        }
        // 7: Kangaroo
        7 -> {
            drawOval(Color(0xFFD97706), Offset(cx - u * 0.45f, cy - u * 0.15f), Size(u * 0.90f, u * 1.1f))
            drawOval(Color(0xFFFEF3C7), Offset(cx - u * 0.30f, cy + u * 0.15f), Size(u * 0.60f, u * 0.68f))
            // Ears
            rotate(-15f, Offset(cx - u * 0.2f, cy - u * 0.6f)) { drawOval(Color(0xFFD97706), Offset(cx - u * 0.32f, cy - u * 1.05f), Size(u * 0.22f, u * 0.52f)) }
            rotate(15f, Offset(cx + u * 0.2f, cy - u * 0.6f)) { drawOval(Color(0xFFD97706), Offset(cx + u * 0.10f, cy - u * 1.05f), Size(u * 0.22f, u * 0.52f)) }
            drawShadedCircle(Offset(cx, cy - u * 0.32f), u * 0.44f, Color(0xFFFBBF24), Color(0xFFD97706), Color(0xFFB45309))
            drawCuteEye(cx - u * 0.16f, cy - u * 0.40f, u * 0.08f)
            drawCuteEye(cx + u * 0.16f, cy - u * 0.40f, u * 0.08f)
            // Joey peeking out of pouch
            drawCircle(Color(0xFFF59E0B), u * 0.20f, Offset(cx, cy + u * 0.22f))
            drawCuteEye(cx - u * 0.08f, cy + u * 0.20f, u * 0.04f)
            drawCuteEye(cx + u * 0.08f, cy + u * 0.20f, u * 0.04f)
        }
        // 8: Panda
        8 -> {
            drawCircle(Color(0xFF1E293B), u * 0.26f, Offset(cx - u * 0.62f, cy - u * 0.62f))
            drawCircle(Color(0xFF1E293B), u * 0.26f, Offset(cx + u * 0.62f, cy - u * 0.62f))
            drawShadedCircle(Offset(cx, cy), u * 0.78f, Color.White, Color(0xFFF8FAFC), Color(0xFFE2E8F0))
            rotate(-25f, Offset(cx - u * 0.30f, cy - u * 0.10f)) { drawOval(Color(0xFF1E293B), Offset(cx - u * 0.52f, cy - u * 0.28f), Size(u * 0.44f, u * 0.34f)) }
            rotate(25f, Offset(cx + u * 0.30f, cy - u * 0.10f)) { drawOval(Color(0xFF1E293B), Offset(cx + u * 0.08f, cy - u * 0.28f), Size(u * 0.44f, u * 0.34f)) }
            drawCuteEye(cx - u * 0.28f, cy - u * 0.12f, u * 0.09f)
            drawCuteEye(cx + u * 0.28f, cy - u * 0.12f, u * 0.09f)
            drawOval(Color(0xFF1E293B), Offset(cx - u * 0.12f, cy + u * 0.08f), Size(u * 0.24f, u * 0.16f))
            drawArc(Color(0xFF1E293B), 20f, 140f, false, Offset(cx - u * 0.18f, cy + u * 0.20f), Size(u * 0.36f, u * 0.20f), style = Stroke(u * 0.05f, cap = StrokeCap.Round))
        }
        // 9: Bear
        9 -> {
            drawAnimalFaceBase(cx, cy, u * 0.80f, Color(0xFFB45309), Color(0xFF92400E), Color(0xFF78350F), earRound = true)
            drawCatMuzzle(cx, cy + u * 0.18f, u * 0.34f, Color(0xFFFDE68A), Color(0xFF451A03))
        }
        // 10: Wolf
        10 -> {
            drawAnimalFaceBase(cx, cy, u * 0.78f, Color(0xFFCBD5E1), Color(0xFF94A3B8), Color(0xFF475569), earRound = false)
            drawOval(Color.White, Offset(cx - u * 0.45f, cy - u * 0.05f), Size(u * 0.90f, u * 0.76f))
            drawCatMuzzle(cx, cy + u * 0.22f, u * 0.30f, Color(0xFFF8FAFC), Color(0xFF1E293B))
        }
        // 11: Fox
        11 -> {
            drawAnimalFaceBase(cx, cy, u * 0.78f, Color(0xFFFB923C), Color(0xFFEA580C), Color(0xFFC2410C), earRound = false)
            val cheekL = Path().apply { moveTo(cx - u * 0.76f, cy + u * 0.05f); quadraticTo(cx - u * 0.35f, cy + u * 0.78f, cx, cy + u * 0.65f); lineTo(cx, cy + u * 0.15f); close() }
            val cheekR = Path().apply { moveTo(cx + u * 0.76f, cy + u * 0.05f); quadraticTo(cx + u * 0.35f, cy + u * 0.78f, cx, cy + u * 0.65f); lineTo(cx, cy + u * 0.15f); close() }
            drawPath(cheekL, Color.White)
            drawPath(cheekR, Color.White)
            drawCircle(Color(0xFF0F172A), u * 0.10f, Offset(cx, cy + u * 0.34f))
        }
        // 12: Hippo
        12 -> {
            drawCircle(Color(0xFF94A3B8), u * 0.18f, Offset(cx - u * 0.55f, cy - u * 0.58f))
            drawCircle(Color(0xFF94A3B8), u * 0.18f, Offset(cx + u * 0.55f, cy - u * 0.58f))
            drawShadedCircle(Offset(cx, cy - u * 0.10f), u * 0.68f, Color(0xFFA78BFA), Color(0xFF8B5CF6), Color(0xFF6D28D9))
            drawOval(Color(0xFFC4B5FD), Offset(cx - u * 0.72f, cy + u * 0.05f), Size(u * 1.44f, u * 0.72f))
            drawCircle(Color(0xFF4C1D95), u * 0.08f, Offset(cx - u * 0.28f, cy + u * 0.28f))
            drawCircle(Color(0xFF4C1D95), u * 0.08f, Offset(cx + u * 0.28f, cy + u * 0.28f))
            drawCuteEye(cx - u * 0.28f, cy - u * 0.26f, u * 0.09f)
            drawCuteEye(cx + u * 0.28f, cy - u * 0.26f, u * 0.09f)
        }
        // 13: Rhino
        13 -> {
            drawShadedCircle(Offset(cx, cy), u * 0.75f, Color(0xFFCBD5E1), Color(0xFF94A3B8), Color(0xFF64748B))
            // Big horn
            val horn = Path().apply {
                moveTo(cx - u * 0.18f, cy + u * 0.28f)
                quadraticTo(cx, cy - u * 0.32f, cx + u * 0.18f, cy + u * 0.28f)
                close()
            }
            drawPath(horn, Brush.verticalGradient(listOf(Color(0xFFFEF3C7), Color(0xFFD97706))))
            drawCuteEye(cx - u * 0.34f, cy - u * 0.14f, u * 0.08f)
            drawCuteEye(cx + u * 0.34f, cy - u * 0.14f, u * 0.08f)
        }
        // 14: Crocodile
        14 -> {
            drawOval(Color(0xFF16A34A), Offset(cx - u * 0.95f, cy - u * 0.22f), Size(u * 1.9f, u * 0.85f))
            drawOval(Color(0xFF86EFAC), Offset(cx - u * 0.85f, cy + u * 0.18f), Size(u * 1.7f, u * 0.35f))
            // Eyes on top
            drawCircle(Color(0xFF15803D), u * 0.22f, Offset(cx - u * 0.35f, cy - u * 0.28f))
            drawCircle(Color(0xFF15803D), u * 0.22f, Offset(cx + u * 0.15f, cy - u * 0.28f))
            drawCuteEye(cx - u * 0.35f, cy - u * 0.28f, u * 0.10f)
            drawCuteEye(cx + u * 0.15f, cy - u * 0.28f, u * 0.10f)
            // Smile teeth
            for (t in -3..3) {
                drawCircle(Color.White, u * 0.05f, Offset(cx + t * u * 0.22f, cy + u * 0.25f))
            }
        }
        // 15: Deer
        15 -> {
            // Antlers
            for (s in listOf(-1f, 1f)) {
                drawLine(Color(0xFF78350F), Offset(cx + s * u * 0.22f, cy - u * 0.55f), Offset(cx + s * u * 0.48f, cy - u * 1.05f), u * 0.07f, StrokeCap.Round)
                drawLine(Color(0xFF78350F), Offset(cx + s * u * 0.35f, cy - u * 0.80f), Offset(cx + s * u * 0.18f, cy - u * 0.98f), u * 0.06f, StrokeCap.Round)
            }
            drawAnimalFaceBase(cx, cy, u * 0.68f, Color(0xFFD97706), Color(0xFFB45309), Color(0xFF92400E), earRound = false)
            drawCatMuzzle(cx, cy + u * 0.20f, u * 0.28f, Color(0xFFFEF3C7), Color(0xFF451A03))
        }
        // 16: Koala
        16 -> {
            drawCircle(Color(0xFF94A3B8), u * 0.42f, Offset(cx - u * 0.78f, cy - u * 0.22f))
            drawCircle(Color(0xFFF8FAFC), u * 0.24f, Offset(cx - u * 0.78f, cy - u * 0.22f))
            drawCircle(Color(0xFF94A3B8), u * 0.42f, Offset(cx + u * 0.78f, cy - u * 0.22f))
            drawCircle(Color(0xFFF8FAFC), u * 0.24f, Offset(cx + u * 0.78f, cy - u * 0.22f))
            drawShadedCircle(Offset(cx, cy), u * 0.74f, Color(0xFFCBD5E1), Color(0xFF94A3B8), Color(0xFF64748B))
            drawOval(Color(0xFF1E293B), Offset(cx - u * 0.16f, cy - u * 0.10f), Size(u * 0.32f, u * 0.44f))
            drawCuteEye(cx - u * 0.32f, cy - u * 0.14f, u * 0.09f)
            drawCuteEye(cx + u * 0.32f, cy - u * 0.14f, u * 0.09f)
        }
        // 17: Cheetah
        17 -> {
            drawAnimalFaceBase(cx, cy, u * 0.76f, Color(0xFFFDE047), Color(0xFFFACC15), Color(0xFFCA8A04), earRound = true)
            val spots = listOf(-0.45f to -0.35f, 0.45f to -0.35f, -0.52f to 0.05f, 0.52f to 0.05f, 0f to -0.45f)
            spots.forEach { (sx, sy) -> drawCircle(Color(0xFF1E293B), u * 0.06f, Offset(cx + sx * u, cy + sy * u)) }
            drawCatMuzzle(cx, cy + u * 0.18f, u * 0.30f, Color(0xFFFFFBEB), Color(0xFF1E293B))
        }
        // 18: Gorilla
        18 -> {
            drawShadedCircle(Offset(cx, cy), u * 0.80f, Color(0xFF475569), Color(0xFF334155), Color(0xFF0F172A))
            drawOval(Color(0xFF64748B), Offset(cx - u * 0.56f, cy - u * 0.18f), Size(u * 1.12f, u * 0.84f))
            drawCuteEye(cx - u * 0.24f, cy - u * 0.14f, u * 0.09f)
            drawCuteEye(cx + u * 0.24f, cy - u * 0.14f, u * 0.09f)
            drawCircle(Color(0xFF0F172A), u * 0.06f, Offset(cx - u * 0.12f, cy + u * 0.14f))
            drawCircle(Color(0xFF0F172A), u * 0.06f, Offset(cx + u * 0.12f, cy + u * 0.14f))
        }
        // 19: Camel
        19 -> {
            // Body with 2 humps
            drawOval(Color(0xFFD97706), Offset(cx - u * 0.78f, cy - u * 0.10f), Size(u * 1.35f, u * 0.82f))
            drawCircle(Color(0xFFF59E0B), u * 0.32f, Offset(cx - u * 0.30f, cy - u * 0.24f))
            drawCircle(Color(0xFFF59E0B), u * 0.30f, Offset(cx + u * 0.18f, cy - u * 0.22f))
            // Legs
            for (lx in listOf(-0.52f, -0.25f, 0.20f, 0.45f)) {
                drawLine(Color(0xFFB45309), Offset(cx + lx * u, cy + u * 0.45f), Offset(cx + lx * u, cy + u * 1.0f), u * 0.12f, StrokeCap.Round)
            }
            // Neck & head
            drawLine(Color(0xFFF59E0B), Offset(cx + u * 0.42f, cy + u * 0.15f), Offset(cx + u * 0.72f, cy - u * 0.42f), u * 0.22f, StrokeCap.Round)
            drawOval(Color(0xFFFBBF24), Offset(cx + u * 0.52f, cy - u * 0.65f), Size(u * 0.48f, u * 0.32f))
            drawCuteEye(cx + u * 0.78f, cy - u * 0.52f, u * 0.06f)
        }
        // 20: Sloth
        20 -> {
            drawLine(Color(0xFF78350F), Offset(0f, cy - u * 0.78f), Offset(w, cy - u * 0.78f), u * 0.18f)
            drawShadedCircle(Offset(cx, cy + u * 0.05f), u * 0.72f, Color(0xFFA8A29E), Color(0xFF78716C), Color(0xFF57534E))
            drawOval(Color(0xFFFEF3C7), Offset(cx - u * 0.52f, cy - u * 0.28f), Size(u * 1.04f, u * 0.72f))
            drawOval(Color(0xFF44403C), Offset(cx - u * 0.40f, cy - u * 0.12f), Size(u * 0.30f, u * 0.22f))
            drawOval(Color(0xFF44403C), Offset(cx + u * 0.10f, cy - u * 0.12f), Size(u * 0.30f, u * 0.22f))
            drawCuteEye(cx - u * 0.24f, cy - u * 0.02f, u * 0.07f)
            drawCuteEye(cx + u * 0.24f, cy - u * 0.02f, u * 0.07f)
            drawCircle(Color(0xFF1E293B), u * 0.08f, Offset(cx, cy + u * 0.14f))
        }

        // Category 2: Farm & Pets (21..40)
        21, 37 -> { // Dog, Puppy
            val s = if (word.id == 37) 0.85f else 1f
            rotate(-18f, Offset(cx - u * 0.65f * s, cy - u * 0.15f)) { drawOval(Color(0xFF92400E), Offset(cx - u * 0.85f * s, cy - u * 0.35f), Size(u * 0.42f * s, u * 0.90f * s)) }
            rotate(18f, Offset(cx + u * 0.65f * s, cy - u * 0.15f)) { drawOval(Color(0xFF92400E), Offset(cx + u * 0.43f * s, cy - u * 0.35f), Size(u * 0.42f * s, u * 0.90f * s)) }
            drawShadedCircle(Offset(cx, cy), u * 0.76f * s, Color(0xFFFCD34D), Color(0xFFD97706), Color(0xFFB45309))
            drawCatMuzzle(cx, cy + u * 0.18f * s, u * 0.34f * s, Color(0xFFFEF3C7), Color(0xFF1E293B))
            drawCuteEye(cx - u * 0.26f * s, cy - u * 0.16f * s, u * 0.10f * s)
            drawCuteEye(cx + u * 0.26f * s, cy - u * 0.16f * s, u * 0.10f * s)
        }
        22, 38 -> { // Cat, Kitten
            val s = if (word.id == 38) 0.86f else 1f
            drawAnimalFaceBase(cx, cy, u * 0.76f * s, Color(0xFFFDE68A), Color(0xFFF59E0B), Color(0xFFD97706), earRound = false)
            drawCatMuzzle(cx, cy + u * 0.15f * s, u * 0.30f * s, Color.White, Color(0xFFF43F5E))
            for (side in listOf(-1f, 1f)) {
                drawLine(Color(0xFF475569), Offset(cx + side * u * 0.35f, cy + u * 0.12f), Offset(cx + side * u * 0.82f, cy + u * 0.02f), 3f)
                drawLine(Color(0xFF475569), Offset(cx + side * u * 0.35f, cy + u * 0.22f), Offset(cx + side * u * 0.82f, cy + u * 0.26f), 3f)
            }
        }
        23 -> { // Cow
            drawShadedCircle(Offset(cx, cy), u * 0.76f, Color.White, Color(0xFFF8FAFC), Color(0xFFE2E8F0))
            drawCircle(Color(0xFF1E293B), u * 0.28f, Offset(cx - u * 0.38f, cy - u * 0.35f))
            drawCircle(Color(0xFF1E293B), u * 0.20f, Offset(cx + u * 0.42f, cy - u * 0.22f))
            // Horns
            drawOval(Color(0xFFFDE68A), Offset(cx - u * 0.52f, cy - u * 0.92f), Size(u * 0.20f, u * 0.36f))
            drawOval(Color(0xFFFDE68A), Offset(cx + u * 0.32f, cy - u * 0.92f), Size(u * 0.20f, u * 0.36f))
            // Pink muzzle
            drawOval(Color(0xFFFBCFE8), Offset(cx - u * 0.56f, cy + u * 0.08f), Size(u * 1.12f, u * 0.62f))
            drawCircle(Color(0xFF9D174D), u * 0.07f, Offset(cx - u * 0.22f, cy + u * 0.32f))
            drawCircle(Color(0xFF9D174D), u * 0.07f, Offset(cx + u * 0.22f, cy + u * 0.32f))
            drawCuteEye(cx - u * 0.28f, cy - u * 0.20f, u * 0.09f)
            drawCuteEye(cx + u * 0.28f, cy - u * 0.20f, u * 0.09f)
        }
        24, 39 -> { // Horse, Pony
            val s = if (word.id == 39) 0.88f else 1f
            drawOval(Color(0xFF78350F), Offset(cx - u * 0.12f, cy - u * 0.92f * s), Size(u * 0.24f, u * 0.45f))
            drawOval(Color(0xFFB45309), Offset(cx - u * 0.46f * s, cy - u * 0.68f * s), Size(u * 0.92f * s, u * 1.32f * s))
            drawOval(Color(0xFFFDE68A), Offset(cx - u * 0.32f * s, cy + u * 0.14f * s), Size(u * 0.64f * s, u * 0.48f * s))
            drawCuteEye(cx - u * 0.22f * s, cy - u * 0.24f * s, u * 0.09f * s)
            drawCuteEye(cx + u * 0.22f * s, cy - u * 0.24f * s, u * 0.09f * s)
            drawCircle(Color(0xFF451A03), u * 0.06f, Offset(cx - u * 0.12f, cy + u * 0.36f * s))
            drawCircle(Color(0xFF451A03), u * 0.06f, Offset(cx + u * 0.12f, cy + u * 0.36f * s))
        }
        25 -> { // Pig
            drawAnimalFaceBase(cx, cy, u * 0.78f, Color(0xFFFBCFE8), Color(0xFFF472B6), Color(0xFFDB2777), earRound = false)
            drawOval(Color(0xFFF472B6), Offset(cx - u * 0.38f, cy + u * 0.02f), Size(u * 0.76f, u * 0.50f))
            drawCircle(Color(0xFF9D174D), u * 0.08f, Offset(cx - u * 0.14f, cy + u * 0.26f))
            drawCircle(Color(0xFF9D174D), u * 0.08f, Offset(cx + u * 0.14f, cy + u * 0.26f))
        }
        26 -> { // Sheep
            for (i in 0 until 10) {
                val a = (i * 36.0) * PI / 180.0
                drawCircle(Color.White, u * 0.34f, Offset(cx + (u * 0.62f * cos(a)).toFloat(), cy + (u * 0.58f * sin(a)).toFloat()))
            }
            drawOval(Color(0xFF475569), Offset(cx - u * 0.42f, cy - u * 0.38f), Size(u * 0.84f, u * 0.86f))
            drawCircle(Color.White, u * 0.28f, Offset(cx, cy - u * 0.46f))
            drawCuteEye(cx - u * 0.18f, cy - u * 0.05f, u * 0.08f)
            drawCuteEye(cx + u * 0.18f, cy - u * 0.05f, u * 0.08f)
        }
        27 -> { // Goat
            drawAnimalFaceBase(cx, cy, u * 0.68f, Color(0xFFF8FAFC), Color(0xFFE2E8F0), Color(0xFF94A3B8), earRound = false)
            drawLine(Color(0xFF64748B), Offset(cx - u * 0.18f, cy - u * 0.65f), Offset(cx - u * 0.42f, cy - u * 1.05f), u * 0.10f, StrokeCap.Round)
            drawLine(Color(0xFF64748B), Offset(cx + u * 0.18f, cy - u * 0.65f), Offset(cx + u * 0.42f, cy - u * 1.05f), u * 0.10f, StrokeCap.Round)
            // Beard
            val beard = Path().apply { moveTo(cx - u * 0.15f, cy + u * 0.58f); lineTo(cx, cy + u * 0.92f); lineTo(cx + u * 0.15f, cy + u * 0.58f); close() }
            drawPath(beard, Color(0xFFCBD5E1))
        }
        28, 36 -> { // Chicken, Rooster
            drawCircle(Color(0xFFEF4444), u * 0.18f, Offset(cx - u * 0.12f, cy - u * 0.78f))
            drawCircle(Color(0xFFEF4444), u * 0.20f, Offset(cx + u * 0.05f, cy - u * 0.82f))
            drawCircle(Color(0xFFEF4444), u * 0.16f, Offset(cx + u * 0.22f, cy - u * 0.75f))
            drawShadedCircle(Offset(cx, cy), u * 0.72f, Color.White, if (word.id == 36) Color(0xFFFEF3C7) else Color(0xFFF8FAFC), Color(0xFFE2E8F0))
            val beak = Path().apply { moveTo(cx - u * 0.14f, cy + u * 0.02f); lineTo(cx + u * 0.14f, cy + u * 0.02f); lineTo(cx, cy + u * 0.28f); close() }
            drawPath(beak, Color(0xFFF59E0B))
            drawCuteEye(cx - u * 0.26f, cy - u * 0.18f, u * 0.09f)
            drawCuteEye(cx + u * 0.26f, cy - u * 0.18f, u * 0.09f)
        }
        29 -> { // Duck
            drawShadedCircle(Offset(cx, cy + u * 0.05f), u * 0.72f, Color(0xFFFEF08A), Color(0xFFFACC15), Color(0xFFEAB308))
            drawOval(Color(0xFFF97316), Offset(cx - u * 0.34f, cy + u * 0.12f), Size(u * 0.68f, u * 0.32f))
            drawCuteEye(cx - u * 0.26f, cy - u * 0.18f, u * 0.09f)
            drawCuteEye(cx + u * 0.26f, cy - u * 0.18f, u * 0.09f)
        }
        30 -> { // Rabbit
            drawOval(Color.White, Offset(cx - u * 0.42f, cy - u * 1.15f), Size(u * 0.28f, u * 0.85f))
            drawOval(Color(0xFFFBCFE8), Offset(cx - u * 0.35f, cy - u * 1.02f), Size(u * 0.14f, u * 0.60f))
            drawOval(Color.White, Offset(cx + u * 0.14f, cy - u * 1.15f), Size(u * 0.28f, u * 0.85f))
            drawOval(Color(0xFFFBCFE8), Offset(cx + u * 0.21f, cy - u * 1.02f), Size(u * 0.14f, u * 0.60f))
            drawShadedCircle(Offset(cx, cy + u * 0.08f), u * 0.70f, Color.White, Color(0xFFF8FAFC), Color(0xFFE2E8F0))
            drawCircle(Color(0xFFF472B6), u * 0.09f, Offset(cx, cy + u * 0.14f))
            drawCuteEye(cx - u * 0.24f, cy - u * 0.10f, u * 0.09f)
            drawCuteEye(cx + u * 0.24f, cy - u * 0.10f, u * 0.09f)
        }
        31 -> { // Hamster
            drawAnimalFaceBase(cx, cy, u * 0.78f, Color(0xFFFDE68A), Color(0xFFF59E0B), Color(0xFFD97706), earRound = true)
            drawCircle(Color(0xFFFBCFE8), u * 0.18f, Offset(cx - u * 0.42f, cy + u * 0.20f))
            drawCircle(Color(0xFFFBCFE8), u * 0.18f, Offset(cx + u * 0.42f, cy + u * 0.20f))
            drawCatMuzzle(cx, cy + u * 0.16f, u * 0.28f, Color.White, Color(0xFFF472B6))
        }
        32 -> { // Parrot
            drawOval(Color(0xFFEF4444), Offset(cx - u * 0.52f, cy - u * 0.78f), Size(u * 1.04f, u * 1.48f))
            drawOval(Color(0xFF22C55E), Offset(cx - u * 0.56f, cy - u * 0.05f), Size(u * 0.36f, u * 0.75f))
            drawOval(Color(0xFF3B82F6), Offset(cx + u * 0.20f, cy - u * 0.05f), Size(u * 0.36f, u * 0.75f))
            drawOval(Color.White, Offset(cx - u * 0.34f, cy - u * 0.56f), Size(u * 0.68f, u * 0.46f))
            drawOval(Color(0xFFFACC15), Offset(cx - u * 0.16f, cy - u * 0.34f), Size(u * 0.32f, u * 0.38f))
            drawCuteEye(cx - u * 0.18f, cy - u * 0.42f, u * 0.07f)
            drawCuteEye(cx + u * 0.18f, cy - u * 0.42f, u * 0.07f)
        }
        33 -> { // Goldfish
            drawFishShape(cx, cy, u, Color(0xFFFB923C), Color(0xFFEA580C))
        }
        34 -> { // Donkey
            drawOval(Color(0xFF64748B), Offset(cx - u * 0.42f, cy - u * 1.15f), Size(u * 0.24f, u * 0.80f))
            drawOval(Color(0xFF64748B), Offset(cx + u * 0.18f, cy - u * 1.15f), Size(u * 0.24f, u * 0.80f))
            drawShadedCircle(Offset(cx, cy + u * 0.05f), u * 0.70f, Color(0xFF94A3B8), Color(0xFF64748B), Color(0xFF475569))
            drawOval(Color(0xFFE2E8F0), Offset(cx - u * 0.42f, cy + u * 0.10f), Size(u * 0.84f, u * 0.54f))
            drawCuteEye(cx - u * 0.24f, cy - u * 0.16f, u * 0.09f)
            drawCuteEye(cx + u * 0.24f, cy - u * 0.16f, u * 0.09f)
        }
        35 -> { // Turkey
            for (i in -3..3) {
                rotate(i * 22f, Offset(cx, cy + u * 0.2f)) {
                    drawOval(if (i % 2 == 0) Color(0xFFD97706) else Color(0xFF9A3412), Offset(cx - u * 0.18f, cy - u * 1.05f), Size(u * 0.36f, u * 1.15f))
                }
            }
            drawShadedCircle(Offset(cx, cy + u * 0.18f), u * 0.56f, Color(0xFF92400E), Color(0xFF78350F), Color(0xFF451A03))
            drawCircle(Color(0xFF38BDF8), u * 0.22f, Offset(cx, cy - u * 0.15f))
            drawOval(Color(0xFFEF4444), Offset(cx - u * 0.06f, cy - u * 0.05f), Size(u * 0.14f, u * 0.32f))
            drawCuteEye(cx - u * 0.12f, cy - u * 0.20f, u * 0.06f)
            drawCuteEye(cx + u * 0.12f, cy - u * 0.20f, u * 0.06f)
        }
        40 -> { // Llama
            drawRoundRect(Color(0xFFFEF3C7), Offset(cx - u * 0.24f, cy - u * 0.1f), Size(u * 0.48f, u * 1.05f), CornerRadius(u * 0.2f))
            drawOval(Color(0xFFFEF3C7), Offset(cx - u * 0.32f, cy - u * 0.98f), Size(u * 0.20f, u * 0.52f))
            drawOval(Color(0xFFFEF3C7), Offset(cx + u * 0.12f, cy - u * 0.98f), Size(u * 0.20f, u * 0.52f))
            drawShadedCircle(Offset(cx, cy - u * 0.28f), u * 0.46f, Color.White, Color(0xFFFEF3C7), Color(0xFFFDE68A))
            drawCuteEye(cx - u * 0.18f, cy - u * 0.34f, u * 0.08f)
            drawCuteEye(cx + u * 0.18f, cy - u * 0.34f, u * 0.08f)
        }

        // Category 3: Ocean & Sea Life (41..60)
        41 -> { // Dolphin
            val body = Path().apply {
                moveTo(cx - u * 0.9f, cy + u * 0.3f)
                cubicTo(cx - u * 0.4f, cy - u * 0.75f, cx + u * 0.55f, cy - u * 0.65f, cx + u * 0.95f, cy + u * 0.15f)
                quadraticTo(cx + u * 0.4f, cy + u * 0.25f, cx - u * 0.9f, cy + u * 0.3f)
                close()
            }
            drawPath(body, Brush.verticalGradient(listOf(Color(0xFF38BDF8), Color(0xFF0284C7))))
            drawCuteEye(cx + u * 0.42f, cy - u * 0.08f, u * 0.07f)
        }
        42 -> { // Whale
            drawOval(Color(0xFF1D4ED8), Offset(cx - u * 0.95f, cy - u * 0.45f), Size(u * 1.75f, u * 1.05f))
            drawOval(Color(0xFFBAE6FD), Offset(cx - u * 0.85f, cy + u * 0.18f), Size(u * 1.45f, u * 0.38f))
            // Water spout
            drawArc(Color.White.copy(alpha = 0.8f), 180f, 120f, false, Offset(cx - u * 0.42f, cy - u * 0.95f), Size(u * 0.35f, u * 0.50f), style = Stroke(8f, cap = StrokeCap.Round))
            drawArc(Color.White.copy(alpha = 0.8f), 240f, 120f, false, Offset(cx - u * 0.08f, cy - u * 0.95f), Size(u * 0.35f, u * 0.50f), style = Stroke(8f, cap = StrokeCap.Round))
            drawCuteEye(cx - u * 0.45f, cy - u * 0.05f, u * 0.08f)
        }
        43 -> { // Shark
            val shark = Path().apply {
                moveTo(cx - u * 0.95f, cy + u * 0.10f)
                cubicTo(cx - u * 0.3f, cy - u * 0.55f, cx + u * 0.5f, cy - u * 0.45f, cx + u * 0.95f, cy + u * 0.05f)
                cubicTo(cx + u * 0.4f, cy + u * 0.45f, cx - u * 0.4f, cy + u * 0.42f, cx - u * 0.95f, cy + u * 0.10f)
                close()
            }
            drawPath(shark, Brush.verticalGradient(listOf(Color(0xFF64748B), Color(0xFF94A3B8))))
            val fin = Path().apply { moveTo(cx - u * 0.15f, cy - u * 0.32f); lineTo(cx + u * 0.15f, cy - u * 0.88f); lineTo(cx + u * 0.25f, cy - u * 0.28f); close() }
            drawPath(fin, Color(0xFF475569))
            drawCuteEye(cx + u * 0.48f, cy - u * 0.05f, u * 0.07f)
        }
        44 -> { // Octopus
            for (i in -3..3) {
                drawLine(Color(0xFFA855F7), Offset(cx + i * u * 0.18f, cy + u * 0.20f), Offset(cx + i * u * 0.28f, cy + u * 0.85f), u * 0.14f, StrokeCap.Round)
            }
            drawShadedCircle(Offset(cx, cy - u * 0.15f), u * 0.65f, Color(0xFFD8B4FE), Color(0xFFA855F7), Color(0xFF7E22CE))
            drawCuteEye(cx - u * 0.22f, cy - u * 0.15f, u * 0.09f)
            drawCuteEye(cx + u * 0.22f, cy - u * 0.15f, u * 0.09f)
        }
        45 -> { // Starfish
            drawFivePointStar(cx, cy, u * 0.95f, u * 0.40f, Color(0xFFF97316))
            drawFivePointStar(cx, cy, u * 0.72f, u * 0.30f, Color(0xFFFB923C))
            drawCuteEye(cx - u * 0.15f, cy - u * 0.08f, u * 0.07f)
            drawCuteEye(cx + u * 0.15f, cy - u * 0.08f, u * 0.07f)
        }
        46 -> { // Seahorse
            val neck = Path().apply {
                moveTo(cx, cy - u * 0.75f)
                cubicTo(cx + u * 0.45f, cy - u * 0.35f, cx - u * 0.35f, cy + u * 0.30f, cx + u * 0.18f, cy + u * 0.75f)
            }
            drawPath(neck, Color(0xFFFBBF24), style = Stroke(width = u * 0.34f, cap = StrokeCap.Round))
            drawCircle(Color(0xFFF59E0B), u * 0.28f, Offset(cx, cy - u * 0.62f))
            drawCuteEye(cx - u * 0.08f, cy - u * 0.65f, u * 0.06f)
        }
        47, 48, 59 -> { // Crab, Lobster, Shrimp
            drawShadedCircle(Offset(cx, cy + u * 0.12f), u * 0.62f, Color(0xFFF87171), Color(0xFFEF4444), Color(0xFFB91C1C))
            drawCircle(Color(0xFFEF4444), u * 0.24f, Offset(cx - u * 0.78f, cy - u * 0.35f))
            drawCircle(Color(0xFFEF4444), u * 0.24f, Offset(cx + u * 0.78f, cy - u * 0.35f))
            drawCuteEye(cx - u * 0.24f, cy - u * 0.32f, u * 0.09f)
            drawCuteEye(cx + u * 0.24f, cy - u * 0.32f, u * 0.09f)
        }
        49 -> { // Jellyfish
            for (i in -2..2) {
                drawLine(Color(0xFFF472B6).copy(alpha = 0.85f), Offset(cx + i * u * 0.20f, cy + u * 0.05f), Offset(cx + i * u * 0.24f, cy + u * 0.88f), u * 0.09f, StrokeCap.Round)
            }
            drawArc(Color(0xFFF472B6), 180f, 180f, true, Offset(cx - u * 0.68f, cy - u * 0.68f), Size(u * 1.36f, u * 1.36f))
            drawCuteEye(cx - u * 0.20f, cy - u * 0.22f, u * 0.08f)
            drawCuteEye(cx + u * 0.20f, cy - u * 0.22f, u * 0.08f)
        }
        50, 54 -> { // Seal, Walrus
            drawShadedCircle(Offset(cx, cy + u * 0.08f), u * 0.72f, Color(0xFF94A3B8), Color(0xFF64748B), Color(0xFF475569))
            drawOval(Color(0xFFCBD5E1), Offset(cx - u * 0.42f, cy + u * 0.08f), Size(u * 0.84f, u * 0.46f))
            if (word.id == 54) {
                drawLine(Color.White, Offset(cx - u * 0.18f, cy + u * 0.38f), Offset(cx - u * 0.20f, cy + u * 0.82f), u * 0.10f, StrokeCap.Round)
                drawLine(Color.White, Offset(cx + u * 0.18f, cy + u * 0.38f), Offset(cx + u * 0.20f, cy + u * 0.82f), u * 0.10f, StrokeCap.Round)
            }
            drawCuteEye(cx - u * 0.22f, cy - u * 0.16f, u * 0.09f)
            drawCuteEye(cx + u * 0.22f, cy - u * 0.16f, u * 0.09f)
        }
        51 -> { // Penguin
            drawOval(Color(0xFF1E293B), Offset(cx - u * 0.62f, cy - u * 0.78f), Size(u * 1.24f, u * 1.56f))
            drawOval(Color.White, Offset(cx - u * 0.44f, cy - u * 0.30f), Size(u * 0.88f, u * 0.98f))
            val beak = Path().apply { moveTo(cx - u * 0.14f, cy - u * 0.22f); lineTo(cx + u * 0.14f, cy - u * 0.22f); lineTo(cx, cy - u * 0.02f); close() }
            drawPath(beak, Color(0xFFF59E0B))
            drawCuteEye(cx - u * 0.22f, cy - u * 0.40f, u * 0.09f)
            drawCuteEye(cx + u * 0.22f, cy - u * 0.40f, u * 0.09f)
        }
        52 -> { // Turtle
            drawCircle(Color(0xFF22C55E), u * 0.26f, Offset(cx + u * 0.72f, cy - u * 0.10f))
            drawCuteEye(cx + u * 0.78f, cy - u * 0.16f, u * 0.06f)
            drawOval(Color(0xFF15803D), Offset(cx - u * 0.75f, cy - u * 0.45f), Size(u * 1.35f, u * 0.95f))
            drawOval(Color(0xFF4ADE80), Offset(cx - u * 0.52f, cy - u * 0.26f), Size(u * 0.88f, u * 0.56f))
        }
        53 -> { // Clownfish
            drawFishShape(cx, cy, u, Color(0xFFF97316), Color(0xFFEA580C), stripes = true)
        }
        55 -> { // Stingray
            val ray = Path().apply {
                moveTo(cx, cy - u * 0.65f); lineTo(cx + u * 0.92f, cy + u * 0.05f)
                lineTo(cx, cy + u * 0.55f); lineTo(cx - u * 0.92f, cy + u * 0.05f); close()
            }
            drawPath(ray, Color(0xFF38BDF8))
            drawLine(Color(0xFF0284C7), Offset(cx, cy + u * 0.48f), Offset(cx, cy + u * 0.95f), u * 0.08f, StrokeCap.Round)
            drawCuteEye(cx - u * 0.18f, cy - u * 0.12f, u * 0.07f)
            drawCuteEye(cx + u * 0.18f, cy - u * 0.12f, u * 0.07f)
        }
        56 -> { // Clam
            drawOval(Color(0xFFFDA4AF), Offset(cx - u * 0.72f, cy - u * 0.42f), Size(u * 1.44f, u * 0.95f))
            drawCircle(Color.White, u * 0.22f, Offset(cx, cy + u * 0.02f))
        }
        57 -> { // Squid
            val head = Path().apply { moveTo(cx, cy - u * 0.92f); lineTo(cx + u * 0.52f, cy + u * 0.12f); lineTo(cx - u * 0.52f, cy + u * 0.12f); close() }
            drawPath(head, Color(0xFFFB7185))
            for (i in -2..2) {
                drawLine(Color(0xFFF43F5E), Offset(cx + i * u * 0.15f, cy + u * 0.10f), Offset(cx + i * u * 0.22f, cy + u * 0.85f), u * 0.09f, StrokeCap.Round)
            }
            drawCuteEye(cx - u * 0.18f, cy - u * 0.15f, u * 0.08f)
            drawCuteEye(cx + u * 0.18f, cy - u * 0.15f, u * 0.08f)
        }
        58 -> { // Coral
            for (dx in listOf(-0.45f, 0f, 0.45f)) {
                drawLine(Color(0xFFFB7185), Offset(cx + dx * u * 0.5f, cy + u * 0.85f), Offset(cx + dx * u, cy - u * 0.55f), u * 0.22f, StrokeCap.Round)
                drawLine(Color(0xFFF43F5E), Offset(cx + dx * u * 0.75f, cy + u * 0.15f), Offset(cx + dx * u * 1.2f, cy - u * 0.20f), u * 0.16f, StrokeCap.Round)
            }
        }
        60 -> { // Otter
            drawAnimalFaceBase(cx, cy, u * 0.74f, Color(0xFFB45309), Color(0xFF92400E), Color(0xFF78350F), earRound = true)
            drawCatMuzzle(cx, cy + u * 0.15f, u * 0.34f, Color(0xFFFEF3C7), Color(0xFF1E293B))
        }

        // Category 4: Birds & Insects (61..80)
        61, 69, 70 -> { // Eagle, Pigeon, Sparrow
            val bodyColor = when (word.id) {
                61 -> Color(0xFF78350F)
                69 -> Color(0xFF94A3B8)
                else -> Color(0xFFB45309)
            }
            drawOval(bodyColor, Offset(cx - u * 0.65f, cy - u * 0.35f), Size(u * 1.3f, u * 1.0f))
            drawCircle(if (word.id == 61) Color.White else bodyColor, u * 0.42f, Offset(cx, cy - u * 0.48f))
            val beak = Path().apply { moveTo(cx - u * 0.12f, cy - u * 0.42f); lineTo(cx + u * 0.12f, cy - u * 0.42f); lineTo(cx, cy - u * 0.18f); close() }
            drawPath(beak, Color(0xFFF59E0B))
            drawCuteEye(cx - u * 0.18f, cy - u * 0.55f, u * 0.08f)
            drawCuteEye(cx + u * 0.18f, cy - u * 0.55f, u * 0.08f)
        }
        62 -> { // Owl
            drawOval(Color(0xFF92400E), Offset(cx - u * 0.65f, cy - u * 0.62f), Size(u * 1.30f, u * 1.38f))
            drawOval(Color(0xFFFEF3C7), Offset(cx - u * 0.42f, cy + u * 0.02f), Size(u * 0.84f, u * 0.66f))
            drawCircle(Color.White, u * 0.28f, Offset(cx - u * 0.26f, cy - u * 0.24f))
            drawCircle(Color.White, u * 0.28f, Offset(cx + u * 0.26f, cy - u * 0.24f))
            drawCuteEye(cx - u * 0.26f, cy - u * 0.24f, u * 0.12f)
            drawCuteEye(cx + u * 0.26f, cy - u * 0.24f, u * 0.12f)
            val beak = Path().apply { moveTo(cx - u * 0.10f, cy - u * 0.12f); lineTo(cx + u * 0.10f, cy - u * 0.12f); lineTo(cx, cy + u * 0.08f); close() }
            drawPath(beak, Color(0xFFF59E0B))
        }
        63 -> { // Peacock
            for (i in -3..3) {
                rotate(i * 22f, Offset(cx, cy + u * 0.2f)) {
                    drawOval(Color(0xFF10B981), Offset(cx - u * 0.18f, cy - u * 1.05f), Size(u * 0.36f, u * 1.15f))
                    drawCircle(Color(0xFF1D4ED8), u * 0.10f, Offset(cx, cy - u * 0.85f))
                }
            }
            drawOval(Color(0xFF2563EB), Offset(cx - u * 0.28f, cy - u * 0.32f), Size(u * 0.56f, u * 0.92f))
            drawCuteEye(cx - u * 0.12f, cy - u * 0.15f, u * 0.06f)
            drawCuteEye(cx + u * 0.12f, cy - u * 0.15f, u * 0.06f)
        }
        64, 65 -> { // Flamingo, Swan
            val col = if (word.id == 64) Color(0xFFF472B6) else Color.White
            drawOval(col, Offset(cx - u * 0.55f, cy + u * 0.05f), Size(u * 1.10f, u * 0.65f))
            val neck = Path().apply { moveTo(cx - u * 0.35f, cy + u * 0.15f); cubicTo(cx - u * 0.55f, cy - u * 0.55f, cx + u * 0.1f, cy - u * 0.85f, cx + u * 0.28f, cy - u * 0.55f) }
            drawPath(neck, col, style = Stroke(width = u * 0.18f, cap = StrokeCap.Round))
            drawCuteEye(cx + u * 0.25f, cy - u * 0.58f, u * 0.05f)
        }
        66, 67, 68 -> { // Toucan, Woodpecker, Hummingbird
            drawOval(if (word.id == 68) Color(0xFF10B981) else Color(0xFF1E293B), Offset(cx - u * 0.50f, cy - u * 0.55f), Size(u * 0.92f, u * 1.25f))
            drawOval(Color(0xFFF97316), Offset(cx + u * 0.20f, cy - u * 0.42f), Size(u * 0.65f, u * 0.28f))
            drawCuteEye(cx + u * 0.12f, cy - u * 0.32f, u * 0.07f)
        }
        71 -> { // Butterfly
            drawOval(Color(0xFFF97316), Offset(cx - u * 0.95f, cy - u * 0.65f), Size(u * 0.88f, u * 0.72f))
            drawOval(Color(0xFFF97316), Offset(cx + u * 0.07f, cy - u * 0.65f), Size(u * 0.88f, u * 0.72f))
            drawOval(Color(0xFFFBBF24), Offset(cx - u * 0.78f, cy + u * 0.05f), Size(u * 0.72f, u * 0.62f))
            drawOval(Color(0xFFFBBF24), Offset(cx + u * 0.06f, cy + u * 0.05f), Size(u * 0.72f, u * 0.62f))
            drawOval(Color(0xFF1E293B), Offset(cx - u * 0.12f, cy - u * 0.55f), Size(u * 0.24f, u * 1.15f))
        }
        72 -> { // Bee
            drawOval(Color.White.copy(alpha = 0.85f), Offset(cx - u * 0.58f, cy - u * 0.72f), Size(u * 0.52f, u * 0.58f))
            drawOval(Color.White.copy(alpha = 0.85f), Offset(cx + u * 0.06f, cy - u * 0.72f), Size(u * 0.52f, u * 0.58f))
            drawOval(Color(0xFFFACC15), Offset(cx - u * 0.72f, cy - u * 0.35f), Size(u * 1.44f, u * 0.90f))
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.20f, cy - u * 0.30f), Offset(cx - u * 0.20f, cy + u * 0.50f), u * 0.14f)
            drawLine(Color(0xFF1E293B), Offset(cx + u * 0.20f, cy - u * 0.30f), Offset(cx + u * 0.20f, cy + u * 0.50f), u * 0.14f)
            drawCuteEye(cx + u * 0.45f, cy - u * 0.05f, u * 0.07f)
        }
        73 -> { // Ladybug
            drawShadedCircle(Offset(cx, cy + u * 0.08f), u * 0.74f, Color(0xFFF87171), Color(0xFFEF4444), Color(0xFFB91C1C))
            drawLine(Color(0xFF1E293B), Offset(cx, cy - u * 0.38f), Offset(cx, cy + u * 0.80f), 6f)
            drawArc(Color(0xFF1E293B), 180f, 180f, true, Offset(cx - u * 0.45f, cy - u * 0.68f), Size(u * 0.90f, u * 0.64f))
            for ((sx, sy) in listOf(-0.34f to 0.05f, 0.34f to 0.05f, -0.24f to 0.42f, 0.24f to 0.42f)) {
                drawCircle(Color(0xFF1E293B), u * 0.11f, Offset(cx + sx * u, cy + sy * u))
            }
        }
        74, 78, 80 -> { // Ant, Beetle, Spider
            val c = if (word.id == 78) Color(0xFF10B981) else Color(0xFF1E293B)
            drawCircle(c, u * 0.34f, Offset(cx - u * 0.42f, cy))
            drawCircle(c, u * 0.28f, Offset(cx, cy))
            drawCircle(c, u * 0.42f, Offset(cx + u * 0.45f, cy))
            for (lx in listOf(-0.2f, 0f, 0.2f)) {
                drawLine(c, Offset(cx + lx * u, cy), Offset(cx + lx * u - u * 0.25f, cy + u * 0.65f), 5f, StrokeCap.Round)
                drawLine(c, Offset(cx + lx * u, cy), Offset(cx + lx * u + u * 0.25f, cy - u * 0.65f), 5f, StrokeCap.Round)
            }
        }
        75 -> { // Dragonfly
            drawOval(Color(0xFFBAE6FD).copy(alpha = 0.85f), Offset(cx - u * 0.90f, cy - u * 0.42f), Size(u * 0.86f, u * 0.28f))
            drawOval(Color(0xFFBAE6FD).copy(alpha = 0.85f), Offset(cx + u * 0.04f, cy - u * 0.42f), Size(u * 0.86f, u * 0.28f))
            drawOval(Color(0xFF0284C7), Offset(cx - u * 0.10f, cy - u * 0.55f), Size(u * 0.20f, u * 1.25f))
        }
        76 -> { // Grasshopper
            drawOval(Color(0xFF22C55E), Offset(cx - u * 0.75f, cy - u * 0.15f), Size(u * 1.45f, u * 0.55f))
            drawLine(Color(0xFF15803D), Offset(cx - u * 0.20f, cy + u * 0.15f), Offset(cx - u * 0.55f, cy - u * 0.52f), u * 0.12f, StrokeCap.Round)
            drawLine(Color(0xFF15803D), Offset(cx - u * 0.55f, cy - u * 0.52f), Offset(cx - u * 0.72f, cy + u * 0.55f), u * 0.10f, StrokeCap.Round)
            drawCuteEye(cx + u * 0.45f, cy - u * 0.05f, u * 0.08f)
        }
        77 -> { // Caterpillar
            for (i in -2..2) {
                drawShadedCircle(Offset(cx + i * u * 0.34f, cy + (if (i % 2 == 0) 0f else -u * 0.12f)), u * 0.26f, Color(0xFF86EFAC), Color(0xFF22C55E), Color(0xFF15803D))
            }
            drawCuteEye(cx + u * 0.72f, cy - u * 0.05f, u * 0.07f)
        }
        else -> { // Firefly
            drawCircle(Color(0xFFFEF08A).copy(alpha = 0.65f), u * 0.58f, Offset(cx - u * 0.32f, cy + u * 0.12f))
            drawOval(Color(0xFF1E293B), Offset(cx - u * 0.52f, cy - u * 0.22f), Size(u * 1.05f, u * 0.62f))
            drawCircle(Color(0xFFFDE047), u * 0.28f, Offset(cx - u * 0.32f, cy + u * 0.08f))
            drawCuteEye(cx + u * 0.35f, cy - u * 0.02f, u * 0.07f)
        }
    }
}

private fun DrawScope.drawAnimalFaceBase(
    cx: Float,
    cy: Float,
    r: Float,
    highlight: Color,
    base: Color,
    shadow: Color,
    earRound: Boolean
) {
    if (earRound) {
        drawCircle(shadow, r * 0.34f, Offset(cx - r * 0.68f, cy - r * 0.68f))
        drawCircle(highlight, r * 0.20f, Offset(cx - r * 0.68f, cy - r * 0.68f))
        drawCircle(shadow, r * 0.34f, Offset(cx + r * 0.68f, cy - r * 0.68f))
        drawCircle(highlight, r * 0.20f, Offset(cx + r * 0.68f, cy - r * 0.68f))
    } else {
        val earL = Path().apply { moveTo(cx - r * 0.72f, cy - r * 0.25f); lineTo(cx - r * 0.78f, cy - r * 1.05f); lineTo(cx - r * 0.22f, cy - r * 0.72f); close() }
        val earR = Path().apply { moveTo(cx + r * 0.72f, cy - r * 0.25f); lineTo(cx + r * 0.78f, cy - r * 1.05f); lineTo(cx + r * 0.22f, cy - r * 0.72f); close() }
        drawPath(earL, shadow)
        drawPath(earR, shadow)
    }
    drawShadedCircle(Offset(cx, cy), r, highlight, base, shadow)
    drawCuteEye(cx - r * 0.34f, cy - r * 0.16f, r * 0.12f)
    drawCuteEye(cx + r * 0.34f, cy - r * 0.16f, r * 0.12f)
}

private fun DrawScope.drawCatMuzzle(cx: Float, cy: Float, r: Float, muzzleColor: Color, noseColor: Color) {
    drawOval(muzzleColor, Offset(cx - r * 1.2f, cy - r * 0.7f), Size(r * 2.4f, r * 1.5f))
    drawOval(noseColor, Offset(cx - r * 0.34f, cy - r * 0.38f), Size(r * 0.68f, r * 0.44f))
    drawArc(noseColor, 20f, 140f, false, Offset(cx - r * 0.55f, cy - r * 0.05f), Size(r * 1.1f, r * 0.55f), style = Stroke(r * 0.14f, cap = StrokeCap.Round))
}

private fun DrawScope.drawFishShape(cx: Float, cy: Float, u: Float, body: Color, fin: Color, stripes: Boolean = false) {
    val tail = Path().apply {
        moveTo(cx - u * 0.52f, cy)
        lineTo(cx - u * 0.98f, cy - u * 0.45f)
        lineTo(cx - u * 0.98f, cy + u * 0.45f)
        close()
    }
    drawPath(tail, fin)
    drawOval(body, Offset(cx - u * 0.62f, cy - u * 0.48f), Size(u * 1.42f, u * 0.96f))
    if (stripes) {
        drawLine(Color.White, Offset(cx - u * 0.18f, cy - u * 0.42f), Offset(cx - u * 0.18f, cy + u * 0.42f), u * 0.16f)
        drawLine(Color.White, Offset(cx + u * 0.25f, cy - u * 0.42f), Offset(cx + u * 0.25f, cy + u * 0.42f), u * 0.16f)
    }
    drawCuteEye(cx + u * 0.44f, cy - u * 0.12f, u * 0.10f)
}
