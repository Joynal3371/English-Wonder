package com.example.ui.artwork

import android.graphics.Paint
import android.graphics.Typeface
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
import androidx.compose.ui.graphics.nativeCanvas
import com.example.model.WordItem
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawSpaceMathFeelingsArtwork(word: WordItem) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.50f
    val u = minOf(w, h) * 0.36f

    when {
        word.id in 301..320 -> drawBackdrop(BackdropType.SPACE)
        else -> drawBackdrop(BackdropType.STUDIO_WARM)
    }

    when (word.id) {
        // ==================== SPACE & ASTRONOMY (301-320) ====================
        301 -> { // Planet
            drawShadedCircle(Offset(cx, cy), u * 0.68f, Color(0xFFA78BFA), Color(0xFF7C3AED), Color(0xFF4C1D95))
            drawCircle(Color(0xFFC4B5FD), u * 0.16f, Offset(cx - u * 0.24f, cy - u * 0.18f))
            drawCircle(Color(0xFF5B21B6), u * 0.12f, Offset(cx + u * 0.24f, cy + u * 0.22f))
        }
        302 -> { // Earth
            drawShadedCircle(Offset(cx, cy), u * 0.72f, Color(0xFF7DD3FC), Color(0xFF0284C7), Color(0xFF1E3A8A))
            drawOval(Color(0xFF22C55E), Offset(cx - u * 0.44f, cy - u * 0.34f), Size(u * 0.52f, u * 0.56f))
            drawOval(Color(0xFF16A34A), Offset(cx + u * 0.08f, cy - u * 0.10f), Size(u * 0.46f, u * 0.48f))
            drawOval(Color.White.copy(alpha = 0.65f), Offset(cx - u * 0.18f, cy - u * 0.62f), Size(u * 0.44f, u * 0.16f))
        }
        303 -> { // Mars
            drawShadedCircle(Offset(cx, cy), u * 0.70f, Color(0xFFFCA5A5), Color(0xFFEA580C), Color(0xFF9A3412))
            drawCircle(Color(0xFF9A3412), u * 0.14f, Offset(cx - u * 0.26f, cy + u * 0.14f))
            drawCircle(Color(0xFF7C2D12), u * 0.10f, Offset(cx + u * 0.24f, cy - u * 0.22f))
        }
        304 -> { // Jupiter
            drawShadedCircle(Offset(cx, cy), u * 0.76f, Color(0xFFFDE68A), Color(0xFFD97706), Color(0xFF92400E))
            drawRoundRect(Color(0xFFB45309).copy(alpha = 0.7f), Offset(cx - u * 0.68f, cy - u * 0.22f), Size(u * 1.36f, u * 0.14f), CornerRadius(8f))
            drawRoundRect(Color(0xFFFEF3C7).copy(alpha = 0.65f), Offset(cx - u * 0.72f, cy + u * 0.02f), Size(u * 1.44f, u * 0.14f), CornerRadius(8f))
            drawOval(Color(0xFFDC2626), Offset(cx + u * 0.10f, cy + u * 0.22f), Size(u * 0.34f, u * 0.20f))
        }
        305 -> { // Saturn
            drawShadedCircle(Offset(cx, cy), u * 0.56f, Color(0xFFFEF08A), Color(0xFFEAB308), Color(0xFFA16207))
            rotate(-20f, Offset(cx, cy)) {
                drawOval(Color(0xFFFDE68A), Offset(cx - u * 1.02f, cy - u * 0.20f), Size(u * 2.04f, u * 0.42f), style = Stroke(18f))
                drawOval(Color(0xFFF59E0B), Offset(cx - u * 0.88f, cy - u * 0.14f), Size(u * 1.76f, u * 0.30f), style = Stroke(10f))
            }
        }
        306 -> { // Telescope
            drawLine(Color(0xFF94A3B8), Offset(cx, cy + u * 0.08f), Offset(cx - u * 0.44f, cy + u * 0.82f), 12f, StrokeCap.Round)
            drawLine(Color(0xFF94A3B8), Offset(cx, cy + u * 0.08f), Offset(cx + u * 0.44f, cy + u * 0.82f), 12f, StrokeCap.Round)
            rotate(-28f, Offset(cx, cy - u * 0.06f)) {
                drawRoundRect(Color(0xFF38BDF8), Offset(cx - u * 0.68f, cy - u * 0.24f), Size(u * 1.24f, u * 0.36f), CornerRadius(12f))
                drawRoundRect(Color(0xFFFACC15), Offset(cx + u * 0.48f, cy - u * 0.28f), Size(u * 0.22f, u * 0.44f), CornerRadius(8f))
            }
        }
        307 -> { // Astronaut
            drawRoundRect(Color.White, Offset(cx - u * 0.44f, cy + u * 0.14f), Size(u * 0.88f, u * 0.66f), CornerRadius(u * 0.24f))
            drawShadedCircle(Offset(cx, cy - u * 0.22f), u * 0.48f, Color.White, Color(0xFFF1F5F9), Color(0xFFCBD5E1))
            drawOval(Color(0xFF0EA5E9), Offset(cx - u * 0.34f, cy - u * 0.42f), Size(u * 0.68f, u * 0.40f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.20f, cy + u * 0.32f), Size(u * 0.40f, u * 0.24f), CornerRadius(6f))
        }
        308 -> { // Spaceship
            drawOval(Color(0xFF38BDF8), Offset(cx - u * 0.42f, cy - u * 0.44f), Size(u * 0.84f, u * 0.56f))
            drawOval(Color(0xFF94A3B8), Offset(cx - u * 0.88f, cy - u * 0.12f), Size(u * 1.76f, u * 0.46f))
            for (dx in listOf(-0.46f, 0f, 0.46f)) {
                drawCircle(Color(0xFFFACC15), u * 0.09f, Offset(cx + dx * u, cy + u * 0.10f))
            }
        }
        309 -> { // Galaxy
            for (r in listOf(0.84f, 0.60f, 0.36f)) {
                drawCircle(Color(0xFFA855F7).copy(alpha = 0.45f), u * r, Offset(cx, cy), style = Stroke(18f))
            }
            drawShadedCircle(Offset(cx, cy), u * 0.26f, Color.White, Color(0xFFFEF08A), Color(0xFFF59E0B))
        }
        310 -> { // Comet
            val tail = Path().apply {
                moveTo(cx - u * 0.24f, cy + u * 0.22f); lineTo(cx + u * 0.88f, cy - u * 0.66f); lineTo(cx + u * 0.44f, cy - u * 0.02f); close()
            }
            drawPath(tail, Brush.linearGradient(listOf(Color(0xFF38BDF8), Color.Transparent)))
            drawShadedCircle(Offset(cx - u * 0.28f, cy + u * 0.24f), u * 0.36f, Color(0xFFE0F2FE), Color(0xFF7DD3FC), Color(0xFF0284C7))
        }
        311 -> { // Meteor
            val streak = Path().apply {
                moveTo(cx - u * 0.28f, cy + u * 0.26f); lineTo(cx + u * 0.88f, cy - u * 0.72f); lineTo(cx + u * 0.34f, cy + u * 0.08f); close()
            }
            drawPath(streak, Color(0xFFF97316))
            drawShadedCircle(Offset(cx - u * 0.28f, cy + u * 0.26f), u * 0.32f, Color(0xFFCBD5E1), Color(0xFF64748B), Color(0xFF334155))
        }
        312 -> { // Asteroid
            drawShadedCircle(Offset(cx, cy), u * 0.66f, Color(0xFFCBD5E1), Color(0xFF94A3B8), Color(0xFF475569))
            drawCircle(Color(0xFF475569), u * 0.16f, Offset(cx - u * 0.26f, cy - u * 0.18f))
            drawCircle(Color(0xFF475569), u * 0.12f, Offset(cx + u * 0.24f, cy + u * 0.22f))
        }
        313 -> { // Satellite
            drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.92f, cy - u * 0.24f), Size(u * 0.56f, u * 0.48f), CornerRadius(8f))
            drawRoundRect(Color(0xFF2563EB), Offset(cx + u * 0.36f, cy - u * 0.24f), Size(u * 0.56f, u * 0.48f), CornerRadius(8f))
            drawRoundRect(Color(0xFFE2E8F0), Offset(cx - u * 0.28f, cy - u * 0.34f), Size(u * 0.56f, u * 0.68f), CornerRadius(12f))
            drawCircle(Color(0xFFFACC15), u * 0.12f, Offset(cx, cy + u * 0.48f))
        }
        314 -> { // Crater
            drawShadedCircle(Offset(cx, cy), u * 0.74f, Color(0xFFF1F5F9), Color(0xFFCBD5E1), Color(0xFF64748B))
            drawOval(Color(0xFF64748B), Offset(cx - u * 0.42f, cy - u * 0.20f), Size(u * 0.84f, u * 0.44f))
            drawOval(Color(0xFF94A3B8), Offset(cx - u * 0.34f, cy - u * 0.14f), Size(u * 0.68f, u * 0.32f))
        }
        315 -> { // Orbit
            drawCircle(Color(0xFF38BDF8), u * 0.76f, Offset(cx, cy), style = Stroke(6f))
            drawShadedCircle(Offset(cx, cy), u * 0.34f, Color(0xFFFEF08A), Color(0xFFFACC15), Color(0xFFF59E0B))
            drawCircle(Color(0xFF3B82F6), u * 0.16f, Offset(cx + u * 0.76f, cy))
        }
        316 -> { // Nebula
            drawCircle(Color(0xFFEC4899).copy(alpha = 0.55f), u * 0.62f, Offset(cx - u * 0.18f, cy - u * 0.08f))
            drawCircle(Color(0xFF8B5CF6).copy(alpha = 0.55f), u * 0.58f, Offset(cx + u * 0.20f, cy + u * 0.10f))
            drawFivePointStar(cx, cy, u * 0.28f, u * 0.12f, Color.White)
        }
        317 -> { // Eclipse
            drawCircle(Color(0xFFFACC15), u * 0.66f, Offset(cx, cy))
            drawCircle(Color(0xFF0F172A), u * 0.60f, Offset(cx + u * 0.08f, cy))
        }
        318 -> { // Space Station
            drawRoundRect(Color(0xFF3B82F6), Offset(cx - u * 0.90f, cy - u * 0.56f), Size(u * 0.34f, u * 1.12f), CornerRadius(6f))
            drawRoundRect(Color(0xFF3B82F6), Offset(cx + u * 0.56f, cy - u * 0.56f), Size(u * 0.34f, u * 1.12f), CornerRadius(6f))
            drawRoundRect(Color(0xFFE2E8F0), Offset(cx - u * 0.64f, cy - u * 0.16f), Size(u * 1.28f, u * 0.32f), CornerRadius(12f))
            drawRoundRect(Color.White, Offset(cx - u * 0.22f, cy - u * 0.44f), Size(u * 0.44f, u * 0.88f), CornerRadius(12f))
        }
        319 -> { // Moon Rover
            drawRoundRect(Color(0xFFE2E8F0), Offset(cx - u * 0.62f, cy - u * 0.24f), Size(u * 1.24f, u * 0.44f), CornerRadius(14f))
            drawLine(Color(0xFFCBD5E1), Offset(cx + u * 0.28f, cy - u * 0.24f), Offset(cx + u * 0.44f, cy - u * 0.62f), 8f, StrokeCap.Round)
            drawCircle(Color(0xFFFACC15), u * 0.14f, Offset(cx + u * 0.46f, cy - u * 0.66f))
            drawWheel(cx - u * 0.46f, cy + u * 0.36f, u * 0.20f)
            drawWheel(cx, cy + u * 0.36f, u * 0.20f)
            drawWheel(cx + u * 0.46f, cy + u * 0.36f, u * 0.20f)
        }
        320 -> { // Constellation
            val pts = listOf(cx - u * 0.64f to cy + u * 0.28f, cx - u * 0.20f to cy - u * 0.24f, cx + u * 0.22f to cy + u * 0.08f, cx + u * 0.64f to cy - u * 0.42f)
            for (i in 0 until pts.size - 1) {
                drawLine(Color(0xFF93C5FD), Offset(pts[i].first, pts[i].second), Offset(pts[i + 1].first, pts[i + 1].second), 6f)
            }
            pts.forEach { (px, py) -> drawFivePointStar(px, py, u * 0.16f, u * 0.07f, Color(0xFFFEF08A)) }
        }

        // ==================== COLORS & SHAPES (321-340) ====================
        321 -> drawPaintSplash(cx, cy, u, Color(0xFFEF4444))
        322 -> drawPaintSplash(cx, cy, u, Color(0xFF3B82F6))
        323 -> drawPaintSplash(cx, cy, u, Color(0xFFFACC15))
        324 -> drawPaintSplash(cx, cy, u, Color(0xFF22C55E))
        325 -> drawPaintSplash(cx, cy, u, Color(0xFFF97316))
        326 -> drawPaintSplash(cx, cy, u, Color(0xFF9333EA))
        327 -> drawPaintSplash(cx, cy, u, Color(0xFFEC4899))
        328 -> drawPaintSplash(cx, cy, u, Color(0xFF92400E))
        329 -> drawPaintSplash(cx, cy, u, Color(0xFF1E293B))
        330 -> {
            drawPaintSplash(cx, cy, u, Color.White)
            drawCircle(Color(0xFFCBD5E1), u * 0.68f, Offset(cx, cy), style = Stroke(6f))
        }
        331 -> drawShadedCircle(Offset(cx, cy), u * 0.72f, Color(0xFF93C5FD), Color(0xFF2563EB), Color(0xFF1E40AF))
        332 -> drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.66f, cy - u * 0.66f), Size(u * 1.32f, u * 1.32f), CornerRadius(18f))
        333 -> {
            val tri = Path().apply { moveTo(cx, cy - u * 0.72f); lineTo(cx + u * 0.76f, cy + u * 0.64f); lineTo(cx - u * 0.76f, cy + u * 0.64f); close() }
            drawPath(tri, Color(0xFF10B981))
        }
        334 -> drawRoundRect(Color(0xFFF59E0B), Offset(cx - u * 0.84f, cy - u * 0.48f), Size(u * 1.68f, u * 0.96f), CornerRadius(18f))
        335 -> drawFivePointStar(cx, cy, u * 0.84f, u * 0.36f, Color(0xFFFACC15))
        336 -> drawHeartPath(cx, cy, u * 1.50f, Color(0xFFEC4899))
        337 -> {
            val dia = Path().apply {
                moveTo(cx, cy - u * 0.78f); lineTo(cx + u * 0.68f, cy)
                lineTo(cx, cy + u * 0.78f); lineTo(cx - u * 0.68f, cy); close()
            }
            drawPath(dia, Color(0xFF06B6D4))
        }
        338 -> drawOval(Color(0xFF8B5CF6), Offset(cx - u * 0.82f, cy - u * 0.52f), Size(u * 1.64f, u * 1.04f))
        339 -> {
            val hex = Path()
            for (i in 0 until 6) {
                val a = (i * 60.0 - 30.0) * PI / 180.0
                val px = cx + (u * 0.74f * cos(a)).toFloat()
                val py = cy + (u * 0.74f * sin(a)).toFloat()
                if (i == 0) hex.moveTo(px, py) else hex.lineTo(px, py)
            }
            hex.close()
            drawPath(hex, Color(0xFFF97316))
        }
        340 -> {
            drawRect(Color(0xFF3B82F6), Offset(cx - u * 0.44f, cy - u * 0.24f), Size(u * 0.88f, u * 0.88f))
            val top = Path().apply {
                moveTo(cx - u * 0.44f, cy - u * 0.24f); lineTo(cx - u * 0.14f, cy - u * 0.54f)
                lineTo(cx + u * 0.74f, cy - u * 0.54f); lineTo(cx + u * 0.44f, cy - u * 0.24f); close()
            }
            drawPath(top, Color(0xFF93C5FD))
            val side = Path().apply {
                moveTo(cx + u * 0.44f, cy - u * 0.24f); lineTo(cx + u * 0.74f, cy - u * 0.54f)
                lineTo(cx + u * 0.74f, cy + u * 0.34f); lineTo(cx + u * 0.44f, cy + u * 0.64f); close()
            }
            drawPath(side, Color(0xFF1D4ED8))
        }

        // ==================== NUMBERS & MATH (341-360) ====================
        341 -> drawNumberBadge(cx, cy, u, "1", 1, Color(0xFFEF4444))
        342 -> drawNumberBadge(cx, cy, u, "2", 2, Color(0xFF3B82F6))
        343 -> drawNumberBadge(cx, cy, u, "3", 3, Color(0xFF10B981))
        344 -> drawNumberBadge(cx, cy, u, "4", 4, Color(0xFFF59E0B))
        345 -> drawNumberBadge(cx, cy, u, "5", 5, Color(0xFF8B5CF6))
        346 -> drawNumberBadge(cx, cy, u, "6", 6, Color(0xFFEC4899))
        347 -> drawNumberBadge(cx, cy, u, "7", 7, Color(0xFF06B6D4))
        348 -> drawNumberBadge(cx, cy, u, "8", 8, Color(0xFFF97316))
        349 -> drawNumberBadge(cx, cy, u, "9", 9, Color(0xFF6366F1))
        350 -> drawNumberBadge(cx, cy, u, "10", 10, Color(0xFF16A34A))
        351 -> drawNumberBadge(cx, cy, u, "20", 0, Color(0xFF2563EB))
        352 -> drawNumberBadge(cx, cy, u, "50", 0, Color(0xFF9333EA))
        353 -> drawNumberBadge(cx, cy, u, "100", 0, Color(0xFFDC2626))
        354 -> drawNumberBadge(cx, cy, u, "0", 0, Color(0xFF475569))
        355 -> { // Plus
            drawRoundRect(Color(0xFF22C55E), Offset(cx - u * 0.16f, cy - u * 0.64f), Size(u * 0.32f, u * 1.28f), CornerRadius(14f))
            drawRoundRect(Color(0xFF22C55E), Offset(cx - u * 0.64f, cy - u * 0.16f), Size(u * 1.28f, u * 0.32f), CornerRadius(14f))
        }
        356 -> { // Minus
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.68f, cy - u * 0.18f), Size(u * 1.36f, u * 0.36f), CornerRadius(16f))
        }
        357 -> { // Equal
            drawRoundRect(Color(0xFF3B82F6), Offset(cx - u * 0.68f, cy - u * 0.34f), Size(u * 1.36f, u * 0.26f), CornerRadius(12f))
            drawRoundRect(Color(0xFF3B82F6), Offset(cx - u * 0.68f, cy + u * 0.08f), Size(u * 1.36f, u * 0.26f), CornerRadius(12f))
        }
        358 -> { // Half
            drawArc(Color(0xFFF97316), 90f, 180f, true, Offset(cx - u * 0.72f, cy - u * 0.72f), Size(u * 1.44f, u * 1.44f))
            drawArc(Color(0xFFE2E8F0), -90f, 180f, true, Offset(cx - u * 0.68f, cy - u * 0.72f), Size(u * 1.44f, u * 1.44f))
        }
        359 -> { // Pair
            drawShadedCircle(Offset(cx - u * 0.38f, cy), u * 0.38f, Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFB91C1C))
            drawShadedCircle(Offset(cx + u * 0.38f, cy), u * 0.38f, Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFB91C1C))
        }
        360 -> { // Dozen (12 eggs in tray)
            drawRoundRect(Color(0xFFFDE68A), Offset(cx - u * 0.82f, cy - u * 0.56f), Size(u * 1.64f, u * 1.12f), CornerRadius(20f))
            for (r in 0..2) {
                for (c in 0..3) {
                    drawCircle(Color.White, u * 0.14f, Offset(cx - u * 0.54f + c * u * 0.36f, cy - u * 0.30f + r * u * 0.30f))
                }
            }
        }

        // ==================== ACTION VERBS (361-380) ====================
        361 -> drawStickAction(cx, cy, u, Color(0xFFEF4444), ActionPose.RUN)
        362 -> drawStickAction(cx, cy, u, Color(0xFF3B82F6), ActionPose.WALK)
        363 -> drawStickAction(cx, cy, u, Color(0xFF10B981), ActionPose.JUMP)
        364 -> { // Swim
            drawStickAction(cx, cy - u * 0.12f, u, Color(0xFF0EA5E9), ActionPose.SWIM)
            drawOval(Color(0xFF38BDF8).copy(alpha = 0.7f), Offset(cx - u * 0.90f, cy + u * 0.18f), Size(u * 1.80f, u * 0.34f))
        }
        365 -> { // Read
            drawCuteCharacterHead(cx, cy - u * 0.30f, u * 0.38f, Color(0xFFFED7AA), Color(0xFF78350F))
            drawRoundRect(Color(0xFF2563EB), Offset(cx - u * 0.56f, cy + u * 0.14f), Size(u * 1.12f, u * 0.58f), CornerRadius(14f))
            drawLine(Color.White, Offset(cx, cy + u * 0.18f), Offset(cx, cy + u * 0.68f), 6f)
        }
        366 -> { // Write
            drawRoundRect(Color.White, Offset(cx - u * 0.56f, cy - u * 0.44f), Size(u * 1.12f, u * 1.08f), CornerRadius(12f))
            drawLine(Color(0xFF94A3B8), Offset(cx - u * 0.34f, cy), Offset(cx + u * 0.34f, cy), 8f, StrokeCap.Round)
            drawLine(Color(0xFFF59E0B), Offset(cx + u * 0.08f, cy + u * 0.10f), Offset(cx + u * 0.68f, cy - u * 0.64f), 20f, StrokeCap.Round)
        }
        367 -> { // Draw
            drawRoundRect(Color.White, Offset(cx - u * 0.56f, cy - u * 0.56f), Size(u * 1.12f, u * 1.12f), CornerRadius(16f))
            drawFivePointStar(cx - u * 0.10f, cy + u * 0.04f, u * 0.32f, u * 0.14f, Color(0xFFEC4899))
            drawLine(Color(0xFF2563EB), Offset(cx + u * 0.18f, cy + u * 0.12f), Offset(cx + u * 0.72f, cy - u * 0.54f), 18f, StrokeCap.Round)
        }
        368 -> { // Sing
            drawCuteCharacterHead(cx - u * 0.18f, cy + u * 0.04f, u * 0.46f, Color(0xFFFED7AA), Color(0xFF78350F))
            drawMusicNote(cx + u * 0.54f, cy - u * 0.34f, u * 0.46f, Color(0xFF8B5CF6))
        }
        369 -> drawStickAction(cx, cy, u, Color(0xFFEC4899), ActionPose.DANCE)
        370 -> { // Sleep
            drawShadedCircle(Offset(cx, cy + u * 0.12f), u * 0.56f, Color(0xFFFEF3C7), Color(0xFFFED7AA), Color(0xFFFDBA74))
            drawArc(Color(0xFF1E293B), 0f, 180f, false, Offset(cx - u * 0.32f, cy + u * 0.02f), Size(u * 0.22f, u * 0.12f), style = Stroke(5f))
            drawArc(Color(0xFF1E293B), 0f, 180f, false, Offset(cx + u * 0.10f, cy + u * 0.02f), Size(u * 0.22f, u * 0.12f), style = Stroke(5f))
            drawCanvasText(cx + u * 0.56f, cy - u * 0.46f, "Zzz", u * 0.38f, Color(0xFF6366F1))
        }
        371 -> { // Eat
            drawCircle(Color.White, u * 0.58f, Offset(cx, cy + u * 0.08f))
            drawCircle(Color(0xFFEF4444), u * 0.24f, Offset(cx - u * 0.14f, cy + u * 0.08f))
            drawCircle(Color(0xFF22C55E), u * 0.18f, Offset(cx + u * 0.20f, cy + u * 0.14f))
        }
        372 -> { // Drink
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx - u * 0.36f, cy - u * 0.26f), Size(u * 0.72f, u * 0.96f), CornerRadius(14f))
            drawRoundRect(Color(0xFFF97316), Offset(cx - u * 0.30f, cy - u * 0.02f), Size(u * 0.60f, u * 0.66f), CornerRadius(10f))
            drawLine(Color(0xFFEF4444), Offset(cx + u * 0.10f, cy), Offset(cx + u * 0.36f, cy - u * 0.72f), 10f, StrokeCap.Round)
        }
        373 -> { // Climb
            drawLine(Color(0xFFB45309), Offset(cx - u * 0.30f, cy - u * 0.80f), Offset(cx - u * 0.30f, cy + u * 0.80f), 12f, StrokeCap.Round)
            drawLine(Color(0xFFB45309), Offset(cx + u * 0.30f, cy - u * 0.80f), Offset(cx + u * 0.30f, cy + u * 0.80f), 12f, StrokeCap.Round)
            for (ry in listOf(-0.48f, -0.16f, 0.16f, 0.48f)) {
                drawLine(Color(0xFFD97706), Offset(cx - u * 0.30f, cy + ry * u), Offset(cx + u * 0.30f, cy + ry * u), 10f)
            }
        }
        374 -> { // Catch
            drawShadedCircle(Offset(cx - u * 0.32f, cy - u * 0.24f), u * 0.28f, Color(0xFFFCA5A5), Color(0xFFEF4444), Color(0xFFB91C1C))
            drawRoundRect(Color(0xFFFDBA74), Offset(cx + u * 0.12f, cy - u * 0.06f), Size(u * 0.48f, u * 0.56f), CornerRadius(16f))
        }
        375 -> { // Throw
            drawStickAction(cx - u * 0.20f, cy + u * 0.08f, u * 0.85f, Color(0xFF2563EB), ActionPose.JUMP)
            drawCircle(Color(0xFFEF4444), u * 0.18f, Offset(cx + u * 0.58f, cy - u * 0.48f))
        }
        376 -> drawEmotionFace(cx, cy, u, EmotionType.LAUGH)
        377 -> drawEmotionFace(cx, cy, u, EmotionType.HAPPY)
        378 -> { // Listen
            drawOval(Color(0xFFFDBA74), Offset(cx - u * 0.36f, cy - u * 0.62f), Size(u * 0.72f, u * 1.24f))
            drawArc(Color(0xFF3B82F6), -45f, 90f, false, Offset(cx + u * 0.20f, cy - u * 0.40f), Size(u * 0.60f, u * 0.80f), style = Stroke(10f, cap = StrokeCap.Round))
        }
        379 -> { // Build
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.62f, cy + u * 0.22f), Size(u * 0.60f, u * 0.44f), CornerRadius(8f))
            drawRoundRect(Color(0xFF3B82F6), Offset(cx + u * 0.02f, cy + u * 0.22f), Size(u * 0.60f, u * 0.44f), CornerRadius(8f))
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.30f, cy - u * 0.24f), Size(u * 0.60f, u * 0.44f), CornerRadius(8f))
        }
        380 -> { // Fly
            drawOval(Color(0xFF38BDF8), Offset(cx - u * 0.54f, cy - u * 0.24f), Size(u * 1.08f, u * 0.58f))
            val wing = Path().apply {
                moveTo(cx - u * 0.12f, cy - u * 0.14f); lineTo(cx - u * 0.46f, cy - u * 0.72f); lineTo(cx + u * 0.22f, cy - u * 0.22f); close()
            }
            drawPath(wing, Color(0xFF0284C7))
            drawCuteEye(cx + u * 0.26f, cy - u * 0.04f, u * 0.08f)
        }

        // ==================== FEELINGS & EMOTIONS (381-400) ====================
        381 -> drawEmotionFace(cx, cy, u, EmotionType.HAPPY)
        382 -> drawEmotionFace(cx, cy, u, EmotionType.SAD)
        383 -> drawEmotionFace(cx, cy, u, EmotionType.EXCITED)
        384 -> drawEmotionFace(cx, cy, u, EmotionType.SURPRISED)
        385 -> drawEmotionFace(cx, cy, u, EmotionType.CALM)
        386 -> drawEmotionFace(cx, cy, u, EmotionType.PROUD)
        387 -> drawEmotionFace(cx, cy, u, EmotionType.BRAVE)
        388 -> drawEmotionFace(cx, cy, u, EmotionType.CURIOUS)
        389 -> drawEmotionFace(cx, cy, u, EmotionType.SHY)
        390 -> drawEmotionFace(cx, cy, u, EmotionType.TIRED)
        391 -> drawEmotionFace(cx, cy, u, EmotionType.SLEEPY)
        392 -> drawEmotionFace(cx, cy, u, EmotionType.SILLY)
        393 -> drawEmotionFace(cx, cy, u, EmotionType.GRATEFUL)
        394 -> drawEmotionFace(cx, cy, u, EmotionType.KIND)
        395 -> drawEmotionFace(cx, cy, u, EmotionType.FRIENDLY)
        396 -> drawEmotionFace(cx, cy, u, EmotionType.CONFIDENT)
        397 -> drawEmotionFace(cx, cy, u, EmotionType.PEACEFUL)
        398 -> drawEmotionFace(cx, cy, u, EmotionType.CHEERFUL)
        399 -> drawEmotionFace(cx, cy, u, EmotionType.THOUGHTFUL)
        400 -> drawEmotionFace(cx, cy, u, EmotionType.ENERGETIC)
        else -> drawShadedCircle(Offset(cx, cy), u * 0.6f, Color.White, Color(0xFFCBD5E1), Color(0xFF94A3B8))
    }
}

