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

fun DrawScope.drawWorldObjectsArtwork(word: WordItem) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.50f
    val u = minOf(w, h) * 0.36f

    when {
        word.id in 201..220 -> drawBackdrop(if (word.id in listOf(218, 219, 220)) BackdropType.FARM else BackdropType.STUDIO_WARM)
        word.id in 221..240 -> drawBackdrop(BackdropType.TABLETOP)
        word.id in 241..260 -> drawBackdrop(BackdropType.STUDIO_WARM)
        word.id in 261..280 -> drawBackdrop(
            when (word.id) {
                269, 270, 280 -> BackdropType.FARM
                271 -> BackdropType.OCEAN
                264, 265, 276 -> BackdropType.SKY_MEADOW
                277 -> BackdropType.SPACE
                else -> BackdropType.TOWN
            }
        )
        word.id in 281..300 -> drawBackdrop(
            when (word.id) {
                282, 283 -> BackdropType.SPACE
                287 -> BackdropType.SNOW
                else -> BackdropType.SKY_MEADOW
            }
        )
        else -> drawBackdrop(BackdropType.STUDIO_WARM)
    }

    if (word.id !in listOf(264, 265, 271, 276, 277, 281, 282, 283, 284, 285, 286, 288, 289, 290)) {
        drawGroundShadow(cx, cy + u * 1.05f, u * 0.88f, u * 0.14f)
    }

    when (word.id) {
        // ==================== HOME & FURNITURE (201-220) ====================
        // 201: Bed
        201 -> {
            drawRoundRect(Color(0xFF92400E), Offset(cx - u * 0.90f, cy - u * 0.38f), Size(u * 0.18f, u * 1.02f), CornerRadius(8f))
            drawRoundRect(Color(0xFF92400E), Offset(cx + u * 0.72f, cy - u * 0.08f), Size(u * 0.18f, u * 0.72f), CornerRadius(8f))
            drawRoundRect(Color(0xFFB45309), Offset(cx - u * 0.86f, cy + u * 0.28f), Size(u * 1.72f, u * 0.24f), CornerRadius(6f))
            drawRoundRect(Color.White, Offset(cx - u * 0.72f, cy + u * 0.04f), Size(u * 1.44f, u * 0.26f), CornerRadius(8f))
            drawRoundRect(Color.White, Offset(cx - u * 0.68f, cy - u * 0.16f), Size(u * 0.44f, u * 0.22f), CornerRadius(12f))
            drawRoundRect(Color(0xFF3B82F6), Offset(cx - u * 0.24f, cy), Size(u * 0.96f, u * 0.30f), CornerRadius(10f))
        }
        // 202: Sofa
        202 -> {
            drawRoundRect(Color(0xFFEA580C), Offset(cx - u * 0.88f, cy - u * 0.36f), Size(u * 1.76f, u * 0.82f), CornerRadius(u * 0.20f))
            drawRoundRect(Color(0xFFF97316), Offset(cx - u * 0.68f, cy + u * 0.04f), Size(u * 1.36f, u * 0.44f), CornerRadius(12f))
            drawRoundRect(Color(0xFFC2410C), Offset(cx - u * 0.94f, cy - u * 0.06f), Size(u * 0.26f, u * 0.62f), CornerRadius(12f))
            drawRoundRect(Color(0xFFC2410C), Offset(cx + u * 0.68f, cy - u * 0.06f), Size(u * 0.26f, u * 0.62f), CornerRadius(12f))
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.76f, cy + u * 0.54f), Size(u * 0.14f, u * 0.20f), CornerRadius(4f))
            drawRoundRect(Color(0xFF78350F), Offset(cx + u * 0.62f, cy + u * 0.54f), Size(u * 0.14f, u * 0.20f), CornerRadius(4f))
        }
        // 203: Chair
        203 -> {
            drawRoundRect(Color(0xFFB45309), Offset(cx - u * 0.42f, cy - u * 0.68f), Size(u * 0.84f, u * 0.76f), CornerRadius(14f))
            drawRoundRect(Color(0xFFD97706), Offset(cx - u * 0.50f, cy + u * 0.04f), Size(u * 1.00f, u * 0.20f), CornerRadius(8f))
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.44f, cy + u * 0.24f), Size(u * 0.14f, u * 0.54f), CornerRadius(4f))
            drawRoundRect(Color(0xFF78350F), Offset(cx + u * 0.30f, cy + u * 0.24f), Size(u * 0.14f, u * 0.54f), CornerRadius(4f))
        }
        // 204: Table
        204 -> {
            drawRoundRect(Color(0xFFB45309), Offset(cx - u * 0.92f, cy - u * 0.22f), Size(u * 1.84f, u * 0.22f), CornerRadius(10f))
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.72f, cy), Size(u * 0.16f, u * 0.76f), CornerRadius(6f))
            drawRoundRect(Color(0xFF78350F), Offset(cx + u * 0.56f, cy), Size(u * 0.16f, u * 0.76f), CornerRadius(6f))
        }
        // 205: Desk
        205 -> {
            drawRoundRect(Color(0xFFD97706), Offset(cx - u * 0.92f, cy - u * 0.30f), Size(u * 1.84f, u * 0.20f), CornerRadius(8f))
            drawRoundRect(Color(0xFFB45309), Offset(cx + u * 0.26f, cy - u * 0.10f), Size(u * 0.58f, u * 0.72f), CornerRadius(8f))
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.80f, cy - u * 0.10f), Size(u * 0.14f, u * 0.72f), CornerRadius(4f))
            drawCircle(Color(0xFFFEF08A), u * 0.05f, Offset(cx + u * 0.55f, cy + u * 0.10f))
            drawCircle(Color(0xFFFEF08A), u * 0.05f, Offset(cx + u * 0.55f, cy + u * 0.42f))
        }
        // 206: Lamp
        206 -> {
            val shade = Path().apply {
                moveTo(cx - u * 0.34f, cy - u * 0.68f); lineTo(cx + u * 0.34f, cy - u * 0.68f)
                lineTo(cx + u * 0.58f, cy - u * 0.06f); lineTo(cx - u * 0.58f, cy - u * 0.06f); close()
            }
            drawPath(shade, Color(0xFFFACC15))
            drawRoundRect(Color(0xFF64748B), Offset(cx - u * 0.08f, cy - u * 0.06f), Size(u * 0.16f, u * 0.68f), CornerRadius(4f))
            drawRoundRect(Color(0xFF475569), Offset(cx - u * 0.36f, cy + u * 0.58f), Size(u * 0.72f, u * 0.16f), CornerRadius(8f))
        }
        // 207: Mirror
        207 -> {
            drawOval(Color(0xFFD97706), Offset(cx - u * 0.58f, cy - u * 0.80f), Size(u * 1.16f, u * 1.56f))
            drawOval(Brush.linearGradient(listOf(Color(0xFFE0F2FE), Color(0xFF7DD3FC), Color.White)), Offset(cx - u * 0.46f, cy - u * 0.68f), Size(u * 0.92f, u * 1.32f))
            drawLine(Color.White.copy(alpha = 0.85f), Offset(cx - u * 0.24f, cy - u * 0.34f), Offset(cx + u * 0.18f, cy + u * 0.14f), 10f, StrokeCap.Round)
        }
        // 208: Clock
        208 -> {
            drawShadedCircle(Offset(cx, cy), u * 0.76f, Color(0xFF93C5FD), Color(0xFF3B82F6), Color(0xFF1E40AF))
            drawCircle(Color.White, u * 0.62f, Offset(cx, cy))
            drawLine(Color(0xFF1E293B), Offset(cx, cy), Offset(cx, cy - u * 0.40f), 8f, StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx, cy), Offset(cx + u * 0.32f, cy + u * 0.12f), 6f, StrokeCap.Round)
            drawCircle(Color(0xFF1E293B), u * 0.06f, Offset(cx, cy))
        }
        // 209: Pillow
        209 -> {
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx - u * 0.82f, cy - u * 0.46f), Size(u * 1.64f, u * 0.94f), CornerRadius(u * 0.34f))
            drawRoundRect(Color(0xFFE0F2FE), Offset(cx - u * 0.72f, cy - u * 0.36f), Size(u * 1.44f, u * 0.74f), CornerRadius(u * 0.28f))
        }
        // 210: Blanket
        210 -> {
            drawRoundRect(Color(0xFFEC4899), Offset(cx - u * 0.82f, cy - u * 0.40f), Size(u * 1.64f, u * 0.84f), CornerRadius(u * 0.18f))
            drawRoundRect(Color(0xFFFBCFE8), Offset(cx - u * 0.82f, cy - u * 0.06f), Size(u * 1.64f, u * 0.20f), CornerRadius(4f))
            drawRoundRect(Color(0xFFDB2777), Offset(cx - u * 0.82f, cy + u * 0.22f), Size(u * 1.64f, u * 0.20f), CornerRadius(8f))
        }
        // 211: Carpet
        211 -> {
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.88f, cy - u * 0.46f), Size(u * 1.76f, u * 0.94f), CornerRadius(12f))
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.68f, cy - u * 0.30f), Size(u * 1.36f, u * 0.62f), CornerRadius(8f), style = Stroke(8f))
            drawOval(Color(0xFFFEF08A), Offset(cx - u * 0.34f, cy - u * 0.18f), Size(u * 0.68f, u * 0.36f))
        }
        // 212: Curtain
        212 -> {
            drawLine(Color(0xFF78350F), Offset(cx - u * 0.92f, cy - u * 0.70f), Offset(cx + u * 0.92f, cy - u * 0.70f), 10f, StrokeCap.Round)
            drawRect(Color(0xFFBAE6FD), Offset(cx - u * 0.60f, cy - u * 0.60f), Size(u * 1.20f, u * 1.15f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.82f, cy - u * 0.64f), Size(u * 0.48f, u * 1.36f), CornerRadius(16f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx + u * 0.34f, cy - u * 0.64f), Size(u * 0.48f, u * 1.36f), CornerRadius(16f))
        }
        // 213: Bookshelf
        213 -> {
            drawRoundRect(Color(0xFF92400E), Offset(cx - u * 0.68f, cy - u * 0.80f), Size(u * 1.36f, u * 1.56f), CornerRadius(12f))
            drawRect(Color(0xFFFEF3C7), Offset(cx - u * 0.56f, cy - u * 0.68f), Size(u * 1.12f, u * 0.56f))
            drawRect(Color(0xFFFEF3C7), Offset(cx - u * 0.56f, cy + u * 0.04f), Size(u * 1.12f, u * 0.56f))
            val bookColors = listOf(Color(0xFFEF4444), Color(0xFF3B82F6), Color(0xFF22C55E), Color(0xFFF59E0B))
            bookColors.forEachIndexed { idx, col ->
                drawRect(col, Offset(cx - u * 0.50f + idx * u * 0.24f, cy - u * 0.60f), Size(u * 0.20f, u * 0.46f))
                drawRect(bookColors[3 - idx], Offset(cx - u * 0.50f + idx * u * 0.24f, cy + u * 0.12f), Size(u * 0.20f, u * 0.46f))
            }
        }
        // 214: Wardrobe
        214 -> {
            drawRoundRect(Color(0xFFB45309), Offset(cx - u * 0.62f, cy - u * 0.80f), Size(u * 1.24f, u * 1.58f), CornerRadius(12f))
            drawLine(Color(0xFF78350F), Offset(cx, cy - u * 0.74f), Offset(cx, cy + u * 0.72f), 6f)
            drawCircle(Color(0xFFFACC15), u * 0.06f, Offset(cx - u * 0.12f, cy))
            drawCircle(Color(0xFFFACC15), u * 0.06f, Offset(cx + u * 0.12f, cy))
        }
        // 215: Window
        215 -> {
            drawRoundRect(Color(0xFF92400E), Offset(cx - u * 0.68f, cy - u * 0.68f), Size(u * 1.36f, u * 1.36f), CornerRadius(12f))
            drawRect(Color(0xFF7DD3FC), Offset(cx - u * 0.56f, cy - u * 0.56f), Size(u * 1.12f, u * 1.12f))
            drawLine(Color(0xFF92400E), Offset(cx, cy - u * 0.62f), Offset(cx, cy + u * 0.62f), 10f)
            drawLine(Color(0xFF92400E), Offset(cx - u * 0.62f, cy), Offset(cx + u * 0.62f, cy), 10f)
        }
        // 216: Door
        216 -> {
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.52f, cy - u * 0.82f), Size(u * 1.04f, u * 1.64f), CornerRadius(12f))
            drawRoundRect(Color(0xFFD97706), Offset(cx - u * 0.42f, cy - u * 0.72f), Size(u * 0.84f, u * 1.52f), CornerRadius(8f))
            drawRoundRect(Color(0xFFB45309), Offset(cx - u * 0.28f, cy - u * 0.54f), Size(u * 0.56f, u * 0.44f), CornerRadius(6f))
            drawCircle(Color(0xFFFACC15), u * 0.08f, Offset(cx + u * 0.28f, cy + u * 0.08f))
        }
        // 217: Stairs
        217 -> {
            for (i in 0..3) {
                val stepW = u * 0.42f
                val sx = cx - u * 0.84f + i * stepW
                val sy = cy + u * 0.42f - i * u * 0.30f
                drawRect(Color(0xFFD97706), Offset(sx, sy), Size(u * 1.68f - i * stepW, u * 0.32f + i * u * 0.30f))
            }
        }
        // 218: Roof
        218 -> {
            drawRect(Color(0xFFFEF3C7), Offset(cx - u * 0.66f, cy - u * 0.04f), Size(u * 1.32f, u * 0.80f))
            val roof = Path().apply {
                moveTo(cx - u * 0.90f, cy); lineTo(cx, cy - u * 0.76f); lineTo(cx + u * 0.90f, cy); close()
            }
            drawPath(roof, Color(0xFFEF4444))
            drawRect(Color(0xFF78350F), Offset(cx + u * 0.34f, cy - u * 0.66f), Size(u * 0.22f, u * 0.44f))
        }
        // 219: Garden
        219 -> {
            drawRect(Color(0xFF22C55E), Offset(cx - u * 0.90f, cy + u * 0.22f), Size(u * 1.80f, u * 0.52f))
            drawFlower(cx - u * 0.46f, cy - u * 0.04f, u * 0.24f, Color(0xFFEC4899))
            drawFlower(cx, cy - u * 0.16f, u * 0.26f, Color(0xFFFACC15))
            drawFlower(cx + u * 0.46f, cy - u * 0.04f, u * 0.24f, Color(0xFF8B5CF6))
        }
        // 220: Garage
        220 -> {
            val roof = Path().apply {
                moveTo(cx - u * 0.88f, cy - u * 0.16f); lineTo(cx, cy - u * 0.72f); lineTo(cx + u * 0.88f, cy - u * 0.16f); close()
            }
            drawPath(roof, Color(0xFF2563EB))
            drawRect(Color(0xFFE2E8F0), Offset(cx - u * 0.78f, cy - u * 0.16f), Size(u * 1.56f, u * 0.90f))
            drawRect(Color(0xFF94A3B8), Offset(cx - u * 0.58f, cy + u * 0.04f), Size(u * 1.16f, u * 0.70f))
            for (dy in listOf(0.20f, 0.38f, 0.56f)) {
                drawLine(Color(0xFF64748B), Offset(cx - u * 0.54f, cy + dy * u), Offset(cx + u * 0.54f, cy + dy * u), 4f)
            }
        }

        // ==================== KITCHEN & OBJECTS (221-240) ====================
        221 -> { // Plate
            drawCircle(Color.White, u * 0.78f, Offset(cx, cy))
            drawCircle(Color(0xFFCBD5E1), u * 0.78f, Offset(cx, cy), style = Stroke(8f))
            drawCircle(Color(0xFF38BDF8), u * 0.54f, Offset(cx, cy), style = Stroke(5f))
        }
        222 -> { // Bowl
            drawArc(Color(0xFF3B82F6), 0f, 180f, true, Offset(cx - u * 0.82f, cy - u * 0.36f), Size(u * 1.64f, u * 1.38f))
            drawOval(Color(0xFF93C5FD), Offset(cx - u * 0.82f, cy - u * 0.50f), Size(u * 1.64f, u * 0.32f))
        }
        223 -> { // Cup
            drawCircle(Color(0xFFEF4444), u * 0.28f, Offset(cx + u * 0.44f, cy + u * 0.08f), style = Stroke(14f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.48f, cy - u * 0.36f), Size(u * 0.90f, u * 0.98f), CornerRadius(u * 0.18f))
            drawOval(Color(0xFFFCA5A5), Offset(cx - u * 0.48f, cy - u * 0.48f), Size(u * 0.90f, u * 0.24f))
        }
        224 -> { // Glass
            val g = Path().apply {
                moveTo(cx - u * 0.48f, cy - u * 0.62f); lineTo(cx + u * 0.48f, cy - u * 0.62f)
                lineTo(cx + u * 0.34f, cy + u * 0.72f); lineTo(cx - u * 0.34f, cy + u * 0.72f); close()
            }
            drawPath(g, Color(0xFFBAE6FD).copy(alpha = 0.75f))
            drawPath(g, Color(0xFF38BDF8), style = Stroke(6f))
        }
        225 -> { // Spoon
            drawOval(Color(0xFF94A3B8), Offset(cx - u * 0.26f, cy - u * 0.82f), Size(u * 0.52f, u * 0.72f))
            drawRoundRect(Color(0xFF64748B), Offset(cx - u * 0.08f, cy - u * 0.14f), Size(u * 0.16f, u * 0.96f), CornerRadius(8f))
        }
        226 -> { // Fork
            for (fx in listOf(-0.20f, 0f, 0.20f)) {
                drawLine(Color(0xFF94A3B8), Offset(cx + fx * u, cy - u * 0.82f), Offset(cx + fx * u, cy - u * 0.22f), 10f, StrokeCap.Round)
            }
            drawRoundRect(Color(0xFF94A3B8), Offset(cx - u * 0.24f, cy - u * 0.28f), Size(u * 0.48f, u * 0.16f), CornerRadius(6f))
            drawRoundRect(Color(0xFF64748B), Offset(cx - u * 0.08f, cy - u * 0.16f), Size(u * 0.16f, u * 0.96f), CornerRadius(8f))
        }
        227 -> { // Knife
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.14f, cy - u * 0.82f), Size(u * 0.28f, u * 0.90f), CornerRadius(u * 0.14f))
            drawRoundRect(Color(0xFF475569), Offset(cx - u * 0.10f, cy + u * 0.04f), Size(u * 0.20f, u * 0.76f), CornerRadius(8f))
        }
        228 -> { // Pot
            drawRoundRect(Color(0xFF64748B), Offset(cx - u * 0.68f, cy - u * 0.26f), Size(u * 1.36f, u * 0.90f), CornerRadius(20f))
            drawRoundRect(Color(0xFF94A3B8), Offset(cx - u * 0.74f, cy - u * 0.40f), Size(u * 1.48f, u * 0.16f), CornerRadius(8f))
            drawCircle(Color(0xFF1E293B), u * 0.12f, Offset(cx, cy - u * 0.48f))
        }
        229 -> { // Pan
            drawRoundRect(Color(0xFF1E293B), Offset(cx + u * 0.26f, cy - u * 0.08f), Size(u * 0.72f, u * 0.18f), CornerRadius(8f))
            drawCircle(Color(0xFF334155), u * 0.56f, Offset(cx - u * 0.22f, cy))
            drawCircle(Color(0xFF475569), u * 0.44f, Offset(cx - u * 0.22f, cy))
        }
        230 -> { // Kettle
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.56f, cy - u * 0.26f), Size(u * 1.12f, u * 0.92f), CornerRadius(u * 0.38f))
            drawArc(Color(0xFF1E293B), 180f, 180f, false, Offset(cx - u * 0.42f, cy - u * 0.74f), Size(u * 0.84f, u * 0.76f), style = Stroke(12f))
            drawLine(Color(0xFFDC2626), Offset(cx - u * 0.48f, cy + u * 0.12f), Offset(cx - u * 0.82f, cy - u * 0.24f), u * 0.14f, StrokeCap.Round)
        }
        231 -> { // Fridge
            drawRoundRect(Color(0xFFE2E8F0), Offset(cx - u * 0.50f, cy - u * 0.82f), Size(u * 1.00f, u * 1.64f), CornerRadius(18f))
            drawLine(Color(0xFF94A3B8), Offset(cx - u * 0.48f, cy - u * 0.18f), Offset(cx + u * 0.48f, cy - u * 0.18f), 6f)
            drawRoundRect(Color(0xFF64748B), Offset(cx + u * 0.28f, cy - u * 0.56f), Size(u * 0.08f, u * 0.26f), CornerRadius(4f))
            drawRoundRect(Color(0xFF64748B), Offset(cx + u * 0.28f, cy), Size(u * 0.08f, u * 0.42f), CornerRadius(4f))
        }
        232 -> { // Oven
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.64f, cy - u * 0.68f), Size(u * 1.28f, u * 1.42f), CornerRadius(14f))
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.46f, cy - u * 0.18f), Size(u * 0.92f, u * 0.72f), CornerRadius(10f))
            drawRoundRect(Color(0xFFFB923C), Offset(cx - u * 0.36f, cy - u * 0.06f), Size(u * 0.72f, u * 0.48f), CornerRadius(8f))
        }
        233 -> { // Toaster
            drawRoundRect(Color(0xFFFDE68A), Offset(cx - u * 0.42f, cy - u * 0.62f), Size(u * 0.34f, u * 0.48f), CornerRadius(12f))
            drawRoundRect(Color(0xFFFDE68A), Offset(cx + u * 0.08f, cy - u * 0.62f), Size(u * 0.34f, u * 0.48f), CornerRadius(12f))
            drawRoundRect(Color(0xFF94A3B8), Offset(cx - u * 0.66f, cy - u * 0.22f), Size(u * 1.32f, u * 0.86f), CornerRadius(20f))
        }
        234 -> { // Blender
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx - u * 0.38f, cy - u * 0.68f), Size(u * 0.76f, u * 0.92f), CornerRadius(14f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.44f, cy + u * 0.20f), Size(u * 0.88f, u * 0.54f), CornerRadius(16f))
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.42f, cy - u * 0.78f), Size(u * 0.84f, u * 0.14f), CornerRadius(6f))
        }
        235 -> { // Napkin
            val nap = Path().apply {
                moveTo(cx - u * 0.66f, cy + u * 0.48f); lineTo(cx + u * 0.66f, cy + u * 0.48f)
                lineTo(cx, cy - u * 0.56f); close()
            }
            drawPath(nap, Color.White)
            drawPath(nap, Color(0xFFCBD5E1), style = Stroke(5f))
        }
        236 -> { // Bottle
            drawRoundRect(Color(0xFF38BDF8), Offset(cx - u * 0.32f, cy - u * 0.28f), Size(u * 0.64f, u * 1.04f), CornerRadius(u * 0.22f))
            drawRoundRect(Color(0xFF7DD3FC), Offset(cx - u * 0.16f, cy - u * 0.68f), Size(u * 0.32f, u * 0.46f), CornerRadius(10f))
            drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.20f, cy - u * 0.80f), Size(u * 0.40f, u * 0.16f), CornerRadius(6f))
        }
        237 -> { // Teapot
            drawCircle(Color(0xFFEC4899), u * 0.54f, Offset(cx, cy + u * 0.10f))
            drawCircle(Color(0xFFDB2777), u * 0.14f, Offset(cx, cy - u * 0.52f))
            drawLine(Color(0xFFEC4899), Offset(cx - u * 0.44f, cy + u * 0.08f), Offset(cx - u * 0.80f, cy - u * 0.24f), u * 0.14f, StrokeCap.Round)
            drawCircle(Color(0xFFDB2777), u * 0.26f, Offset(cx + u * 0.54f, cy + u * 0.08f), style = Stroke(12f))
        }
        238 -> { // Tray
            drawRoundRect(Color(0xFFD97706), Offset(cx - u * 0.88f, cy - u * 0.46f), Size(u * 1.76f, u * 0.92f), CornerRadius(20f))
            drawRoundRect(Color(0xFFFDE68A), Offset(cx - u * 0.74f, cy - u * 0.34f), Size(u * 1.48f, u * 0.68f), CornerRadius(14f))
        }
        239 -> { // Sponge
            rotate(-15f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFF16A34A), Offset(cx - u * 0.68f, cy - u * 0.42f), Size(u * 1.36f, u * 0.24f), CornerRadius(12f))
                drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.68f, cy - u * 0.24f), Size(u * 1.36f, u * 0.62f), CornerRadius(18f))
                drawCircle(Color(0xFFCA8A04), u * 0.07f, Offset(cx - u * 0.32f, cy + u * 0.06f))
                drawCircle(Color(0xFFCA8A04), u * 0.06f, Offset(cx + u * 0.24f, cy + u * 0.14f))
            }
        }
        240 -> { // Broom
            drawLine(Color(0xFFB45309), Offset(cx, cy - u * 0.86f), Offset(cx, cy + u * 0.22f), u * 0.10f, StrokeCap.Round)
            val bristles = Path().apply {
                moveTo(cx - u * 0.22f, cy + u * 0.14f); lineTo(cx + u * 0.22f, cy + u * 0.14f)
                lineTo(cx + u * 0.50f, cy + u * 0.82f); lineTo(cx - u * 0.50f, cy + u * 0.82f); close()
            }
            drawPath(bristles, Color(0xFFFACC15))
        }

        // ==================== SCHOOL & CLASSROOM (241-260) ====================
        241 -> { // Book
            drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.60f, cy - u * 0.72f), Size(u * 1.20f, u * 1.44f), CornerRadius(16f))
            drawRoundRect(Color(0xFF1D4ED8), Offset(cx - u * 0.60f, cy - u * 0.72f), Size(u * 0.22f, u * 1.44f), CornerRadius(8f))
            drawRoundRect(Color(0xFFFEF08A), Offset(cx - u * 0.22f, cy - u * 0.38f), Size(u * 0.64f, u * 0.24f), CornerRadius(6f))
        }
        242 -> { // Notebook
            drawRoundRect(Color(0xFFEC4899), Offset(cx - u * 0.56f, cy - u * 0.72f), Size(u * 1.12f, u * 1.44f), CornerRadius(14f))
            for (i in -2..2) {
                drawCircle(Color(0xFF475569), u * 0.08f, Offset(cx - u * 0.56f, cy + i * u * 0.24f))
            }
        }
        243 -> { // Pencil
            rotate(-35f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFFFB7185), Offset(cx - u * 0.76f, cy - u * 0.16f), Size(u * 0.22f, u * 0.32f), CornerRadius(6f))
                drawRect(Color(0xFFFACC15), Offset(cx - u * 0.54f, cy - u * 0.16f), Size(u * 1.04f, u * 0.32f))
                val tip = Path().apply {
                    moveTo(cx + u * 0.50f, cy - u * 0.16f); lineTo(cx + u * 0.84f, cy); lineTo(cx + u * 0.50f, cy + u * 0.16f); close()
                }
                drawPath(tip, Color(0xFFFED7AA))
            }
        }
        244 -> { // Pen
            rotate(-35f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.72f, cy - u * 0.14f), Size(u * 1.24f, u * 0.28f), CornerRadius(10f))
                val tip = Path().apply {
                    moveTo(cx + u * 0.52f, cy - u * 0.14f); lineTo(cx + u * 0.84f, cy); lineTo(cx + u * 0.52f, cy + u * 0.14f); close()
                }
                drawPath(tip, Color(0xFFCBD5E1))
            }
        }
        245 -> { // Crayon
            rotate(-35f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.72f, cy - u * 0.18f), Size(u * 1.22f, u * 0.36f), CornerRadius(8f))
                drawRect(Color(0xFF1E293B), Offset(cx - u * 0.42f, cy - u * 0.18f), Size(u * 0.14f, u * 0.36f))
                drawRect(Color(0xFF1E293B), Offset(cx + u * 0.18f, cy - u * 0.18f), Size(u * 0.14f, u * 0.36f))
                val tip = Path().apply {
                    moveTo(cx + u * 0.50f, cy - u * 0.16f); lineTo(cx + u * 0.80f, cy); lineTo(cx + u * 0.50f, cy + u * 0.16f); close()
                }
                drawPath(tip, Color(0xFFDC2626))
            }
        }
        246 -> { // Marker
            rotate(-35f, Offset(cx, cy)) {
                drawRoundRect(Color.White, Offset(cx - u * 0.70f, cy - u * 0.20f), Size(u * 1.00f, u * 0.40f), CornerRadius(10f))
                drawRoundRect(Color(0xFF22C55E), Offset(cx + u * 0.26f, cy - u * 0.18f), Size(u * 0.36f, u * 0.36f), CornerRadius(8f))
                drawRoundRect(Color(0xFF16A34A), Offset(cx + u * 0.62f, cy - u * 0.08f), Size(u * 0.16f, u * 0.16f), CornerRadius(4f))
            }
        }
        247 -> { // Eraser
            rotate(-25f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFFF472B6), Offset(cx - u * 0.66f, cy - u * 0.28f), Size(u * 0.88f, u * 0.56f), CornerRadius(14f))
                drawRoundRect(Color(0xFF38BDF8), Offset(cx + u * 0.06f, cy - u * 0.28f), Size(u * 0.60f, u * 0.56f), CornerRadius(12f))
            }
        }
        248 -> { // Ruler
            rotate(-25f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.88f, cy - u * 0.24f), Size(u * 1.76f, u * 0.48f), CornerRadius(10f))
                for (i in -5..5) {
                    val hLine = if (i % 2 == 0) u * 0.22f else u * 0.12f
                    drawLine(Color(0xFF78350F), Offset(cx + i * u * 0.14f, cy - u * 0.24f), Offset(cx + i * u * 0.14f, cy - u * 0.24f + hLine), 4f)
                }
            }
        }
        249 -> { // Scissors
            drawLine(Color(0xFF94A3B8), Offset(cx - u * 0.18f, cy + u * 0.06f), Offset(cx + u * 0.68f, cy - u * 0.56f), u * 0.14f, StrokeCap.Round)
            drawLine(Color(0xFF94A3B8), Offset(cx - u * 0.18f, cy - u * 0.06f), Offset(cx + u * 0.68f, cy + u * 0.56f), u * 0.14f, StrokeCap.Round)
            drawCircle(Color(0xFFEF4444), u * 0.26f, Offset(cx - u * 0.46f, cy - u * 0.30f), style = Stroke(14f))
            drawCircle(Color(0xFFEF4444), u * 0.26f, Offset(cx - u * 0.46f, cy + u * 0.30f), style = Stroke(14f))
        }
        250 -> { // Glue
            drawRoundRect(Color.White, Offset(cx - u * 0.36f, cy - u * 0.28f), Size(u * 0.72f, u * 1.00f), CornerRadius(16f))
            drawRoundRect(Color(0xFF3B82F6), Offset(cx - u * 0.36f, cy - u * 0.04f), Size(u * 0.72f, u * 0.46f), CornerRadius(6f))
            val cap = Path().apply {
                moveTo(cx - u * 0.18f, cy - u * 0.28f); lineTo(cx, cy - u * 0.76f); lineTo(cx + u * 0.18f, cy - u * 0.28f); close()
            }
            drawPath(cap, Color(0xFFF97316))
        }
        251 -> { // Chalkboard
            drawRoundRect(Color(0xFF92400E), Offset(cx - u * 0.88f, cy - u * 0.58f), Size(u * 1.76f, u * 1.16f), CornerRadius(14f))
            drawRoundRect(Color(0xFF166534), Offset(cx - u * 0.76f, cy - u * 0.46f), Size(u * 1.52f, u * 0.92f), CornerRadius(8f))
            drawLine(Color.White, Offset(cx - u * 0.44f, cy - u * 0.12f), Offset(cx + u * 0.36f, cy - u * 0.12f), 6f, StrokeCap.Round)
            drawLine(Color(0xFFFEF08A), Offset(cx - u * 0.44f, cy + u * 0.14f), Offset(cx + u * 0.14f, cy + u * 0.14f), 6f, StrokeCap.Round)
        }
        252 -> { // Globe
            drawShadedCircle(Offset(cx, cy - u * 0.10f), u * 0.58f, Color(0xFF7DD3FC), Color(0xFF0284C7), Color(0xFF0369A1))
            drawCircle(Color(0xFF22C55E), u * 0.22f, Offset(cx - u * 0.20f, cy - u * 0.22f))
            drawCircle(Color(0xFF22C55E), u * 0.20f, Offset(cx + u * 0.22f, cy + u * 0.04f))
            drawArc(Color(0xFFB45309), -60f, 200f, false, Offset(cx - u * 0.68f, cy - u * 0.78f), Size(u * 1.36f, u * 1.36f), style = Stroke(10f, cap = StrokeCap.Round))
            drawRoundRect(Color(0xFF92400E), Offset(cx - u * 0.34f, cy + u * 0.62f), Size(u * 0.68f, u * 0.16f), CornerRadius(8f))
        }
        253 -> { // Calculator
            drawRoundRect(Color(0xFF334155), Offset(cx - u * 0.56f, cy - u * 0.76f), Size(u * 1.12f, u * 1.52f), CornerRadius(18f))
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx - u * 0.42f, cy - u * 0.62f), Size(u * 0.84f, u * 0.32f), CornerRadius(8f))
            for (r in 0..2) {
                for (c in 0..2) {
                    drawRoundRect(Color(0xFFE2E8F0), Offset(cx - u * 0.40f + c * u * 0.29f, cy - u * 0.16f + r * u * 0.28f), Size(u * 0.22f, u * 0.20f), CornerRadius(6f))
                }
            }
        }
        254 -> { // Paintbrush
            rotate(-35f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFFD97706), Offset(cx - u * 0.78f, cy - u * 0.10f), Size(u * 1.06f, u * 0.20f), CornerRadius(8f))
                drawRect(Color(0xFFCBD5E1), Offset(cx + u * 0.26f, cy - u * 0.14f), Size(u * 0.22f, u * 0.28f))
                drawOval(Color(0xFFEF4444), Offset(cx + u * 0.46f, cy - u * 0.20f), Size(u * 0.42f, u * 0.40f))
            }
        }
        255 -> { // Paper
            drawRoundRect(Color.White, Offset(cx - u * 0.56f, cy - u * 0.74f), Size(u * 1.12f, u * 1.48f), CornerRadius(10f))
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.56f, cy - u * 0.74f), Size(u * 1.12f, u * 1.48f), CornerRadius(10f), style = Stroke(4f))
            for (i in -2..2) {
                drawLine(Color(0xFFBAE6FD), Offset(cx - u * 0.40f, cy + i * u * 0.22f), Offset(cx + u * 0.40f, cy + i * u * 0.22f), 4f)
            }
        }
        256 -> { // Folder
            drawRoundRect(Color(0xFFF59E0B), Offset(cx - u * 0.76f, cy - u * 0.58f), Size(u * 0.62f, u * 0.30f), CornerRadius(10f))
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.76f, cy - u * 0.42f), Size(u * 1.52f, u * 1.04f), CornerRadius(14f))
        }
        257 -> { // Stapler
            drawRoundRect(Color(0xFF334155), Offset(cx - u * 0.78f, cy + u * 0.22f), Size(u * 1.56f, u * 0.22f), CornerRadius(8f))
            rotate(-18f, Offset(cx + u * 0.66f, cy + u * 0.22f)) {
                drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.74f, cy - u * 0.08f), Size(u * 1.48f, u * 0.28f), CornerRadius(12f))
            }
        }
        258 -> { // Dictionary
            drawRoundRect(Color(0xFF7C3AED), Offset(cx - u * 0.62f, cy - u * 0.76f), Size(u * 1.24f, u * 1.52f), CornerRadius(16f))
            drawRoundRect(Color(0xFFFDE047), Offset(cx - u * 0.34f, cy - u * 0.42f), Size(u * 0.68f, u * 0.36f), CornerRadius(8f))
        }
        259 -> { // Desk Bell
            drawArc(Color(0xFFFACC15), 180f, 180f, true, Offset(cx - u * 0.68f, cy - u * 0.34f), Size(u * 1.36f, u * 1.20f))
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.76f, cy + u * 0.22f), Size(u * 1.52f, u * 0.22f), CornerRadius(8f))
            drawRoundRect(Color(0xFF94A3B8), Offset(cx - u * 0.14f, cy - u * 0.50f), Size(u * 0.28f, u * 0.18f), CornerRadius(6f))
        }
        260 -> { // Microscope
            drawRoundRect(Color(0xFF1E293B), Offset(cx - u * 0.52f, cy + u * 0.56f), Size(u * 1.04f, u * 0.20f), CornerRadius(10f))
            drawArc(Color(0xFF64748B), -90f, 180f, false, Offset(cx - u * 0.20f, cy - u * 0.40f), Size(u * 0.72f, u * 1.02f), style = Stroke(18f, cap = StrokeCap.Round))
            rotate(-25f, Offset(cx, cy - u * 0.28f)) {
                drawRoundRect(Color(0xFF3B82F6), Offset(cx - u * 0.14f, cy - u * 0.76f), Size(u * 0.28f, u * 0.88f), CornerRadius(8f))
            }
            drawRoundRect(Color(0xFF0F172A), Offset(cx - u * 0.46f, cy + u * 0.24f), Size(u * 0.64f, u * 0.12f), CornerRadius(4f))
        }

        // ==================== TRANSPORTATION (261-280) ====================
        261 -> { // Car
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.58f, cy - u * 0.46f), Size(u * 1.08f, u * 0.48f), CornerRadius(u * 0.18f))
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.92f, cy - u * 0.10f), Size(u * 1.84f, u * 0.48f), CornerRadius(u * 0.18f))
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx - u * 0.44f, cy - u * 0.36f), Size(u * 0.36f, u * 0.24f), CornerRadius(6f))
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx + u * 0.04f, cy - u * 0.36f), Size(u * 0.36f, u * 0.24f), CornerRadius(6f))
            drawWheel(cx - u * 0.50f, cy + u * 0.40f, u * 0.22f)
            drawWheel(cx + u * 0.50f, cy + u * 0.40f, u * 0.22f)
        }
        262 -> { // Bus
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.94f, cy - u * 0.48f), Size(u * 1.88f, u * 0.92f), CornerRadius(u * 0.18f))
            for (wx in listOf(-0.68f, -0.26f, 0.16f, 0.56f)) {
                drawRoundRect(Color(0xFFBAE6FD), Offset(cx + wx * u, cy - u * 0.34f), Size(u * 0.30f, u * 0.32f), CornerRadius(6f))
            }
            drawWheel(cx - u * 0.54f, cy + u * 0.46f, u * 0.22f)
            drawWheel(cx + u * 0.54f, cy + u * 0.46f, u * 0.22f)
        }
        263 -> { // Train
            drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.88f, cy - u * 0.34f), Size(u * 1.76f, u * 0.72f), CornerRadius(14f))
            drawRoundRect(Color(0xFF1D4ED8), Offset(cx + u * 0.20f, cy - u * 0.62f), Size(u * 0.68f, u * 0.44f), CornerRadius(10f))
            drawRect(Color(0xFF1E293B), Offset(cx - u * 0.72f, cy - u * 0.68f), Size(u * 0.22f, u * 0.36f))
            drawWheel(cx - u * 0.52f, cy + u * 0.42f, u * 0.20f)
            drawWheel(cx, cy + u * 0.42f, u * 0.20f)
            drawWheel(cx + u * 0.52f, cy + u * 0.42f, u * 0.20f)
        }
        264 -> { // Airplane
            rotate(-12f, Offset(cx, cy)) {
                val wing = Path().apply {
                    moveTo(cx - u * 0.18f, cy); lineTo(cx + u * 0.12f, cy - u * 0.76f)
                    lineTo(cx + u * 0.34f, cy - u * 0.76f); lineTo(cx + u * 0.18f, cy); close()
                }
                drawPath(wing, Color(0xFF2563EB))
                drawRoundRect(Color.White, Offset(cx - u * 0.86f, cy - u * 0.16f), Size(u * 1.72f, u * 0.34f), CornerRadius(u * 0.17f))
                drawCircle(Color(0xFF38BDF8), u * 0.06f, Offset(cx - u * 0.36f, cy))
                drawCircle(Color(0xFF38BDF8), u * 0.06f, Offset(cx - u * 0.12f, cy))
                drawCircle(Color(0xFF38BDF8), u * 0.06f, Offset(cx + u * 0.12f, cy))
                drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.86f, cy - u * 0.46f), Size(u * 0.24f, u * 0.34f), CornerRadius(8f))
            }
        }
        265 -> { // Helicopter
            drawLine(Color(0xFF1E293B), Offset(cx - u * 0.74f, cy - u * 0.54f), Offset(cx + u * 0.74f, cy - u * 0.54f), 10f, StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx, cy - u * 0.54f), Offset(cx, cy - u * 0.28f), 10f)
            drawRoundRect(Color(0xFF22C55E), Offset(cx - u * 0.90f, cy - u * 0.12f), Size(u * 0.74f, u * 0.18f), CornerRadius(8f))
            drawOval(Color(0xFF16A34A), Offset(cx - u * 0.34f, cy - u * 0.32f), Size(u * 1.04f, u * 0.72f))
            drawOval(Color(0xFFBAE6FD), Offset(cx + u * 0.08f, cy - u * 0.22f), Size(u * 0.52f, u * 0.36f))
            drawLine(Color(0xFF475569), Offset(cx - u * 0.28f, cy + u * 0.54f), Offset(cx + u * 0.64f, cy + u * 0.54f), 10f, StrokeCap.Round)
        }
        266 -> { // Bicycle
            drawCircle(Color(0xFF1E293B), u * 0.34f, Offset(cx - u * 0.54f, cy + u * 0.26f), style = Stroke(12f))
            drawCircle(Color(0xFF1E293B), u * 0.34f, Offset(cx + u * 0.54f, cy + u * 0.26f), style = Stroke(12f))
            drawLine(Color(0xFFEF4444), Offset(cx - u * 0.54f, cy + u * 0.26f), Offset(cx - u * 0.04f, cy + u * 0.26f), 10f, StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx - u * 0.04f, cy + u * 0.26f), Offset(cx + u * 0.30f, cy - u * 0.22f), 10f, StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx + u * 0.30f, cy - u * 0.22f), Offset(cx + u * 0.54f, cy + u * 0.26f), 10f, StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx - u * 0.28f, cy - u * 0.24f), Offset(cx + u * 0.30f, cy - u * 0.22f), 10f, StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx - u * 0.54f, cy + u * 0.26f), Offset(cx - u * 0.28f, cy - u * 0.24f), 10f, StrokeCap.Round)
        }
        267 -> { // Motorcycle
            drawWheel(cx - u * 0.54f, cy + u * 0.32f, u * 0.28f)
            drawWheel(cx + u * 0.54f, cy + u * 0.32f, u * 0.28f)
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.44f, cy - u * 0.14f), Size(u * 0.88f, u * 0.38f), CornerRadius(18f))
            drawLine(Color(0xFF1E293B), Offset(cx + u * 0.54f, cy + u * 0.32f), Offset(cx + u * 0.28f, cy - u * 0.44f), 14f, StrokeCap.Round)
        }
        268 -> { // Truck
            drawRoundRect(Color(0xFF10B981), Offset(cx - u * 0.90f, cy - u * 0.46f), Size(u * 1.12f, u * 0.84f), CornerRadius(12f))
            drawRoundRect(Color(0xFF3B82F6), Offset(cx + u * 0.24f, cy - u * 0.22f), Size(u * 0.64f, u * 0.60f), CornerRadius(14f))
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx + u * 0.42f, cy - u * 0.12f), Size(u * 0.34f, u * 0.24f), CornerRadius(6f))
            drawWheel(cx - u * 0.54f, cy + u * 0.44f, u * 0.22f)
            drawWheel(cx + u * 0.54f, cy + u * 0.44f, u * 0.22f)
        }
        269 -> { // Boat
            val sail = Path().apply {
                moveTo(cx, cy - u * 0.78f); lineTo(cx + u * 0.54f, cy + u * 0.08f); lineTo(cx, cy + u * 0.08f); close()
            }
            drawPath(sail, Color.White)
            drawLine(Color(0xFF78350F), Offset(cx, cy - u * 0.80f), Offset(cx, cy + u * 0.18f), 10f)
            val hull = Path().apply {
                moveTo(cx - u * 0.80f, cy + u * 0.18f); lineTo(cx + u * 0.80f, cy + u * 0.18f)
                lineTo(cx + u * 0.54f, cy + u * 0.58f); lineTo(cx - u * 0.54f, cy + u * 0.58f); close()
            }
            drawPath(hull, Color(0xFFEF4444))
        }
        270 -> { // Ship
            drawRect(Color(0xFF1E293B), Offset(cx - u * 0.12f, cy - u * 0.72f), Size(u * 0.22f, u * 0.34f))
            drawRoundRect(Color.White, Offset(cx - u * 0.54f, cy - u * 0.42f), Size(u * 1.08f, u * 0.52f), CornerRadius(10f))
            val hull = Path().apply {
                moveTo(cx - u * 0.88f, cy + u * 0.10f); lineTo(cx + u * 0.88f, cy + u * 0.10f)
                lineTo(cx + u * 0.64f, cy + u * 0.62f); lineTo(cx - u * 0.64f, cy + u * 0.62f); close()
            }
            drawPath(hull, Color(0xFF2563EB))
        }
        271 -> { // Submarine
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.18f, cy - u * 0.56f), Size(u * 0.36f, u * 0.40f), CornerRadius(10f))
            drawOval(Color(0xFFFACC15), Offset(cx - u * 0.82f, cy - u * 0.26f), Size(u * 1.64f, u * 0.72f))
            for (dx in listOf(-0.34f, 0f, 0.34f)) {
                drawCircle(Color(0xFFBAE6FD), u * 0.12f, Offset(cx + dx * u, cy + u * 0.10f))
            }
        }
        272 -> { // Ambulance
            drawRoundRect(Color.White, Offset(cx - u * 0.88f, cy - u * 0.46f), Size(u * 1.76f, u * 0.86f), CornerRadius(18f))
            drawRect(Color(0xFFEF4444), Offset(cx - u * 0.34f, cy - u * 0.26f), Size(u * 0.14f, u * 0.44f))
            drawRect(Color(0xFFEF4444), Offset(cx - u * 0.49f, cy - u * 0.11f), Size(u * 0.44f, u * 0.14f))
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx + u * 0.38f, cy - u * 0.30f), Size(u * 0.38f, u * 0.28f), CornerRadius(6f))
            drawWheel(cx - u * 0.50f, cy + u * 0.42f, u * 0.22f)
            drawWheel(cx + u * 0.50f, cy + u * 0.42f, u * 0.22f)
        }
        273 -> { // Fire Truck
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.90f, cy - u * 0.38f), Size(u * 1.80f, u * 0.78f), CornerRadius(16f))
            drawRoundRect(Color(0xFFE2E8F0), Offset(cx - u * 0.80f, cy - u * 0.54f), Size(u * 1.12f, u * 0.16f), CornerRadius(6f))
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx + u * 0.38f, cy - u * 0.24f), Size(u * 0.38f, u * 0.28f), CornerRadius(6f))
            drawWheel(cx - u * 0.52f, cy + u * 0.42f, u * 0.22f)
            drawWheel(cx + u * 0.52f, cy + u * 0.42f, u * 0.22f)
        }
        274 -> { // Tractor
            drawRoundRect(Color(0xFF16A34A), Offset(cx - u * 0.56f, cy - u * 0.54f), Size(u * 0.64f, u * 0.62f), CornerRadius(10f))
            drawRoundRect(Color(0xFF22C55E), Offset(cx - u * 0.12f, cy - u * 0.18f), Size(u * 0.86f, u * 0.48f), CornerRadius(12f))
            drawWheel(cx - u * 0.44f, cy + u * 0.32f, u * 0.36f)
            drawWheel(cx + u * 0.52f, cy + u * 0.46f, u * 0.22f)
        }
        275 -> { // Scooter
            drawRoundRect(Color(0xFF8B5CF6), Offset(cx - u * 0.56f, cy + u * 0.24f), Size(u * 1.08f, u * 0.16f), CornerRadius(8f))
            drawLine(Color(0xFF7C3AED), Offset(cx + u * 0.42f, cy + u * 0.28f), Offset(cx + u * 0.28f, cy - u * 0.62f), 12f, StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx + u * 0.14f, cy - u * 0.62f), Offset(cx + u * 0.44f, cy - u * 0.62f), 12f, StrokeCap.Round)
            drawWheel(cx - u * 0.48f, cy + u * 0.48f, u * 0.16f)
            drawWheel(cx + u * 0.48f, cy + u * 0.48f, u * 0.16f)
        }
        276 -> { // Hot Air Balloon
            drawLine(Color(0xFF78350F), Offset(cx - u * 0.24f, cy + u * 0.24f), Offset(cx - u * 0.18f, cy + u * 0.52f), 5f)
            drawLine(Color(0xFF78350F), Offset(cx + u * 0.24f, cy + u * 0.24f), Offset(cx + u * 0.18f, cy + u * 0.52f), 5f)
            drawRoundRect(Color(0xFFB45309), Offset(cx - u * 0.22f, cy + u * 0.50f), Size(u * 0.44f, u * 0.32f), CornerRadius(8f))
            drawShadedCircle(Offset(cx, cy - u * 0.24f), u * 0.62f, Color(0xFFFDA4AF), Color(0xFFEF4444), Color(0xFFBE123C))
            drawOval(Color(0xFFFACC15), Offset(cx - u * 0.24f, cy - u * 0.86f), Size(u * 0.48f, u * 1.24f))
        }
        277 -> { // Rocket
            val flame = Path().apply {
                moveTo(cx - u * 0.18f, cy + u * 0.48f); lineTo(cx, cy + u * 0.92f); lineTo(cx + u * 0.18f, cy + u * 0.48f); close()
            }
            drawPath(flame, Color(0xFFF97316))
            drawOval(Color.White, Offset(cx - u * 0.32f, cy - u * 0.78f), Size(u * 0.64f, u * 1.32f))
            drawCircle(Color(0xFF38BDF8), u * 0.16f, Offset(cx, cy - u * 0.14f))
        }
        278 -> { // Tram
            drawRoundRect(Color(0xFF10B981), Offset(cx - u * 0.86f, cy - u * 0.44f), Size(u * 1.72f, u * 0.88f), CornerRadius(18f))
            drawLine(Color(0xFF334155), Offset(cx, cy - u * 0.44f), Offset(cx + u * 0.18f, cy - u * 0.72f), 8f)
            for (wx in listOf(-0.62f, -0.14f, 0.34f)) {
                drawRoundRect(Color(0xFFBAE6FD), Offset(cx + wx * u, cy - u * 0.28f), Size(u * 0.34f, u * 0.34f), CornerRadius(6f))
            }
            drawWheel(cx - u * 0.48f, cy + u * 0.48f, u * 0.18f)
            drawWheel(cx + u * 0.48f, cy + u * 0.48f, u * 0.18f)
        }
        279 -> { // Skateboard
            rotate(-15f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFFF97316), Offset(cx - u * 0.86f, cy - u * 0.10f), Size(u * 1.72f, u * 0.22f), CornerRadius(14f))
                drawWheel(cx - u * 0.50f, cy + u * 0.24f, u * 0.16f)
                drawWheel(cx + u * 0.50f, cy + u * 0.24f, u * 0.16f)
            }
        }
        280 -> { // Canoe
            val canoe = Path().apply {
                moveTo(cx - u * 0.90f, cy); quadraticTo(cx, cy + u * 0.64f, cx + u * 0.90f, cy)
                quadraticTo(cx, cy + u * 0.14f, cx - u * 0.90f, cy); close()
            }
            drawPath(canoe, Color(0xFFB45309))
            drawLine(Color(0xFF78350F), Offset(cx - u * 0.20f, cy - u * 0.40f), Offset(cx + u * 0.28f, cy + u * 0.52f), 8f, StrokeCap.Round)
        }

        // ==================== NATURE & WEATHER (281-300) ====================
        281 -> { // Sun
            drawShadedCircle(Offset(cx, cy), u * 0.56f, Color(0xFFFEF9C3), Color(0xFFFACC15), Color(0xFFF59E0B))
            for (i in 0 until 8) {
                rotate(i * 45f, Offset(cx, cy)) {
                    drawLine(Color(0xFFFACC15), Offset(cx, cy - u * 0.68f), Offset(cx, cy - u * 0.88f), 14f, StrokeCap.Round)
                }
            }
        }
        282 -> { // Moon
            drawCircle(Color(0xFFFEF08A), u * 0.66f, Offset(cx, cy))
            drawCircle(Color(0xFF1E1B4B), u * 0.56f, Offset(cx + u * 0.28f, cy - u * 0.14f))
        }
        283 -> drawFivePointStar(cx, cy, u * 0.82f, u * 0.36f, Color(0xFFFACC15))
        284 -> drawCloudShape(cx, cy, u * 0.68f, Color.White)
        285 -> { // Rain
            drawCloudShape(cx, cy - u * 0.22f, u * 0.58f, Color(0xFFCBD5E1))
            for (dx in listOf(-0.36f, 0f, 0.36f)) {
                drawLine(Color(0xFF0EA5E9), Offset(cx + dx * u, cy + u * 0.24f), Offset(cx + dx * u - u * 0.10f, cy + u * 0.58f), 12f, StrokeCap.Round)
            }
        }
        286 -> { // Rainbow
            val colors = listOf(Color(0xFFEF4444), Color(0xFFF97316), Color(0xFFFACC15), Color(0xFF22C55E), Color(0xFF3B82F6), Color(0xFF8B5CF6))
            colors.forEachIndexed { idx, col ->
                val inset = idx * u * 0.11f
                drawArc(col, 180f, 180f, false, Offset(cx - u * 0.86f + inset, cy - u * 0.56f + inset), Size((u * 0.86f - inset) * 2f, (u * 0.86f - inset) * 2f), style = Stroke(u * 0.11f))
            }
        }
        287 -> { // Snow
            for (i in 0..2) {
                rotate(i * 60f, Offset(cx, cy)) {
                    drawLine(Color(0xFF38BDF8), Offset(cx, cy - u * 0.72f), Offset(cx, cy + u * 0.72f), 12f, StrokeCap.Round)
                }
            }
            drawCircle(Color.White, u * 0.18f, Offset(cx, cy))
        }
        288 -> { // Wind
            for (dy in listOf(-0.24f, 0.06f, 0.34f)) {
                drawLine(Color(0xFF38BDF8), Offset(cx - u * 0.74f, cy + dy * u), Offset(cx + u * 0.56f, cy + dy * u), 14f, StrokeCap.Round)
            }
        }
        289 -> { // Storm
            drawCloudShape(cx, cy - u * 0.24f, u * 0.60f, Color(0xFF475569))
            val bolt = Path().apply {
                moveTo(cx + u * 0.08f, cy + u * 0.08f); lineTo(cx - u * 0.22f, cy + u * 0.44f)
                lineTo(cx + u * 0.04f, cy + u * 0.44f); lineTo(cx - u * 0.14f, cy + u * 0.84f)
                lineTo(cx + u * 0.28f, cy + u * 0.34f); lineTo(cx, cy + u * 0.34f); close()
            }
            drawPath(bolt, Color(0xFFFACC15))
        }
        290 -> { // Lightning
            val bolt = Path().apply {
                moveTo(cx + u * 0.18f, cy - u * 0.82f); lineTo(cx - u * 0.42f, cy + u * 0.06f)
                lineTo(cx, cy + u * 0.06f); lineTo(cx - u * 0.22f, cy + u * 0.84f)
                lineTo(cx + u * 0.44f, cy - u * 0.12f); lineTo(cx + u * 0.04f, cy - u * 0.12f); close()
            }
            drawPath(bolt, Color(0xFFFACC15))
        }
        291 -> { // Tree
            drawRoundRect(Color(0xFF78350F), Offset(cx - u * 0.18f, cy + u * 0.12f), Size(u * 0.36f, u * 0.76f), CornerRadius(10f))
            drawShadedCircle(Offset(cx - u * 0.36f, cy - u * 0.10f), u * 0.44f, Color(0xFF86EFAC), Color(0xFF22C55E), Color(0xFF15803D))
            drawShadedCircle(Offset(cx + u * 0.36f, cy - u * 0.10f), u * 0.44f, Color(0xFF86EFAC), Color(0xFF22C55E), Color(0xFF15803D))
            drawShadedCircle(Offset(cx, cy - u * 0.42f), u * 0.52f, Color(0xFFBBF7D0), Color(0xFF4ADE80), Color(0xFF16A34A))
        }
        292 -> drawFlower(cx, cy, u * 0.45f, Color(0xFFEC4899))
        293 -> drawLeaf(cx - u * 0.48f, cy + u * 0.18f, u * 1.12f, -25f, Color(0xFF22C55E))
        294 -> { // Grass
            for (dx in listOf(-0.42f, -0.18f, 0.06f, 0.30f)) {
                drawLeaf(cx + dx * u, cy + u * 0.62f, u * 0.92f, -90f + dx * 35f, Color(0xFF16A34A))
            }
        }
        295 -> { // Mountain
            val m1 = Path().apply { moveTo(cx - u * 0.92f, cy + u * 0.68f); lineTo(cx - u * 0.12f, cy - u * 0.68f); lineTo(cx + u * 0.68f, cy + u * 0.68f); close() }
            drawPath(m1, Color(0xFF64748B))
            val cap = Path().apply { moveTo(cx - u * 0.36f, cy - u * 0.28f); lineTo(cx - u * 0.12f, cy - u * 0.68f); lineTo(cx + u * 0.12f, cy - u * 0.28f); close() }
            drawPath(cap, Color.White)
        }
        296 -> { // River
            val river = Path().apply {
                moveTo(cx - u * 0.20f, cy - u * 0.68f)
                cubicTo(cx + u * 0.56f, cy - u * 0.18f, cx - u * 0.68f, cy + u * 0.24f, cx + u * 0.20f, cy + u * 0.80f)
            }
            drawPath(river, Color(0xFF0EA5E9), style = Stroke(width = u * 0.42f, cap = StrokeCap.Round))
        }
        297 -> { // Lake
            drawOval(Color(0xFF0284C7), Offset(cx - u * 0.88f, cy - u * 0.26f), Size(u * 1.76f, u * 0.86f))
            drawOval(Color(0xFF38BDF8), Offset(cx - u * 0.66f, cy - u * 0.14f), Size(u * 1.32f, u * 0.54f))
        }
        298 -> { // Forest
            for (dx in listOf(-0.48f, 0.48f, 0f)) {
                drawRect(Color(0xFF78350F), Offset(cx + dx * u - u * 0.08f, cy + u * 0.24f), Size(u * 0.16f, u * 0.44f))
                val pine = Path().apply {
                    moveTo(cx + dx * u - u * 0.34f, cy + u * 0.32f); lineTo(cx + dx * u, cy - u * 0.54f); lineTo(cx + dx * u + u * 0.34f, cy + u * 0.32f); close()
                }
                drawPath(pine, Color(0xFF15803D))
            }
        }
        299 -> { // Volcano
            val cone = Path().apply {
                moveTo(cx - u * 0.88f, cy + u * 0.72f); lineTo(cx - u * 0.24f, cy - u * 0.36f)
                lineTo(cx + u * 0.24f, cy - u * 0.36f); lineTo(cx + u * 0.88f, cy + u * 0.72f); close()
            }
            drawPath(cone, Color(0xFF78350F))
            drawCircle(Color(0xFFEF4444), u * 0.24f, Offset(cx, cy - u * 0.42f))
            drawCircle(Color(0xFFF97316), u * 0.16f, Offset(cx - u * 0.20f, cy - u * 0.62f))
            drawCircle(Color(0xFFFACC15), u * 0.14f, Offset(cx + u * 0.18f, cy - u * 0.66f))
        }
        300 -> { // Waterfall
            drawRect(Color(0xFF64748B), Offset(cx - u * 0.86f, cy - u * 0.58f), Size(u * 1.72f, u * 1.24f))
            drawRect(Color(0xFF38BDF8), Offset(cx - u * 0.36f, cy - u * 0.58f), Size(u * 0.72f, u * 1.24f))
            drawOval(Color(0xFFBAE6FD), Offset(cx - u * 0.68f, cy + u * 0.42f), Size(u * 1.36f, u * 0.38f))
        }
        else -> drawShadedCircle(Offset(cx, cy), u * 0.6f, Color.White, Color(0xFFCBD5E1), Color(0xFF94A3B8))
    }
}

fun DrawScope.drawFlower(cx: Float, cy: Float, r: Float, petalColor: Color) {
    drawLine(Color(0xFF16A34A), Offset(cx, cy), Offset(cx, cy + r * 1.6f), 10f, StrokeCap.Round)
    for (i in 0 until 6) {
        val a = (i * 60.0) * kotlin.math.PI / 180.0
        drawCircle(petalColor, r * 0.55f, Offset(cx + (r * 0.78f * kotlin.math.cos(a)).toFloat(), cy + (r * 0.78f * kotlin.math.sin(a)).toFloat()))
    }
    drawCircle(Color(0xFFFACC15), r * 0.45f, Offset(cx, cy))
}
