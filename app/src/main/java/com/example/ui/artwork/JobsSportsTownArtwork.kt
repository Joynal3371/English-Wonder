package com.example.ui.artwork

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.model.WordItem

fun DrawScope.drawJobsSportsTownArtwork(word: WordItem) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.50f
    val u = minOf(w, h) * 0.36f

    when {
        word.id in 461..480 -> drawBackdrop(BackdropType.TOWN)
        word.id in 425..429 || word.id in listOf(433, 434, 435, 436) -> drawBackdrop(BackdropType.SKY_MEADOW)
        word.id == 500 -> drawBackdrop(BackdropType.SPACE)
        else -> drawBackdrop(BackdropType.STUDIO_WARM)
    }

    drawGroundShadow(cx, cy + u * 1.05f, u * 0.85f, u * 0.14f)

    when (word.id) {
        // ==================== JOBS & OCCUPATIONS (401-420) ====================
        401 -> { // Doctor
            drawPersonPortrait(cx, cy + u * 0.08f, u * 0.90f, Color(0xFFFED7AA), Color(0xFF451A03), Color.White)
            drawCircle(Color(0xFFEF4444), u * 0.12f, Offset(cx, cy - u * 0.44f))
            drawArc(Color(0xFF334155), 0f, 180f, false, Offset(cx - u * 0.24f, cy + u * 0.16f), Size(u * 0.48f, u * 0.36f), style = Stroke(8f))
        }
        402 -> { // Nurse
            drawPersonPortrait(cx, cy + u * 0.08f, u * 0.90f, Color(0xFFFED7AA), Color(0xFF78350F), Color(0xFF38BDF8), longHair = true)
            drawRoundRect(Color.White, Offset(cx - u * 0.24f, cy - u * 0.62f), Size(u * 0.48f, u * 0.18f), CornerRadius(6f))
            drawRect(Color(0xFFEF4444), Offset(cx - u * 0.03f, cy - u * 0.58f), Size(u * 0.06f, u * 0.10f))
            drawRect(Color(0xFFEF4444), Offset(cx - u * 0.05f, cy - u * 0.56f), Size(u * 0.10f, u * 0.06f))
        }
        403 -> { // Firefighter
            drawPersonPortrait(cx, cy + u * 0.10f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF451A03), Color(0xFFDC2626))
            drawArc(Color(0xFFFACC15), 180f, 180f, true, Offset(cx - u * 0.52f, cy - u * 0.68f), Size(u * 1.04f, u * 0.68f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.58f, cy - u * 0.36f), Size(u * 1.16f, u * 0.10f), CornerRadius(6f))
        }
        404 -> { // Police Officer
            drawPersonPortrait(cx, cy + u * 0.10f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF1E293B), Color(0xFF1D4ED8))
            drawRoundRect(Color(0xFF1E3A8A), Offset(cx - u * 0.48f, cy - u * 0.64f), Size(u * 0.96f, u * 0.30f), CornerRadius(12f))
            drawFivePointStar(cx, cy - u * 0.48f, u * 0.12f, u * 0.05f, Color(0xFFFACC15))
        }
        405 -> { // Chef
            drawPersonPortrait(cx, cy + u * 0.14f, u * 0.86f, Color(0xFFFED7AA), Color(0xFF78350F), Color.White)
            drawCircle(Color.White, u * 0.24f, Offset(cx - u * 0.18f, cy - u * 0.56f))
            drawCircle(Color.White, u * 0.26f, Offset(cx, cy - u * 0.64f))
            drawCircle(Color.White, u * 0.24f, Offset(cx + u * 0.18f, cy - u * 0.56f))
            drawRoundRect(Color.White, Offset(cx - u * 0.34f, cy - u * 0.48f), Size(u * 0.68f, u * 0.20f), CornerRadius(6f))
        }
        406 -> { // Baker
            drawPersonPortrait(cx, cy + u * 0.12f, u * 0.86f, Color(0xFFFED7AA), Color(0xFF92400E), Color(0xFFFDE68A), longHair = true)
            drawCircle(Color.White, u * 0.32f, Offset(cx, cy - u * 0.58f))
            drawOval(Color(0xFFD97706), Offset(cx + u * 0.24f, cy + u * 0.24f), Size(u * 0.54f, u * 0.28f))
        }
        407 -> { // Farmer
            drawPersonPortrait(cx, cy + u * 0.12f, u * 0.86f, Color(0xFFFED7AA), Color(0xFF78350F), Color(0xFF2563EB))
            drawOval(Color(0xFFFACC15), Offset(cx - u * 0.66f, cy - u * 0.46f), Size(u * 1.32f, u * 0.24f))
            drawArc(Color(0xFFF59E0B), 180f, 180f, true, Offset(cx - u * 0.38f, cy - u * 0.72f), Size(u * 0.76f, u * 0.64f))
        }
        408 -> { // Pilot
            drawPersonPortrait(cx, cy + u * 0.10f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF1E293B), Color(0xFF0F172A))
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.46f, cy - u * 0.64f), Size(u * 0.92f, u * 0.26f), CornerRadius(10f))
            drawRoundRect(Color(0xFF38BDF8), Offset(cx - u * 0.32f, cy - u * 0.12f), Size(u * 0.28f, u * 0.16f), CornerRadius(6f))
            drawRoundRect(Color(0xFF38BDF8), Offset(cx + u * 0.04f, cy - u * 0.12f), Size(u * 0.28f, u * 0.16f), CornerRadius(6f))
        }
        409 -> { // Scientist
            drawPersonPortrait(cx, cy + u * 0.08f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF475569), Color.White, glasses = true)
            drawRoundRect(Color(0xFF38BDF8), Offset(cx + u * 0.36f, cy + u * 0.06f), Size(u * 0.20f, u * 0.48f), CornerRadius(10f))
        }
        410 -> { // Artist
            drawPersonPortrait(cx, cy + u * 0.10f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF78350F), Color(0xFFEC4899), longHair = true)
            drawOval(Color(0xFF7C3AED), Offset(cx - u * 0.46f, cy - u * 0.64f), Size(u * 0.92f, u * 0.30f))
        }
        411 -> { // Musician
            drawPersonPortrait(cx - u * 0.14f, cy + u * 0.08f, u * 0.86f, Color(0xFFFED7AA), Color(0xFF1E293B), Color(0xFF6366F1))
            drawMusicNote(cx + u * 0.56f, cy - u * 0.30f, u * 0.46f, Color(0xFFF59E0B))
        }
        412 -> { // Builder
            drawPersonPortrait(cx, cy + u * 0.10f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF78350F), Color(0xFFF97316))
            drawArc(Color(0xFFFACC15), 180f, 180f, true, Offset(cx - u * 0.50f, cy - u * 0.68f), Size(u * 1.00f, u * 0.64f))
        }
        413 -> { // Mechanic
            drawPersonPortrait(cx, cy + u * 0.10f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF451A03), Color(0xFF0284C7))
            drawLine(Color(0xFF94A3B8), Offset(cx + u * 0.34f, cy + u * 0.46f), Offset(cx + u * 0.68f, cy - u * 0.06f), 14f, StrokeCap.Round)
        }
        414 -> { // Dentist
            drawPersonPortrait(cx, cy + u * 0.08f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF451A03), Color(0xFF14B8A6))
            drawRoundRect(Color.White, Offset(cx - u * 0.22f, cy - u * 0.14f), Size(u * 0.44f, u * 0.22f), CornerRadius(8f))
        }
        415 -> { // Vet
            drawPersonPortrait(cx - u * 0.12f, cy + u * 0.08f, u * 0.84f, Color(0xFFFED7AA), Color(0xFF92400E), Color(0xFF10B981), longHair = true)
            drawCircle(Color(0xFFD97706), u * 0.22f, Offset(cx + u * 0.48f, cy + u * 0.28f))
        }
        416 -> { // Librarian
            drawPersonPortrait(cx, cy + u * 0.08f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF78350F), Color(0xFF8B5CF6), longHair = true, glasses = true)
            drawRoundRect(Color(0xFFEF4444), Offset(cx + u * 0.34f, cy + u * 0.16f), Size(u * 0.32f, u * 0.44f), CornerRadius(6f))
        }
        417 -> { // Postman
            drawPersonPortrait(cx, cy + u * 0.10f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF451A03), Color(0xFF2563EB))
            drawRoundRect(Color.White, Offset(cx + u * 0.30f, cy + u * 0.18f), Size(u * 0.46f, u * 0.32f), CornerRadius(6f))
        }
        418 -> { // Gardener
            drawPersonPortrait(cx, cy + u * 0.10f, u * 0.86f, Color(0xFFFED7AA), Color(0xFF78350F), Color(0xFF22C55E), longHair = true)
            drawFlower(cx + u * 0.56f, cy + u * 0.08f, u * 0.20f, Color(0xFFEC4899))
        }
        419 -> { // Photographer
            drawPersonPortrait(cx, cy + u * 0.08f, u * 0.88f, Color(0xFFFED7AA), Color(0xFF1E293B), Color(0xFF334155))
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.26f, cy + u * 0.06f), Size(u * 0.52f, u * 0.34f), CornerRadius(8f))
            drawCircle(Color(0xFF38BDF8), u * 0.12f, Offset(cx, cy + u * 0.23f))
        }
        420 -> { // Judge
            drawPersonPortrait(cx, cy + u * 0.08f, u * 0.88f, Color(0xFFFED7AA), Color(0xFFE2E8F0), Color(0xFF1E293B))
            drawRoundRect(Color(0xFF92400E), Offset(cx + u * 0.36f, cy + u * 0.10f), Size(u * 0.36f, u * 0.18f), CornerRadius(6f))
        }

        // ==================== SPORTS & HOBBIES (421-440) ====================
        421 -> { // Soccer
            drawShadedCircle(Offset(cx, cy), u * 0.76f, Color.White, Color(0xFFF8FAFC), Color(0xFFCBD5E1))
            drawCircle(Color(0xFF1E293B), u * 0.22f, Offset(cx, cy))
            for (pt in listOf(-0.46f to -0.30f, 0.46f to -0.30f, -0.44f to 0.36f, 0.44f to 0.36f, 0f to -0.58f)) {
                drawCircle(Color(0xFF1E293B), u * 0.15f, Offset(cx + pt.first * u, cy + pt.second * u))
            }
        }
        422 -> { // Basketball
            drawShadedCircle(Offset(cx, cy), u * 0.76f, Color(0xFFFDBA74), Color(0xFFEA580C), Color(0xFF9A3412))
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.76f, cy), Offset(cx + u * 0.76f, cy), 6f)
            drawLine(Color(0xFF1E293B), Offset(cx, cy - u * 0.76f), Offset(cx, cy + u * 0.76f), 6f)
            drawArc(Color(0xFF1E293B), -60f, 120f, false, Offset(cx - u * 0.86f, cy - u * 0.56f), Size(u * 0.64f, u * 1.12f), style = Stroke(6f))
            drawArc(Color(0xFF1E293B), 120f, 120f, false, Offset(cx + u * 0.22f, cy - u * 0.56f), Size(u * 0.64f, u * 1.12f), style = Stroke(6f))
        }
        423 -> { // Tennis
            rotate(-35f, Offset(cx - u * 0.10f, cy)) {
                drawOval(Color(0xFFEF4444), Offset(cx - u * 0.46f, cy - u * 0.78f), Size(u * 0.76f, u * 0.96f), style = Stroke(14f))
                drawLine(Color(0xFF1E293B), Offset(cx - u * 0.08f, cy + u * 0.18f), Offset(cx - u * 0.08f, cy + u * 0.82f), 16f, StrokeCap.Round)
            }
            drawShadedCircle(Offset(cx + u * 0.44f, cy + u * 0.28f), u * 0.24f, Color(0xFFFEF08A), Color(0xFFA3E635), Color(0xFF65A30D))
        }
        424 -> { // Baseball
            drawShadedCircle(Offset(cx - u * 0.16f, cy + u * 0.12f), u * 0.56f, Color.White, Color(0xFFF8FAFC), Color(0xFFCBD5E1))
            drawArc(Color(0xFFEF4444), -50f, 100f, false, Offset(cx - u * 0.66f, cy - u * 0.22f), Size(u * 0.42f, u * 0.68f), style = Stroke(8f))
            rotate(35f, Offset(cx + u * 0.42f, cy - u * 0.14f)) {
                drawRoundRect(Color(0xFFD97706), Offset(cx + u * 0.30f, cy - u * 0.78f), Size(u * 0.24f, u * 1.36f), CornerRadius(14f))
            }
        }
        425 -> { // Swimming
            drawStickAction(cx, cy - u * 0.12f, u, Color(0xFF2563EB), ActionPose.SWIM)
            drawOval(Color(0xFF38BDF8), Offset(cx - u * 0.88f, cy + u * 0.16f), Size(u * 1.76f, u * 0.38f))
        }
        426 -> { // Cycling
            drawCircle(Color(0xFF1E293B), u * 0.32f, Offset(cx - u * 0.50f, cy + u * 0.28f), style = Stroke(12f))
            drawCircle(Color(0xFF1E293B), u * 0.32f, Offset(cx + u * 0.50f, cy + u * 0.28f), style = Stroke(12f))
            drawLine(Color(0xFF2563EB), Offset(cx - u * 0.50f, cy + u * 0.28f), Offset(cx + u * 0.30f, cy - u * 0.20f), 10f, StrokeCap.Round)
            drawLine(Color(0xFF2563EB), Offset(cx + u * 0.30f, cy - u * 0.20f), Offset(cx + u * 0.50f, cy + u * 0.28f), 10f, StrokeCap.Round)
        }
        427 -> drawStickAction(cx, cy, u, Color(0xFFEC4899), ActionPose.DANCE)
        428 -> { // Skating
            drawRoundRect(Color(0xFF38BDF8), Offset(cx - u * 0.42f, cy - u * 0.56f), Size(u * 0.56f, u * 0.84f), CornerRadius(14f))
            drawRoundRect(Color(0xFF0284C7), Offset(cx - u * 0.42f, cy - u * 0.04f), Size(u * 0.92f, u * 0.36f), CornerRadius(14f))
            drawLine(Color(0xFF94A3B8), Offset(cx - u * 0.48f, cy + u * 0.48f), Offset(cx + u * 0.62f, cy + u * 0.48f), 10f, StrokeCap.Round)
        }
        429 -> { // Skiing
            rotate(-22f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.86f, cy + u * 0.26f), Size(u * 1.72f, u * 0.16f), CornerRadius(10f))
            }
            drawStickAction(cx, cy - u * 0.16f, u * 0.84f, Color(0xFF2563EB), ActionPose.RUN)
        }
        430 -> { // Badminton
            val cone = Path().apply {
                moveTo(cx - u * 0.36f, cy - u * 0.66f); lineTo(cx + u * 0.36f, cy - u * 0.66f)
                lineTo(cx + u * 0.14f, cy + u * 0.24f); lineTo(cx - u * 0.14f, cy + u * 0.24f); close()
            }
            drawPath(cone, Color.White)
            drawCircle(Color(0xFFEF4444), u * 0.22f, Offset(cx, cy + u * 0.34f))
        }
        431 -> { // Chess
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.44f, cy + u * 0.50f), Size(u * 0.88f, u * 0.22f), CornerRadius(8f))
            val body = Path().apply {
                moveTo(cx - u * 0.30f, cy + u * 0.50f); lineTo(cx - u * 0.14f, cy - u * 0.26f)
                lineTo(cx + u * 0.14f, cy - u * 0.26f); lineTo(cx + u * 0.30f, cy + u * 0.50f); close()
            }
            drawPath(body, Color(0xFF334155))
            drawCircle(Color(0xFF1E293B), u * 0.24f, Offset(cx, cy - u * 0.42f))
        }
        432 -> { // Painting
            drawOval(Color(0xFFFDE68A), Offset(cx - u * 0.76f, cy - u * 0.58f), Size(u * 1.52f, u * 1.16f))
            drawCircle(Color(0xFFEF4444), u * 0.14f, Offset(cx - u * 0.36f, cy - u * 0.20f))
            drawCircle(Color(0xFF3B82F6), u * 0.14f, Offset(cx + u * 0.04f, cy - u * 0.30f))
            drawCircle(Color(0xFFFACC15), u * 0.14f, Offset(cx + u * 0.38f, cy - u * 0.12f))
            drawCircle(Color(0xFF22C55E), u * 0.14f, Offset(cx + u * 0.26f, cy + u * 0.26f))
        }
        433 -> { // Gardening
            drawRoundRect(Color(0xFF22C55E), Offset(cx - u * 0.46f, cy - u * 0.16f), Size(u * 0.88f, u * 0.78f), CornerRadius(18f))
            drawLine(Color(0xFF16A34A), Offset(cx + u * 0.38f, cy + u * 0.28f), Offset(cx + u * 0.78f, cy - u * 0.22f), 16f, StrokeCap.Round)
            drawFlower(cx - u * 0.42f, cy - u * 0.44f, u * 0.22f, Color(0xFFEC4899))
        }
        434 -> { // Camping
            val tent = Path().apply {
                moveTo(cx, cy - u * 0.66f); lineTo(cx + u * 0.88f, cy + u * 0.62f); lineTo(cx - u * 0.88f, cy + u * 0.62f); close()
            }
            drawPath(tent, Color(0xFFF97316))
            val door = Path().apply {
                moveTo(cx, cy - u * 0.10f); lineTo(cx + u * 0.28f, cy + u * 0.62f); lineTo(cx - u * 0.28f, cy + u * 0.62f); close()
            }
            drawPath(door, Color(0xFF7C2D12))
        }
        435 -> { // Fishing
            drawArc(Color(0xFF78350F), 180f, 110f, false, Offset(cx - u * 0.72f, cy - u * 0.68f), Size(u * 1.24f, u * 1.48f), style = Stroke(10f, cap = StrokeCap.Round))
            drawLine(Color(0xFF94A3B8), Offset(cx + u * 0.36f, cy - u * 0.58f), Offset(cx + u * 0.36f, cy + u * 0.24f), 4f)
            drawOval(Color(0xFF3B82F6), Offset(cx + u * 0.12f, cy + u * 0.24f), Size(u * 0.48f, u * 0.28f))
        }
        436 -> { // Hiking
            val m = Path().apply { moveTo(cx - u * 0.86f, cy + u * 0.62f); lineTo(cx, cy - u * 0.66f); lineTo(cx + u * 0.86f, cy + u * 0.62f); close() }
            drawPath(m, Color(0xFF16A34A))
            drawStickAction(cx, cy + u * 0.08f, u * 0.72f, Color(0xFF78350F), ActionPose.WALK)
        }
        437 -> { // Yoga
            drawCircle(Color(0xFF8B5CF6), u * 0.22f, Offset(cx, cy - u * 0.56f))
            drawRoundRect(Color(0xFF7C3AED), Offset(cx - u * 0.24f, cy - u * 0.30f), Size(u * 0.48f, u * 0.58f), CornerRadius(14f))
            drawOval(Color(0xFF6D28D9), Offset(cx - u * 0.56f, cy + u * 0.24f), Size(u * 1.12f, u * 0.28f))
        }
        438 -> drawStickAction(cx, cy, u, Color(0xFFF97316), ActionPose.RUN)
        439 -> { // Volleyball
            drawShadedCircle(Offset(cx, cy), u * 0.74f, Color(0xFFFEF9C3), Color(0xFFFACC15), Color(0xFF2563EB))
            drawArc(Color.White, 150f, 150f, false, Offset(cx - u * 0.62f, cy - u * 0.62f), Size(u * 1.24f, u * 1.24f), style = Stroke(8f))
        }
        440 -> { // Archery
            drawCircle(Color.White, u * 0.74f, Offset(cx, cy))
            drawCircle(Color(0xFFEF4444), u * 0.54f, Offset(cx, cy))
            drawCircle(Color.White, u * 0.34f, Offset(cx, cy))
            drawCircle(Color(0xFFEF4444), u * 0.16f, Offset(cx, cy))
        }

        // ==================== MUSICAL INSTRUMENTS (441-460) ====================
        441 -> { // Piano
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.88f, cy - u * 0.54f), Size(u * 1.76f, u * 1.08f), CornerRadius(16f))
            for (i in 0..4) {
                drawRoundRect(Color.White, Offset(cx - u * 0.76f + i * u * 0.31f, cy - u * 0.26f), Size(u * 0.27f, u * 0.72f), CornerRadius(6f))
            }
            for (i in listOf(0, 1, 3)) {
                drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.58f + i * u * 0.31f, cy - u * 0.26f), Size(u * 0.16f, u * 0.42f), CornerRadius(4f))
            }
        }
        442 -> { // Guitar
            rotate(-30f, Offset(cx, cy)) {
                drawCircle(Color(0xFFD97706), u * 0.46f, Offset(cx - u * 0.22f, cy + u * 0.18f))
                drawCircle(Color(0xFFD97706), u * 0.34f, Offset(cx + u * 0.04f, cy - u * 0.16f))
                drawRoundRect(Color(0xFF78350F), Offset(cx + u * 0.02f, cy - u * 0.86f), Size(u * 0.16f, u * 0.78f), CornerRadius(6f))
                drawCircle(Color(0xFF451A03), u * 0.14f, Offset(cx - u * 0.18f, cy + u * 0.14f))
            }
        }
        443 -> { // Violin
            drawCircle(Color(0xFFB45309), u * 0.42f, Offset(cx, cy + u * 0.22f))
            drawCircle(Color(0xFFB45309), u * 0.32f, Offset(cx, cy - u * 0.14f))
            drawRect(Color(0xFF451A03), Offset(cx - u * 0.07f, cy - u * 0.84f), Size(u * 0.14f, u * 0.76f))
        }
        444 -> { // Drums
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.64f, cy - u * 0.26f), Size(u * 1.28f, u * 0.82f), CornerRadius(18f))
            drawOval(Color.White, Offset(cx - u * 0.64f, cy - u * 0.42f), Size(u * 1.28f, u * 0.36f))
            drawLine(Color(0xFF92400E), Offset(cx - u * 0.46f, cy - u * 0.68f), Offset(cx - u * 0.10f, cy - u * 0.26f), 10f, StrokeCap.Round)
            drawLine(Color(0xFF92400E), Offset(cx + u * 0.46f, cy - u * 0.68f), Offset(cx + u * 0.10f, cy - u * 0.26f), 10f, StrokeCap.Round)
        }
        445 -> { // Flute
            rotate(-25f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.88f, cy - u * 0.10f), Size(u * 1.76f, u * 0.20f), CornerRadius(10f))
                for (dx in listOf(-0.24f, 0f, 0.24f, 0.48f)) {
                    drawCircle(Color(0xFF475569), u * 0.05f, Offset(cx + dx * u, cy))
                }
            }
        }
        446 -> { // Trumpet
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.72f, cy - u * 0.12f), Size(u * 1.06f, u * 0.20f), CornerRadius(8f))
            val bell = Path().apply {
                moveTo(cx + u * 0.24f, cy - u * 0.12f); lineTo(cx + u * 0.82f, cy - u * 0.38f)
                lineTo(cx + u * 0.82f, cy + u * 0.34f); lineTo(cx + u * 0.24f, cy + u * 0.08f); close()
            }
            drawPath(bell, Color(0xFFEAB308))
        }
        447 -> { // Saxophone
            drawLine(Color(0xFFFACC15), Offset(cx - u * 0.26f, cy - u * 0.72f), Offset(cx - u * 0.26f, cy + u * 0.46f), 22f, StrokeCap.Round)
            drawArc(Color(0xFFEAB308), 0f, 180f, false, Offset(cx - u * 0.26f, cy + u * 0.22f), Size(u * 0.62f, u * 0.52f), style = Stroke(24f, cap = StrokeCap.Round))
            drawCircle(Color(0xFFFDE047), u * 0.22f, Offset(cx + u * 0.36f, cy + u * 0.34f))
        }
        448 -> { // Harp
            drawLine(Color(0xFFD97706), Offset(cx - u * 0.52f, cy - u * 0.72f), Offset(cx + u * 0.36f, cy + u * 0.66f), 16f, StrokeCap.Round)
            drawArc(Color(0xFFF59E0B), -90f, 180f, false, Offset(cx - u * 0.52f, cy - u * 0.72f), Size(u * 1.04f, u * 1.38f), style = Stroke(14f))
            for (sx in listOf(-0.26f, -0.06f, 0.14f)) {
                drawLine(Color(0xFFE2E8F0), Offset(cx + sx * u, cy - u * 0.44f), Offset(cx + sx * u, cy + u * 0.38f), 4f)
            }
        }
        449 -> { // Cello
            drawCircle(Color(0xFF92400E), u * 0.46f, Offset(cx, cy + u * 0.20f))
            drawCircle(Color(0xFF92400E), u * 0.36f, Offset(cx, cy - u * 0.18f))
            drawRect(Color(0xFF451A03), Offset(cx - u * 0.07f, cy - u * 0.84f), Size(u * 0.14f, u * 0.76f))
        }
        450 -> { // Xylophone
            val barColors = listOf(Color(0xFFEF4444), Color(0xFFF97316), Color(0xFFFACC15), Color(0xFF22C55E), Color(0xFF3B82F6))
            barColors.forEachIndexed { idx, col ->
                val hBar = u * (1.20f - idx * 0.14f)
                drawRoundRect(col, Offset(cx - u * 0.72f + idx * u * 0.30f, cy - hBar / 2f), Size(u * 0.24f, hBar), CornerRadius(8f))
            }
        }
        451 -> { // Accordion
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.78f, cy - u * 0.48f), Size(u * 0.36f, u * 0.96f), CornerRadius(12f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx + u * 0.42f, cy - u * 0.48f), Size(u * 0.36f, u * 0.96f), CornerRadius(12f))
            for (i in -2..2) {
                drawRect(Color.White, Offset(cx - u * 0.38f, cy + i * u * 0.16f), Size(u * 0.76f, u * 0.10f))
            }
        }
        452 -> { // Harmonica
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.84f, cy - u * 0.22f), Size(u * 1.68f, u * 0.44f), CornerRadius(12f))
            for (i in -3..3) {
                drawRect(Color(0xFF1E293B), Offset(cx + i * u * 0.20f - u * 0.06f, cy - u * 0.08f), Size(u * 0.12f, u * 0.16f))
            }
        }
        453 -> { // Tambourine
            drawCircle(Color(0xFFD97706), u * 0.62f, Offset(cx, cy), style = Stroke(24f))
            drawCircle(Color(0xFFFEF3C7), u * 0.52f, Offset(cx, cy))
            for (pt in listOf(-0.62f to 0f, 0.62f to 0f, 0f to -0.62f, 0f to 0.62f)) {
                drawCircle(Color(0xFFFACC15), u * 0.12f, Offset(cx + pt.first * u, cy + pt.second * u))
            }
        }
        454 -> { // Ukulele
            drawCircle(Color(0xFFF59E0B), u * 0.40f, Offset(cx, cy + u * 0.22f))
            drawRect(Color(0xFF78350F), Offset(cx - u * 0.07f, cy - u * 0.72f), Size(u * 0.14f, u * 0.66f))
            drawCircle(Color(0xFF78350F), u * 0.12f, Offset(cx, cy + u * 0.20f))
        }
        455 -> { // Clarinet
            rotate(-25f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.86f, cy - u * 0.12f), Size(u * 1.64f, u * 0.24f), CornerRadius(10f))
                drawCircle(Color(0xFFCBD5E1), u * 0.06f, Offset(cx - u * 0.10f, cy))
                drawCircle(Color(0xFFCBD5E1), u * 0.06f, Offset(cx + u * 0.20f, cy))
            }
        }
        456 -> { // Trombone
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.72f, cy - u * 0.16f), Size(u * 1.44f, u * 0.32f), CornerRadius(14f), style = Stroke(14f))
            val bell = Path().apply { moveTo(cx + u * 0.34f, cy - u * 0.14f); lineTo(cx + u * 0.86f, cy - u * 0.40f); lineTo(cx + u * 0.86f, cy + u * 0.20f); close() }
            drawPath(bell, Color(0xFFEAB308))
        }
        457 -> { // Maracas
            rotate(-25f, Offset(cx - u * 0.24f, cy)) {
                drawOval(Color(0xFFEF4444), Offset(cx - u * 0.50f, cy - u * 0.62f), Size(u * 0.52f, u * 0.68f))
                drawRoundRect(Color(0xFFD97706), Offset(cx - u * 0.30f, cy), Size(u * 0.12f, u * 0.66f), CornerRadius(6f))
            }
            rotate(25f, Offset(cx + u * 0.24f, cy)) {
                drawOval(Color(0xFF3B82F6), Offset(cx - u * 0.02f, cy - u * 0.62f), Size(u * 0.52f, u * 0.68f))
                drawRoundRect(Color(0xFFD97706), Offset(cx + u * 0.18f, cy), Size(u * 0.12f, u * 0.66f), CornerRadius(6f))
            }
        }
        458 -> { // Banjo
            drawCircle(Color(0xFFFEF3C7), u * 0.48f, Offset(cx, cy + u * 0.20f))
            drawCircle(Color(0xFF92400E), u * 0.48f, Offset(cx, cy + u * 0.20f), style = Stroke(12f))
            drawRect(Color(0xFF78350F), Offset(cx - u * 0.07f, cy - u * 0.82f), Size(u * 0.14f, u * 0.64f))
        }
        459 -> { // Triangle Instrument
            val tri = Path().apply { moveTo(cx, cy - u * 0.64f); lineTo(cx + u * 0.68f, cy + u * 0.56f); lineTo(cx - u * 0.68f, cy + u * 0.56f); close() }
            drawPath(tri, Color(0xFF94A3B8), style = Stroke(16f))
        }
        460 -> { // Bagpipes
            drawOval(Color(0xFF15803D), Offset(cx - u * 0.56f, cy - u * 0.12f), Size(u * 1.12f, u * 0.78f))
            drawLine(Color(0xFF78350F), Offset(cx - u * 0.24f, cy), Offset(cx - u * 0.48f, cy - u * 0.74f), 14f, StrokeCap.Round)
            drawLine(Color(0xFF78350F), Offset(cx, cy), Offset(cx - u * 0.08f, cy - u * 0.80f), 14f, StrokeCap.Round)
        }

        // ==================== PLACES IN TOWN (461-480) ====================
        461 -> drawBuilding(cx, cy, u, Color(0xFFEF4444), Color(0xFFFACC15), roofColor = Color(0xFFB91C1C)) // School
        462 -> { // Hospital
            drawBuilding(cx, cy, u, Color.White, Color(0xFF38BDF8), roofColor = Color(0xFF64748B))
            drawRect(Color(0xFFEF4444), Offset(cx - u * 0.08f, cy - u * 0.44f), Size(u * 0.16f, u * 0.44f))
            drawRect(Color(0xFFEF4444), Offset(cx - u * 0.22f, cy - u * 0.30f), Size(u * 0.44f, u * 0.16f))
        }
        463 -> drawBuilding(cx, cy, u, Color(0xFF8B5CF6), Color(0xFFFEF08A), roofColor = Color(0xFF5B21B6)) // Library
        464 -> { // Park
            drawRect(Color(0xFF22C55E), Offset(cx - u * 0.88f, cy + u * 0.36f), Size(u * 1.76f, u * 0.36f))
            drawRoundRect(Color(0xFF92400E), Offset(cx + u * 0.18f, cy + u * 0.18f), Size(u * 0.56f, u * 0.24f), CornerRadius(6f))
            drawRect(Color(0xFF78350F), Offset(cx - u * 0.50f, cy - u * 0.04f), Size(u * 0.18f, u * 0.46f))
            drawCircle(Color(0xFF16A34A), u * 0.38f, Offset(cx - u * 0.41f, cy - u * 0.24f))
        }
        465 -> { // Museum
            drawRect(Color(0xFFF1F5F9), Offset(cx - u * 0.78f, cy - u * 0.14f), Size(u * 1.56f, u * 0.82f))
            val ped = Path().apply { moveTo(cx - u * 0.88f, cy - u * 0.14f); lineTo(cx, cy - u * 0.68f); lineTo(cx + u * 0.88f, cy - u * 0.14f); close() }
            drawPath(ped, Color(0xFFCBD5E1))
            for (px in listOf(-0.56f, -0.18f, 0.20f, 0.56f)) {
                drawRect(Color(0xFF94A3B8), Offset(cx + px * u - u * 0.07f, cy - u * 0.14f), Size(u * 0.14f, u * 0.82f))
            }
        }
        466 -> drawBuilding(cx, cy, u, Color(0xFFF59E0B), Color.White, roofColor = Color(0xFFEC4899)) // Bakery
        467 -> drawBuilding(cx, cy, u, Color(0xFF10B981), Color(0xFFBAE6FD), roofColor = Color(0xFF047857)) // Supermarket
        468 -> drawBuilding(cx, cy, u, Color(0xFFF97316), Color(0xFFFEF08A), roofColor = Color(0xFFEA580C)) // Restaurant
        469 -> drawBuilding(cx, cy, u, Color(0xFFDC2626), Color(0xFFE2E8F0), roofColor = Color(0xFF991B1B)) // Fire Station
        470 -> drawBuilding(cx, cy, u, Color(0xFF2563EB), Color.White, roofColor = Color(0xFF1E40AF)) // Post Office
        471 -> drawBuilding(cx, cy, u, Color(0xFF64748B), Color(0xFFFACC15), roofColor = Color(0xFF334155)) // Train Station
        472 -> drawBuilding(cx, cy, u, Color(0xFF0EA5E9), Color.White, roofColor = Color(0xFF0369A1)) // Airport
        473 -> { // Zoo
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.78f, cy - u * 0.42f), Size(u * 0.18f, u * 1.10f), CornerRadius(6f))
            drawRoundRect(Color(0xFF78350F), Offset(cx + u * 0.60f, cy - u * 0.42f), Size(u * 0.18f, u * 1.10f), CornerRadius(6f))
            drawArc(Color(0xFF22C55E), 180f, 180f, false, Offset(cx - u * 0.72f, cy - u * 0.66f), Size(u * 1.44f, u * 0.68f), style = Stroke(24f, cap = StrokeCap.Round))
        }
        474 -> { // Aquarium
            drawRoundRect(Color(0xFF0284C7), Offset(cx - u * 0.82f, cy - u * 0.56f), Size(u * 1.64f, u * 1.14f), CornerRadius(18f))
            drawRoundRect(Color(0xFF7DD3FC), Offset(cx - u * 0.70f, cy - u * 0.44f), Size(u * 1.40f, u * 0.90f), CornerRadius(12f))
            drawOval(Color(0xFFF97316), Offset(cx - u * 0.28f, cy - u * 0.10f), Size(u * 0.46f, u * 0.26f))
        }
        475 -> { // Playground
            drawLine(Color(0xFFEF4444), Offset(cx - u * 0.68f, cy + u * 0.64f), Offset(cx - u * 0.46f, cy - u * 0.56f), 12f, StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx + u * 0.68f, cy + u * 0.64f), Offset(cx + u * 0.46f, cy - u * 0.56f), 12f, StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx - u * 0.50f, cy - u * 0.56f), Offset(cx + u * 0.50f, cy - u * 0.56f), 14f, StrokeCap.Round)
            drawLine(Color(0xFF475569), Offset(cx - u * 0.18f, cy - u * 0.54f), Offset(cx - u * 0.18f, cy + u * 0.24f), 5f)
            drawLine(Color(0xFF475569), Offset(cx + u * 0.18f, cy - u * 0.54f), Offset(cx + u * 0.18f, cy + u * 0.24f), 5f)
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.26f, cy + u * 0.22f), Size(u * 0.52f, u * 0.14f), CornerRadius(6f))
        }
        476 -> drawBuilding(cx, cy, u, Color(0xFF9333EA), Color(0xFFFACC15), roofColor = Color(0xFF6B21A8)) // Theater
        477 -> drawBuilding(cx, cy, u, Color(0xFF16A34A), Color.White, roofColor = Color(0xFF14532D)) // Pharmacy
        478 -> drawBuilding(cx, cy, u, Color(0xFF0F766E), Color(0xFFFDE047), roofColor = Color(0xFF115E59)) // Bank
        479 -> { // Bridge
            drawRect(Color(0xFF38BDF8), Offset(cx - u * 0.90f, cy + u * 0.34f), Size(u * 1.80f, u * 0.38f))
            drawRoundRect(Color(0xFF94A3B8), Offset(cx - u * 0.90f, cy + u * 0.04f), Size(u * 1.80f, u * 0.20f), CornerRadius(6f))
            drawArc(Color(0xFFEF4444), 180f, 180f, false, Offset(cx - u * 0.78f, cy - u * 0.44f), Size(u * 1.56f, u * 0.96f), style = Stroke(12f))
        }
        480 -> { // Castle
            drawRect(Color(0xFFCBD5E1), Offset(cx - u * 0.64f, cy - u * 0.16f), Size(u * 1.28f, u * 0.84f))
            drawRect(Color(0xFF94A3B8), Offset(cx - u * 0.78f, cy - u * 0.48f), Size(u * 0.34f, u * 1.16f))
            drawRect(Color(0xFF94A3B8), Offset(cx + u * 0.44f, cy - u * 0.48f), Size(u * 0.34f, u * 1.16f))
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.22f, cy + u * 0.16f), Size(u * 0.44f, u * 0.52f), CornerRadius(u * 0.22f))
        }

        // ==================== OPPOSITES & ADJECTIVES (481-500) ====================
        481 -> drawShadedCircle(Offset(cx, cy), u * 0.84f, Color(0xFF93C5FD), Color(0xFF2563EB), Color(0xFF1E40AF)) // Big
        482 -> drawShadedCircle(Offset(cx, cy), u * 0.26f, Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFB91C1C)) // Small
        483 -> drawRoundRect(Color(0xFF22C55E), Offset(cx - u * 0.22f, cy - u * 0.84f), Size(u * 0.44f, u * 1.68f), CornerRadius(14f)) // Tall
        484 -> drawRoundRect(Color(0xFFF97316), Offset(cx - u * 0.34f, cy + u * 0.18f), Size(u * 0.68f, u * 0.56f), CornerRadius(14f)) // Short
        485 -> { // Fast
            drawLine(Color(0xFF38BDF8), Offset(cx - u * 0.82f, cy - u * 0.18f), Offset(cx - u * 0.24f, cy - u * 0.18f), 12f, StrokeCap.Round)
            drawLine(Color(0xFF38BDF8), Offset(cx - u * 0.88f, cy + u * 0.14f), Offset(cx - u * 0.30f, cy + u * 0.14f), 12f, StrokeCap.Round)
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.14f, cy - u * 0.22f), Size(u * 0.92f, u * 0.46f), CornerRadius(18f))
        }
        486 -> { // Slow (Snail)
            drawOval(Color(0xFFFDE68A), Offset(cx - u * 0.72f, cy + u * 0.16f), Size(u * 1.44f, u * 0.36f))
            drawShadedCircle(Offset(cx - u * 0.08f, cy), u * 0.42f, Color(0xFFFDBA74), Color(0xFFD97706), Color(0xFF92400E))
        }
        487 -> { // Hot (Flame)
            val flame = Path().apply {
                moveTo(cx, cy - u * 0.82f)
                cubicTo(cx + u * 0.78f, cy - u * 0.10f, cx + u * 0.66f, cy + u * 0.78f, cx, cy + u * 0.78f)
                cubicTo(cx - u * 0.66f, cy + u * 0.78f, cx - u * 0.78f, cy - u * 0.10f, cx, cy - u * 0.82f)
                close()
            }
            drawPath(flame, Color(0xFFEF4444))
            drawCircle(Color(0xFFFACC15), u * 0.26f, Offset(cx, cy + u * 0.32f))
        }
        488 -> { // Cold (Ice Cube)
            drawRoundRect(Color(0xFF7DD3FC), Offset(cx - u * 0.60f, cy - u * 0.60f), Size(u * 1.20f, u * 1.20f), CornerRadius(24f))
            drawRoundRect(Color(0xFFE0F2FE), Offset(cx - u * 0.42f, cy - u * 0.42f), Size(u * 0.46f, u * 0.46f), CornerRadius(12f))
        }
        489 -> { // Heavy (Weight)
            drawCircle(Color(0xFF475569), u * 0.18f, Offset(cx, cy - u * 0.44f), style = Stroke(14f))
            val weight = Path().apply {
                moveTo(cx - u * 0.42f, cy - u * 0.26f); lineTo(cx + u * 0.42f, cy - u * 0.26f)
                lineTo(cx + u * 0.64f, cy + u * 0.68f); lineTo(cx - u * 0.64f, cy + u * 0.68f); close()
            }
            drawPath(weight, Color(0xFF1E293B))
        }
        490 -> { // Light (Feather)
            rotate(-30f, Offset(cx, cy)) {
                drawOval(Color(0xFFBAE6FD), Offset(cx - u * 0.32f, cy - u * 0.78f), Size(u * 0.64f, u * 1.38f))
                drawLine(Color.White, Offset(cx, cy - u * 0.76f), Offset(cx, cy + u * 0.82f), 8f, StrokeCap.Round)
            }
        }
        491 -> { // Loud
            val horn = Path().apply {
                moveTo(cx - u * 0.56f, cy - u * 0.16f); lineTo(cx + u * 0.32f, cy - u * 0.54f)
                lineTo(cx + u * 0.32f, cy + u * 0.54f); lineTo(cx - u * 0.56f, cy + u * 0.16f); close()
            }
            drawPath(horn, Color(0xFFEF4444))
            drawArc(Color(0xFFF59E0B), -45f, 90f, false, Offset(cx + u * 0.24f, cy - u * 0.42f), Size(u * 0.52f, u * 0.84f), style = Stroke(10f, cap = StrokeCap.Round))
        }
        492 -> { // Quiet
            drawCuteCharacterHead(cx, cy, u * 0.58f, Color(0xFFFED7AA), Color(0xFF78350F))
            drawRoundRect(Color(0xFFFDBA74), Offset(cx - u * 0.08f, cy - u * 0.02f), Size(u * 0.16f, u * 0.58f), CornerRadius(8f))
        }
        493 -> { // Clean (Sparkling)
            drawRoundRect(Color(0xFFE0F2FE), Offset(cx - u * 0.60f, cy - u * 0.60f), Size(u * 1.20f, u * 1.20f), CornerRadius(24f))
            drawFivePointStar(cx - u * 0.24f, cy - u * 0.22f, u * 0.24f, u * 0.10f, Color(0xFFFACC15))
            drawFivePointStar(cx + u * 0.26f, cy + u * 0.20f, u * 0.20f, u * 0.08f, Color(0xFF38BDF8))
        }
        494 -> { // Messy
            drawCircle(Color(0xFF92400E), u * 0.38f, Offset(cx - u * 0.24f, cy + u * 0.18f))
            drawCircle(Color(0xFF78350F), u * 0.32f, Offset(cx + u * 0.28f, cy + u * 0.04f))
            drawCircle(Color(0xFFB45309), u * 0.26f, Offset(cx - u * 0.04f, cy - u * 0.26f))
        }
        495 -> { // Soft (Cloud Cushion)
            drawCloudShape(cx, cy, u * 0.68f, Color(0xFFFBCFE8))
        }
        496 -> { // Hard (Rock)
            val rock = Path().apply {
                moveTo(cx - u * 0.72f, cy + u * 0.56f); lineTo(cx - u * 0.54f, cy - u * 0.36f)
                lineTo(cx + u * 0.10f, cy - u * 0.64f); lineTo(cx + u * 0.76f, cy + u * 0.14f)
                lineTo(cx + u * 0.62f, cy + u * 0.56f); close()
            }
            drawPath(rock, Color(0xFF64748B))
        }
        497 -> { // Wet (Water Drops)
            for (pt in listOf(-0.34f to 0.10f, 0f to -0.18f, 0.34f to 0.14f)) {
                drawCircle(Color(0xFF0EA5E9), u * 0.24f, Offset(cx + pt.first * u, cy + pt.second * u))
            }
        }
        498 -> { // Dry (Desert Sun)
            drawShadedCircle(Offset(cx, cy - u * 0.22f), u * 0.42f, Color(0xFFFEF08A), Color(0xFFFACC15), Color(0xFFF59E0B))
            drawOval(Color(0xFFFDE68A), Offset(cx - u * 0.88f, cy + u * 0.24f), Size(u * 1.76f, u * 0.48f))
        }
        499 -> { // Bright (Lightbulb)
            drawShadedCircle(Offset(cx, cy - u * 0.18f), u * 0.52f, Color.White, Color(0xFFFEF08A), Color(0xFFFACC15))
            drawRoundRect(Color(0xFF94A3B8), Offset(cx - u * 0.22f, cy + u * 0.34f), Size(u * 0.44f, u * 0.36f), CornerRadius(8f))
        }
        500 -> { // Dark
            drawCircle(Color(0xFFFEF08A), u * 0.46f, Offset(cx, cy - u * 0.10f))
            drawCircle(Color(0xFF1E1B4B), u * 0.40f, Offset(cx + u * 0.18f, cy - u * 0.18f))
        }
        else -> drawShadedCircle(Offset(cx, cy), u * 0.6f, Color.White, Color(0xFFCBD5E1), Color(0xFF94A3B8))
    }
}

private fun DrawScope.drawBuilding(
    cx: Float,
    cy: Float,
    u: Float,
    wallColor: Color,
    windowColor: Color,
    roofColor: Color
) {
    val roof = Path().apply {
        moveTo(cx - u * 0.86f, cy - u * 0.16f); lineTo(cx, cy - u * 0.72f); lineTo(cx + u * 0.86f, cy - u * 0.16f); close()
    }
    drawPath(roof, roofColor)
    drawRect(wallColor, Offset(cx - u * 0.74f, cy - u * 0.16f), Size(u * 1.48f, u * 0.90f))
    drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.18f, cy + u * 0.26f), Size(u * 0.36f, u * 0.48f), CornerRadius(8f))
    drawRoundRect(windowColor, Offset(cx - u * 0.56f, cy - u * 0.02f), Size(u * 0.32f, u * 0.28f), CornerRadius(6f))
    drawRoundRect(windowColor, Offset(cx + u * 0.24f, cy - u * 0.02f), Size(u * 0.32f, u * 0.28f), CornerRadius(6f))
}