internal enum class ActionPose { RUN, WALK, JUMP, SWIM, DANCE }
private enum class EmotionType {
    HAPPY, SAD, EXCITED, SURPRISED, CALM, PROUD, BRAVE, CURIOUS, SHY, TIRED,
    SLEEPY, SILLY, GRATEFUL, KIND, FRIENDLY, CONFIDENT, PEACEFUL, CHEERFUL, THOUGHTFUL, ENERGETIC, LAUGH
}

private fun DrawScope.drawPaintSplash(cx: Float, cy: Float, u: Float, color: Color) {
    drawShadedCircle(Offset(cx, cy), u * 0.68f, color.copy(alpha = 0.78f), color, color)
    drawCircle(color, u * 0.20f, Offset(cx - u * 0.62f, cy - u * 0.44f))
    drawCircle(color, u * 0.16f, Offset(cx + u * 0.66f, cy - u * 0.36f))
    drawCircle(color, u * 0.18f, Offset(cx + u * 0.54f, cy + u * 0.54f))
}

private fun DrawScope.drawCanvasText(cx: Float, cy: Float, text: String, textSizePx: Float, color: Color) {
    val paint = Paint().apply {
        isAntiAlias = true
        this.textSize = textSizePx
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        this.color = android.graphics.Color.argb(
            (color.alpha * 255).toInt(),
            (color.red * 255).toInt(),
            (color.green * 255).toInt(),
            (color.blue * 255).toInt()
        )
    }
    val metrics = paint.fontMetrics
    val baseline = cy - (metrics.ascent + metrics.descent) / 2f
    drawContext.canvas.nativeCanvas.drawText(text, cx, baseline, paint)
}

private fun DrawScope.drawNumberBadge(cx: Float, cy: Float, u: Float, label: String, dots: Int, color: Color) {
    drawShadedCircle(Offset(cx, cy - (if (dots > 0) u * 0.16f else 0f)), u * 0.62f, color.copy(alpha = 0.7f), color, color)
    drawCanvasText(cx, cy - (if (dots > 0) u * 0.16f else 0f), label, u * 0.72f, Color.White)
    if (dots > 0) {
        val cols = minOf(dots, 5)
        val rows = (dots + 4) / 5
        for (i in 0 until dots) {
            val r = i / 5
            val c = i % 5
            val countInRow = if (r == rows - 1 && dots % 5 != 0) dots % 5 else cols
            val startX = cx - (countInRow - 1) * u * 0.13f
            drawCircle(color, u * 0.08f, Offset(startX + c * u * 0.26f, cy + u * 0.64f + r * u * 0.20f))
        }
    }
}

internal fun DrawScope.drawStickAction(cx: Float, cy: Float, u: Float, color: Color, pose: ActionPose) {
    drawCircle(color, u * 0.22f, Offset(cx, cy - u * 0.56f))
    drawLine(color, Offset(cx, cy - u * 0.34f), Offset(cx, cy + u * 0.22f), 14f, StrokeCap.Round)
    when (pose) {
        ActionPose.RUN -> {
            drawLine(color, Offset(cx, cy - u * 0.18f), Offset(cx - u * 0.42f, cy), 12f, StrokeCap.Round)
            drawLine(color, Offset(cx, cy - u * 0.18f), Offset(cx + u * 0.42f, cy - u * 0.34f), 12f, StrokeCap.Round)
            drawLine(color, Offset(cx, cy + u * 0.22f), Offset(cx - u * 0.46f, cy + u * 0.68f), 12f, StrokeCap.Round)
            drawLine(color, Offset(cx, cy + u * 0.22f), Offset(cx + u * 0.46f, cy + u * 0.54f), 12f, StrokeCap.Round)
        }
        ActionPose.WALK -> {
            drawLine(color, Offset(cx, cy - u * 0.18f), Offset(cx - u * 0.26f, cy + u * 0.14f), 12f, StrokeCap.Round)
            drawLine(color, Offset(cx, cy - u * 0.18f), Offset(cx + u * 0.26f, cy + u * 0.14f), 12f, StrokeCap.Round)
            drawLine(color, Offset(cx, cy + u * 0.22f), Offset(cx - u * 0.26f, cy + u * 0.72f), 12f, StrokeCap.Round)
            drawLine(color, Offset(cx, cy + u * 0.22f), Offset(cx + u * 0.26f, cy + u * 0.72f), 12f, StrokeCap.Round)
        }
        ActionPose.JUMP, ActionPose.DANCE -> {
            drawLine(color, Offset(cx, cy - u * 0.18f), Offset(cx - u * 0.48f, cy - u * 0.52f), 12f, StrokeCap.Round)
            drawLine(color, Offset(cx, cy - u * 0.18f), Offset(cx + u * 0.48f, cy - u * 0.52f), 12f, StrokeCap.Round)
            drawLine(color, Offset(cx, cy + u * 0.22f), Offset(cx - u * 0.34f, cy + u * 0.62f), 12f, StrokeCap.Round)
            drawLine(color, Offset(cx, cy + u * 0.22f), Offset(cx + u * 0.34f, cy + u * 0.62f), 12f, StrokeCap.Round)
        }
        ActionPose.SWIM -> {
            drawLine(color, Offset(cx - u * 0.44f, cy), Offset(cx + u * 0.44f, cy), 14f, StrokeCap.Round)
            drawLine(color, Offset(cx + u * 0.20f, cy), Offset(cx + u * 0.56f, cy - u * 0.26f), 12f, StrokeCap.Round)
        }
    }
}

fun DrawScope.drawMusicNote(cx: Float, cy: Float, u: Float, color: Color) {
    drawLine(color, Offset(cx + u * 0.18f, cy - u * 0.68f), Offset(cx + u * 0.18f, cy + u * 0.42f), 12f, StrokeCap.Round)
    drawLine(color, Offset(cx + u * 0.18f, cy - u * 0.68f), Offset(cx + u * 0.54f, cy - u * 0.50f), 12f, StrokeCap.Round)
    drawOval(color, Offset(cx - u * 0.22f, cy + u * 0.22f), Size(u * 0.44f, u * 0.34f))
}

private fun DrawScope.drawEmotionFace(cx: Float, cy: Float, u: Float, type: EmotionType) {
    val faceBase = when (type) {
        EmotionType.SAD -> Color(0xFF93C5FD)
        EmotionType.CALM, EmotionType.PEACEFUL -> Color(0xFF86EFAC)
        EmotionType.SHY -> Color(0xFFFDA4AF)
        else -> Color(0xFFFDE047)
    }
    drawShadedCircle(Offset(cx, cy), u * 0.78f, Color.White, faceBase, faceBase)

    when (type) {
        EmotionType.SAD -> {
            drawCuteEye(cx - u * 0.28f, cy - u * 0.12f, u * 0.10f)
            drawCuteEye(cx + u * 0.28f, cy - u * 0.12f, u * 0.10f)
            drawArc(Color(0xFF1E293B), 200f, 140f, false, Offset(cx - u * 0.28f, cy + u * 0.22f), Size(u * 0.56f, u * 0.34f), style = Stroke(8f, cap = StrokeCap.Round))
            drawCircle(Color(0xFF38BDF8), u * 0.08f, Offset(cx + u * 0.34f, cy + u * 0.12f))
        }
        EmotionType.SURPRISED -> {
            drawCuteEye(cx - u * 0.28f, cy - u * 0.16f, u * 0.13f)
            drawCuteEye(cx + u * 0.28f, cy - u * 0.16f, u * 0.13f)
            drawOval(Color(0xFF7F1D1D), Offset(cx - u * 0.14f, cy + u * 0.16f), Size(u * 0.28f, u * 0.36f))
        }
        EmotionType.TIRED, EmotionType.SLEEPY -> {
            drawArc(Color(0xFF1E293B), 0f, 180f, false, Offset(cx - u * 0.40f, cy - u * 0.14f), Size(u * 0.26f, u * 0.14f), style = Stroke(7f, cap = StrokeCap.Round))
            drawArc(Color(0xFF1E293B), 0f, 180f, false, Offset(cx + u * 0.14f, cy - u * 0.14f), Size(u * 0.26f, u * 0.14f), style = Stroke(7f, cap = StrokeCap.Round))
            drawCircle(Color(0xFF7F1D1D), u * 0.12f, Offset(cx, cy + u * 0.28f))
        }
        EmotionType.SILLY -> {
            drawCuteEye(cx - u * 0.28f, cy - u * 0.14f, u * 0.12f)
            drawLine(Color(0xFF1E293B), Offset(cx + u * 0.16f, cy - u * 0.14f), Offset(cx + u * 0.40f, cy - u * 0.14f), 8f, StrokeCap.Round)
            drawArc(Color(0xFF1E293B), 10f, 160f, false, Offset(cx - u * 0.32f, cy + u * 0.08f), Size(u * 0.64f, u * 0.34f), style = Stroke(8f, cap = StrokeCap.Round))
            drawRoundRect(Color(0xFFFB7185), Offset(cx + u * 0.04f, cy + u * 0.24f), Size(u * 0.22f, u * 0.32f), CornerRadius(14f))
        }
        EmotionType.LAUGH, EmotionType.EXCITED, EmotionType.ENERGETIC -> {
            drawArc(Color(0xFF1E293B), 180f, 180f, false, Offset(cx - u * 0.40f, cy - u * 0.22f), Size(u * 0.26f, u * 0.18f), style = Stroke(8f, cap = StrokeCap.Round))
            drawArc(Color(0xFF1E293B), 180f, 180f, false, Offset(cx + u * 0.14f, cy - u * 0.22f), Size(u * 0.26f, u * 0.18f), style = Stroke(8f, cap = StrokeCap.Round))
            drawArc(Color(0xFF7F1D1D), 0f, 180f, true, Offset(cx - u * 0.38f, cy + u * 0.08f), Size(u * 0.76f, u * 0.48f))
            if (type == EmotionType.EXCITED || type == EmotionType.ENERGETIC) {
                drawFivePointStar(cx - u * 0.68f, cy - u * 0.56f, u * 0.18f, u * 0.08f, Color(0xFFF97316))
                drawFivePointStar(cx + u * 0.68f, cy - u * 0.56f, u * 0.18f, u * 0.08f, Color(0xFFF97316))
            }
        }
        EmotionType.SHY -> {
            drawCircle(Color(0xFFFB7185).copy(alpha = 0.55f), u * 0.16f, Offset(cx - u * 0.40f, cy + u * 0.10f))
            drawCircle(Color(0xFFFB7185).copy(alpha = 0.55f), u * 0.16f, Offset(cx + u * 0.40f, cy + u * 0.10f))
            drawCuteEye(cx - u * 0.26f, cy - u * 0.12f, u * 0.09f)
            drawCuteEye(cx + u * 0.26f, cy - u * 0.12f, u * 0.09f)
            drawArc(Color(0xFF1E293B), 20f, 140f, false, Offset(cx - u * 0.20f, cy + u * 0.14f), Size(u * 0.40f, u * 0.22f), style = Stroke(6f, cap = StrokeCap.Round))
        }
        EmotionType.GRATEFUL, EmotionType.KIND -> {
            drawCuteEye(cx - u * 0.28f, cy - u * 0.12f, u * 0.10f)
            drawCuteEye(cx + u * 0.28f, cy - u * 0.12f, u * 0.10f)
            drawArc(Color(0xFF1E293B), 15f, 150f, false, Offset(cx - u * 0.32f, cy + u * 0.08f), Size(u * 0.64f, u * 0.36f), style = Stroke(8f, cap = StrokeCap.Round))
            drawHeartPath(cx + u * 0.62f, cy - u * 0.50f, u * 0.34f, Color(0xFFEF4444))
        }
        else -> {
            drawCuteEye(cx - u * 0.28f, cy - u * 0.14f, u * 0.11f)
            drawCuteEye(cx + u * 0.28f, cy - u * 0.14f, u * 0.11f)
            drawArc(Color(0xFF1E293B), 15f, 150f, false, Offset(cx - u * 0.34f, cy + u * 0.06f), Size(u * 0.68f, u * 0.38f), style = Stroke(9f, cap = StrokeCap.Round))
            if (type == EmotionType.CONFIDENT || type == EmotionType.BRAVE) {
                drawLine(Color(0xFF1E293B), Offset(cx - u * 0.42f, cy - u * 0.32f), Offset(cx - u * 0.14f, cy - u * 0.26f), 8f, StrokeCap.Round)
                drawLine(Color(0xFF1E293B), Offset(cx + u * 0.42f, cy - u * 0.32f), Offset(cx + u * 0.14f, cy - u * 0.26f), 8f, StrokeCap.Round)
            }
            if (type == EmotionType.THOUGHTFUL || type == EmotionType.CURIOUS) {
                drawCircle(Color.White, u * 0.10f, Offset(cx + u * 0.56f, cy - u * 0.42f))
                drawCircle(Color.White, u * 0.18f, Offset(cx + u * 0.72f, cy - u * 0.66f))
            }
        }
    }
}
