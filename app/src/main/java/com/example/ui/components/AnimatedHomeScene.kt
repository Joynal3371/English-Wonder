package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.R
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Fixed sunny park background with individual elements (clouds, kites, paper airplanes,
 * children playing catch together, butterflies, birds, gazebo lanterns, and sparkles)
 * animated independently in Jetpack Compose while keeping the main park theme stationary.
 */
@Composable
fun AnimatedParkScene(
    @DrawableRes backgroundResId: Int,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "park_elements")

    // Slow continuous sky drift (0..1) for clouds
    val cloudLoopA by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 36000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "cloud_a"
    )
    val cloudLoopB by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 52000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "cloud_b"
    )

    // Smooth breeze phase (0..2PI) for kites, tails, and fluttering wings
    val breezeCycle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "breeze"
    )

    // Faster cycle for butterfly & bird wing flaps
    val wingCycle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 680, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wings"
    )

    // Paper airplane glide cycle (0..1)
    val planeCycle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 7200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "planes"
    )

    // Playful kids playing catch & bouncing together cycle (0..1)
    val playCycle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "kids_play"
    )

    // Gentle breathing glow for gazebo lanterns and joyful sparkles
    val glowPulse by infiniteTransition.animateFloat(
        initialValue = 0.72f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "lantern_glow"
    )

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        // 1. Fixed stationary main park theme background
        Image(
            painter = painterResource(id = backgroundResId),
            contentDescription = stringResource(R.string.hero_banner_desc),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // 2. Individually animated elements locked accurately to the fixed 768x1376 park coordinates
        Canvas(modifier = Modifier.fillMaxSize()) {
            val imgW = 768f
            val imgH = 1376f
            val scale = maxOf(size.width / imgW, size.height / imgH)
            val drawW = imgW * scale
            val drawH = imgH * scale
            val offsetX = (size.width - drawW) * 0.5f
            val offsetY = (size.height - drawH) * 0.5f

            fun pt(px: Float, py: Float): Offset = Offset(offsetX + px * scale, offsetY + py * scale)
            fun u(dpPx: Float): Float = dpPx * scale

            // --- A. Drifting Fluffy 3D Clouds ---
            val c1X = ((cloudLoopA * 980f) + 80f) % 980f - 105f
            drawParkCloud(
                center = pt(c1X, 145f + sin(breezeCycle) * 4f),
                width = u(185f),
                alpha = 0.95f
            )
            val c2X = ((cloudLoopB * 980f) + 520f) % 980f - 105f
            drawParkCloud(
                center = pt(c2X, 225f + cos(breezeCycle * 0.8f) * 3f),
                width = u(132f),
                alpha = 0.90f
            )
            val c3X = ((cloudLoopA * 980f) + 740f) % 980f - 105f
            drawParkCloud(
                center = pt(c3X, 338f + sin(breezeCycle + 1.2f) * 2.5f),
                width = u(92f),
                alpha = 0.82f
            )

            // --- B. Soaring Tiny Songbirds ---
            val bird1X = ((cloudLoopA * 920f) + 210f) % 920f - 80f
            val bird1Y = 265f + sin(breezeCycle * 2f) * 12f
            drawSongbird(pt(bird1X, bird1Y), u(16f), wingCycle)
            drawSongbird(pt(bird1X - 34f, bird1Y + 14f), u(13f), wingCycle + 0.9f)

            // --- C. Four Dancing Kites with Waving Bow Tails & Strings ---
            drawAnimatedKite(
                anchor = pt(255f + sin(breezeCycle) * 12f, 205f + cos(breezeCycle * 1.4f) * 11f),
                stringEnd = pt(412f, 610f),
                kiteSize = u(46f),
                primaryColor = Color(0xFFEF4444),
                secondaryColor = Color(0xFF2563EB),
                tiltDeg = -18f + sin(breezeCycle) * 8f,
                tailPhase = breezeCycle
            )
            drawAnimatedKite(
                anchor = pt(312f + cos(breezeCycle + 1.1f) * 10f, 272f + sin(breezeCycle * 1.3f) * 9f),
                stringEnd = pt(430f, 625f),
                kiteSize = u(36f),
                primaryColor = Color(0xFFFACC15),
                secondaryColor = Color(0xFFF97316),
                tiltDeg = -14f + cos(breezeCycle + 0.7f) * 7f,
                tailPhase = breezeCycle + 1.4f
            )
            drawAnimatedKite(
                anchor = pt(560f + sin(breezeCycle + 2.2f) * 11f, 290f + cos(breezeCycle * 1.2f) * 10f),
                stringEnd = pt(505f, 622f),
                kiteSize = u(40f),
                primaryColor = Color(0xFF2563EB),
                secondaryColor = Color(0xFF38BDF8),
                tiltDeg = 16f + sin(breezeCycle + 2.0f) * 7f,
                tailPhase = breezeCycle + 2.3f
            )
            drawAnimatedKite(
                anchor = pt(638f + cos(breezeCycle + 0.5f) * 13f, 202f + sin(breezeCycle * 1.5f) * 12f),
                stringEnd = pt(522f, 618f),
                kiteSize = u(50f),
                primaryColor = Color(0xFFF97316),
                secondaryColor = Color(0xFFDC2626),
                tiltDeg = 20f + cos(breezeCycle) * 8f,
                tailPhase = breezeCycle + 0.8f
            )

            // --- D. Soaring White Paper Airplanes Above Hilltop Kids ---
            drawFlyingPaperAirplane(
                progress = planeCycle,
                start = pt(430f, 555f),
                ctrl = pt(525f, 470f),
                end = pt(360f, 385f),
                scalePx = u(1f)
            )
            drawFlyingPaperAirplane(
                progress = (planeCycle + 0.45f) % 1f,
                start = pt(505f, 560f),
                ctrl = pt(580f, 455f),
                end = pt(435f, 375f),
                scalePx = u(0.92f)
            )
            drawFlyingPaperAirplane(
                progress = (planeCycle + 0.78f) % 1f,
                start = pt(455f, 545f),
                ctrl = pt(390f, 480f),
                end = pt(540f, 425f),
                scalePx = u(0.80f)
            )

            // --- E. Warm Pulsing Gazebo Lantern Halos ---
            val lanternPoints = listOf(pt(125f, 598f), pt(268f, 602f), pt(293f, 608f))
            lanternPoints.forEach { lPos ->
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFFE082).copy(alpha = 0.52f * glowPulse),
                            Color(0xFFFFB74D).copy(alpha = 0.18f * glowPulse),
                            Color.Transparent
                        ),
                        center = lPos,
                        radius = u(34f)
                    ),
                    radius = u(34f),
                    center = lPos
                )
            }

            // --- F. Animated Children Playing & Enjoying Catch Together on the Sunny Lawn ---
            // Positioned cleanly along the lower-mid sunny stone path/lawn clearing (above buttons)
            val bounceA = abs(sin(playCycle * PI.toFloat()))
            val bounceB = abs(sin((playCycle + 0.5f) * PI.toFloat()))
            val leftKidPos = pt(360f, 965f - bounceA * 18f)
            val rightKidPos = pt(568f, 965f - bounceB * 18f)

            // Ground shadows under jumping kids
            drawOval(
                color = Color.Black.copy(alpha = 0.22f - bounceA * 0.08f),
                topLeft = pt(360f - 28f * (1f - bounceA * 0.25f), 965f + 35f),
                size = Size(u(56f * (1f - bounceA * 0.25f)), u(13f))
            )
            drawOval(
                color = Color.Black.copy(alpha = 0.22f - bounceB * 0.08f),
                topLeft = pt(568f - 28f * (1f - bounceB * 0.25f), 965f + 35f),
                size = Size(u(56f * (1f - bounceB * 0.25f)), u(13f))
            )

            // Animated cheering & playing kids
            drawAnimatedPlayingKid(
                center = leftKidPos,
                unit = u(1f),
                shirtColor = Color(0xFF3B82F6),
                shirtShade = Color(0xFF1D4ED8),
                shortsColor = Color(0xFFF59E0B),
                hairColor = Color(0xFF6B3E26),
                skinColor = Color(0xFFFBC9A4),
                isGirl = false,
                facingRight = true,
                jumpPhase = bounceA,
                armWave = sin(playCycle * 2f * PI.toFloat())
            )
            drawAnimatedPlayingKid(
                center = rightKidPos,
                unit = u(1f),
                shirtColor = Color(0xFFEC4899),
                shirtShade = Color(0xFFBE185D),
                shortsColor = Color(0xFF8B5CF6),
                hairColor = Color(0xFF3E2723),
                skinColor = Color(0xFFF5B895),
                isGirl = true,
                facingRight = false,
                jumpPhase = bounceB,
                armWave = -sin(playCycle * 2f * PI.toFloat())
            )

            // Colorful beach ball arcing playfully back and forth between the two playing kids
            val pingPongT = if (playCycle < 0.5f) playCycle * 2f else (1f - playCycle) * 2f
            val ballX = 390f + (538f - 390f) * pingPongT
            val arcLift = sin(pingPongT * PI.toFloat()) * 64f
            val ballY = 952f - arcLift
            // Ball shadow on stone path
            drawOval(
                color = Color.Black.copy(alpha = 0.20f - (arcLift / 64f) * 0.11f),
                topLeft = pt(ballX - 15f, 994f),
                size = Size(u(30f), u(9f))
            )
            drawBeachBall(
                center = pt(ballX, ballY),
                radius = u(16f),
                spinDeg = playCycle * 360f
            )

            // --- G. Fluttering Butterflies Near Flowers & Kids ---
            val wingScale1 = abs(cos(wingCycle)).coerceAtLeast(0.22f)
            val wingScale2 = abs(cos(wingCycle + 1.1f)).coerceAtLeast(0.22f)
            drawButterfly(
                center = pt(
                    605f + sin(breezeCycle * 1.4f) * 32f,
                    755f + cos(breezeCycle * 2.1f) * 18f
                ),
                sizePx = u(14f),
                wingWidthRatio = wingScale1,
                color = Color(0xFFF472B6),
                accent = Color(0xFFFDE047),
                tiltDeg = cos(breezeCycle * 1.4f) * 18f
            )
            drawButterfly(
                center = pt(
                    185f + cos(breezeCycle * 1.2f) * 28f,
                    1035f + sin(breezeCycle * 1.8f) * 16f
                ),
                sizePx = u(13f),
                wingWidthRatio = wingScale2,
                color = Color(0xFF38BDF8),
                accent = Color.White,
                tiltDeg = -sin(breezeCycle * 1.2f) * 18f
            )
            drawButterfly(
                center = pt(
                    450f + sin(breezeCycle * 1.6f + 1.5f) * 24f,
                    795f + cos(breezeCycle * 2.0f) * 14f
                ),
                sizePx = u(12f),
                wingWidthRatio = wingScale1,
                color = Color(0xFFFB923C),
                accent = Color(0xFFFEF08A),
                tiltDeg = sin(breezeCycle) * 15f
            )

            // --- H. Joyful Sparkles & Play Notes Above Happy Friends ---
            val sparkleSeeds = listOf(
                Triple(135f, 645f, 0f),
                Triple(180f, 805f, 1.3f),
                Triple(440f, 755f, 2.4f),
                Triple(615f, 735f, 3.6f),
                Triple(455f, 925f, 4.5f)
            )
            sparkleSeeds.forEach { (sx, sy, phase) ->
                val drift = ((playCycle + phase * 0.17f) % 1f)
                val alpha = sin(drift * PI.toFloat()).coerceIn(0f, 1f) * 0.85f
                drawSparkleStar(
                    center = pt(sx + sin(breezeCycle + phase) * 8f, sy - drift * 28f),
                    radius = u(6.5f),
                    color = Color(0xFFFFF59D).copy(alpha = alpha)
                )
            }
        }
    }
}

private fun DrawScope.drawParkCloud(
    center: Offset,
    width: Float,
    alpha: Float
) {
    val h = width * 0.44f
    val rMain = h * 0.56f
    // Warm sunlit soft shadow base
    drawOval(
        color = Color(0xFFDCEEFB).copy(alpha = alpha * 0.92f),
        topLeft = Offset(center.x - width * 0.46f, center.y - h * 0.10f),
        size = Size(width * 0.92f, h * 0.62f)
    )
    val puffs = listOf(
        Triple(-0.28f, 0.04f, 0.72f),
        Triple(-0.08f, -0.18f, 0.98f),
        Triple(0.16f, -0.10f, 0.82f),
        Triple(0.32f, 0.08f, 0.60f)
    )
    puffs.forEach { (px, py, sr) ->
        val pCenter = Offset(center.x + px * width, center.y + py * h)
        val r = rMain * sr
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color.White.copy(alpha = alpha),
                    Color(0xFFF3F8FF).copy(alpha = alpha * 0.96f),
                    Color(0xFFE0EEFC).copy(alpha = alpha * 0.88f)
                ),
                center = Offset(pCenter.x - r * 0.25f, pCenter.y - r * 0.25f),
                radius = r * 1.15f
            ),
            radius = r,
            center = pCenter
        )
    }
}

private fun DrawScope.drawAnimatedKite(
    anchor: Offset,
    stringEnd: Offset,
    kiteSize: Float,
    primaryColor: Color,
    secondaryColor: Color,
    tiltDeg: Float,
    tailPhase: Float
) {
    // Delicate kite string curving softly down to the hill
    val stringPath = Path().apply {
        moveTo(anchor.x, anchor.y + kiteSize * 0.15f)
        quadraticTo(
            (anchor.x + stringEnd.x) * 0.5f + sin(tailPhase) * 14f,
            (anchor.y + stringEnd.y) * 0.55f,
            stringEnd.x,
            stringEnd.y
        )
    }
    drawPath(
        path = stringPath,
        color = Color.White.copy(alpha = 0.42f),
        style = Stroke(width = 1.2f, cap = StrokeCap.Round)
    )

    rotate(degrees = tiltDeg, pivot = anchor) {
        val top = Offset(anchor.x, anchor.y - kiteSize * 0.62f)
        val right = Offset(anchor.x + kiteSize * 0.46f, anchor.y - kiteSize * 0.06f)
        val bottom = Offset(anchor.x, anchor.y + kiteSize * 0.72f)
        val left = Offset(anchor.x - kiteSize * 0.46f, anchor.y - kiteSize * 0.06f)

        // Waving tail line
        val tailPath = Path().apply {
            moveTo(bottom.x, bottom.y)
            for (step in 1..6) {
                val t = step / 6f
                val wy = bottom.y + t * kiteSize * 1.45f
                val wx = bottom.x + sin(tailPhase * 1.6f + t * 5.2f) * kiteSize * 0.22f * t
                lineTo(wx, wy)
            }
        }
        drawPath(
            path = tailPath,
            color = primaryColor.copy(alpha = 0.85f),
            style = Stroke(width = 2.0f, cap = StrokeCap.Round)
        )
        // Little colorful bows on tail
        for (bStep in listOf(0.32f, 0.62f, 0.88f)) {
            val by = bottom.y + bStep * kiteSize * 1.45f
            val bx = bottom.x + sin(tailPhase * 1.6f + bStep * 5.2f) * kiteSize * 0.22f * bStep
            val bowColor = if (bStep < 0.5f) secondaryColor else primaryColor
            drawOval(
                color = bowColor,
                topLeft = Offset(bx - kiteSize * 0.11f, by - kiteSize * 0.05f),
                size = Size(kiteSize * 0.22f, kiteSize * 0.10f)
            )
        }

        // 4 Faceted diamond panels for crisp 3D look
        val centerJoin = Offset(anchor.x, anchor.y - kiteSize * 0.06f)
        val topLeft = Path().apply { moveTo(top.x, top.y); lineTo(centerJoin.x, centerJoin.y); lineTo(left.x, left.y); close() }
        val topRight = Path().apply { moveTo(top.x, top.y); lineTo(right.x, right.y); lineTo(centerJoin.x, centerJoin.y); close() }
        val botLeft = Path().apply { moveTo(centerJoin.x, centerJoin.y); lineTo(bottom.x, bottom.y); lineTo(left.x, left.y); close() }
        val botRight = Path().apply { moveTo(centerJoin.x, centerJoin.y); lineTo(right.x, right.y); lineTo(bottom.x, bottom.y); close() }

        drawPath(topLeft, primaryColor)
        drawPath(topRight, secondaryColor)
        drawPath(botLeft, secondaryColor.copy(alpha = 0.92f))
        drawPath(botRight, primaryColor.copy(alpha = 0.92f))

        // Wooden kite spine & cross-spar
        drawLine(Color.White.copy(alpha = 0.72f), top, bottom, strokeWidth = 1.6f)
        drawLine(Color.White.copy(alpha = 0.72f), left, right, strokeWidth = 1.6f)
    }
}

private fun DrawScope.drawFlyingPaperAirplane(
    progress: Float,
    start: Offset,
    ctrl: Offset,
    end: Offset,
    scalePx: Float
) {
    val t = progress
    val inv = 1f - t
    val px = inv * inv * start.x + 2 * inv * t * ctrl.x + t * t * end.x
    val py = inv * inv * start.y + 2 * inv * t * ctrl.y + t * t * end.y

    val dx = 2 * inv * (ctrl.x - start.x) + 2 * t * (end.x - ctrl.x)
    val dy = 2 * inv * (ctrl.y - start.y) + 2 * t * (end.y - ctrl.y)
    val angle = (kotlin.math.atan2(dy.toDouble(), dx.toDouble()) * 180.0 / PI).toFloat()

    val fade = sin(t * PI.toFloat()).coerceIn(0f, 1f)
    val planeCenter = Offset(px, py)
    val s = 22f * scalePx

    // Soft trail arc behind airplane
    val trailStartT = (t - 0.14f).coerceAtLeast(0f)
    val tInv = 1f - trailStartT
    val tx = tInv * tInv * start.x + 2 * tInv * trailStartT * ctrl.x + trailStartT * trailStartT * end.x
    val ty = tInv * tInv * start.y + 2 * tInv * trailStartT * ctrl.y + trailStartT * trailStartT * end.y
    drawLine(
        color = Color.White.copy(alpha = 0.35f * fade),
        start = Offset(tx, ty),
        end = planeCenter,
        strokeWidth = 2.4f * scalePx,
        cap = StrokeCap.Round
    )

    rotate(degrees = angle, pivot = planeCenter) {
        val upperWing = Path().apply {
            moveTo(planeCenter.x + s * 0.9f, planeCenter.y)
            lineTo(planeCenter.x - s * 0.65f, planeCenter.y - s * 0.42f)
            lineTo(planeCenter.x - s * 0.38f, planeCenter.y)
            close()
        }
        val lowerWing = Path().apply {
            moveTo(planeCenter.x + s * 0.9f, planeCenter.y)
            lineTo(planeCenter.x - s * 0.38f, planeCenter.y)
            lineTo(planeCenter.x - s * 0.55f, planeCenter.y + s * 0.36f)
            close()
        }
        drawPath(upperWing, Color.White.copy(alpha = fade))
        drawPath(lowerWing, Color(0xFFDCE6F2).copy(alpha = fade))
    }
}

private fun DrawScope.drawAnimatedPlayingKid(
    center: Offset,
    unit: Float,
    shirtColor: Color,
    shirtShade: Color,
    shortsColor: Color,
    hairColor: Color,
    skinColor: Color,
    isGirl: Boolean,
    facingRight: Boolean,
    jumpPhase: Float,
    armWave: Float
) {
    val dir = if (facingRight) 1f else -1f
    val u = unit

    // Legs (subtle bounce bend)
    val legLift = jumpPhase * 6f * u
    drawLine(
        color = skinColor,
        start = Offset(center.x - 8f * u, center.y + 15f * u),
        end = Offset(center.x - 11f * u, center.y + 34f * u - legLift),
        strokeWidth = 7f * u,
        cap = StrokeCap.Round
    )
    drawLine(
        color = skinColor,
        start = Offset(center.x + 8f * u, center.y + 15f * u),
        end = Offset(center.x + 11f * u, center.y + 34f * u - legLift * 0.7f),
        strokeWidth = 7f * u,
        cap = StrokeCap.Round
    )
    // Sneakers
    drawOval(
        color = Color.White,
        topLeft = Offset(center.x - 16f * u, center.y + 30f * u - legLift),
        size = Size(12f * u, 7f * u)
    )
    drawOval(
        color = Color.White,
        topLeft = Offset(center.x + 6f * u, center.y + 30f * u - legLift * 0.7f),
        size = Size(12f * u, 7f * u)
    )

    // Shorts or Skirt
    if (isGirl) {
        val skirt = Path().apply {
            moveTo(center.x - 13f * u, center.y + 4f * u)
            lineTo(center.x + 13f * u, center.y + 4f * u)
            lineTo(center.x + 19f * u, center.y + 20f * u)
            lineTo(center.x - 19f * u, center.y + 20f * u)
            close()
        }
        drawPath(skirt, shortsColor)
    } else {
        drawRoundRect(
            color = shortsColor,
            topLeft = Offset(center.x - 14f * u, center.y + 5f * u),
            size = Size(28f * u, 14f * u),
            cornerRadius = CornerRadius(5f * u, 5f * u)
        )
    }

    // Arms cheering / reaching to catch the ball
    val frontArmY = center.y - 14f * u + armWave * 10f * u
    val backArmY = center.y - 10f * u - armWave * 8f * u
    drawLine(
        color = skinColor,
        start = Offset(center.x - dir * 10f * u, center.y - 8f * u),
        end = Offset(center.x - dir * 24f * u, backArmY),
        strokeWidth = 6.5f * u,
        cap = StrokeCap.Round
    )
    drawLine(
        color = skinColor,
        start = Offset(center.x + dir * 10f * u, center.y - 8f * u),
        end = Offset(center.x + dir * 25f * u, frontArmY),
        strokeWidth = 6.5f * u,
        cap = StrokeCap.Round
    )
    drawCircle(skinColor, 4f * u, Offset(center.x - dir * 24f * u, backArmY))
    drawCircle(skinColor, 4f * u, Offset(center.x + dir * 25f * u, frontArmY))

    // Volumetric 3D shaded Torso/Shirt
    drawRoundRect(
        brush = Brush.verticalGradient(
            colors = listOf(shirtColor, shirtShade),
            startY = center.y - 16f * u,
            endY = center.y + 8f * u
        ),
        topLeft = Offset(center.x - 14f * u, center.y - 15f * u),
        size = Size(28f * u, 24f * u),
        cornerRadius = CornerRadius(10f * u, 10f * u)
    )

    // Head with Pixar-style soft radial shading
    val headCenter = Offset(center.x, center.y - 31f * u)
    val headR = 17f * u

    if (isGirl) {
        // Cheerful swaying pigtails
        val pigOffset = armWave * 2.5f * u
        drawCircle(hairColor, 8.5f * u, Offset(headCenter.x - 17f * u, headCenter.y - 4f * u + pigOffset))
        drawCircle(hairColor, 8.5f * u, Offset(headCenter.x + 17f * u, headCenter.y - 4f * u - pigOffset))
        drawCircle(Color(0xFFF472B6), 3.2f * u, Offset(headCenter.x - 14f * u, headCenter.y - 8f * u))
        drawCircle(Color(0xFFF472B6), 3.2f * u, Offset(headCenter.x + 14f * u, headCenter.y - 8f * u))
    }

    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFE4CC), skinColor, Color(0xFFE59D73)),
            center = Offset(headCenter.x - 4f * u, headCenter.y - 5f * u),
            radius = headR * 1.25f
        ),
        radius = headR,
        center = headCenter
    )

    // Hair crown
    drawArc(
        color = hairColor,
        startAngle = 185f,
        sweepAngle = 170f,
        useCenter = true,
        topLeft = Offset(headCenter.x - headR * 1.03f, headCenter.y - headR * 1.06f),
        size = Size(headR * 2.06f, headR * 1.28f)
    )
    if (!isGirl) {
        // Curly top tuft
        drawCircle(hairColor, 6.5f * u, Offset(headCenter.x - 6f * u, headCenter.y - headR * 0.9f))
        drawCircle(hairColor, 7.0f * u, Offset(headCenter.x + 3f * u, headCenter.y - headR * 0.96f))
    }

    // Expressive eyes + rosy cheeks + happy laugh smile
    val eyeShift = dir * 2.5f * u
    drawCircle(Color(0xFF1E293B), 2.3f * u, Offset(headCenter.x - 5.2f * u + eyeShift, headCenter.y - 1f * u))
    drawCircle(Color(0xFF1E293B), 2.3f * u, Offset(headCenter.x + 5.2f * u + eyeShift, headCenter.y - 1f * u))
    drawCircle(Color.White, 0.9f * u, Offset(headCenter.x - 5.8f * u + eyeShift, headCenter.y - 1.7f * u))
    drawCircle(Color.White, 0.9f * u, Offset(headCenter.x + 4.6f * u + eyeShift, headCenter.y - 1.7f * u))

    // Cheeks
    drawCircle(Color(0xFFFF8A80).copy(alpha = 0.45f), 3.3f * u, Offset(headCenter.x - 9.5f * u + eyeShift, headCenter.y + 4f * u))
    drawCircle(Color(0xFFFF8A80).copy(alpha = 0.45f), 3.3f * u, Offset(headCenter.x + 9.5f * u + eyeShift, headCenter.y + 4f * u))

    // Laughing smile
    drawArc(
        color = Color(0xFF9F1239),
        startAngle = 15f,
        sweepAngle = 150f,
        useCenter = true,
        topLeft = Offset(headCenter.x - 5.5f * u + eyeShift, headCenter.y + 2.5f * u),
        size = Size(11f * u, 7.5f * u)
    )
}

private fun DrawScope.drawBeachBall(
    center: Offset,
    radius: Float,
    spinDeg: Float
) {
    rotate(degrees = spinDeg, pivot = center) {
        drawCircle(color = Color.White, radius = radius, center = center)
        val segments = listOf(
            0f to Color(0xFFEF4444),
            120f to Color(0xFF3B82F6),
            240f to Color(0xFFFACC15)
        )
        segments.forEach { (startAngle, color) ->
            drawArc(
                color = color,
                startAngle = startAngle,
                sweepAngle = 60f,
                useCenter = true,
                topLeft = Offset(center.x - radius, center.y - radius),
                size = Size(radius * 2f, radius * 2f)
            )
        }
        drawCircle(color = Color.White, radius = radius * 0.25f, center = center)
    }
    // Spherical glossy highlight overlay (unrotated)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color.White.copy(alpha = 0.55f), Color.Transparent),
            center = Offset(center.x - radius * 0.35f, center.y - radius * 0.35f),
            radius = radius * 0.7f
        ),
        radius = radius,
        center = center
    )
}

private fun DrawScope.drawButterfly(
    center: Offset,
    sizePx: Float,
    wingWidthRatio: Float,
    color: Color,
    accent: Color,
    tiltDeg: Float
) {
    rotate(degrees = tiltDeg, pivot = center) {
        val w = sizePx * wingWidthRatio
        val h = sizePx * 0.85f
        // Upper wings
        drawOval(color, Offset(center.x - w * 1.05f, center.y - h * 0.9f), Size(w, h))
        drawOval(color, Offset(center.x + w * 0.05f, center.y - h * 0.9f), Size(w, h))
        // Lower wings
        drawOval(color.copy(alpha = 0.9f), Offset(center.x - w * 0.8f, center.y - h * 0.05f), Size(w * 0.75f, h * 0.72f))
        drawOval(color.copy(alpha = 0.9f), Offset(center.x + w * 0.05f, center.y - h * 0.05f), Size(w * 0.75f, h * 0.72f))
        // Wing spots
        drawCircle(accent, w * 0.18f, Offset(center.x - w * 0.55f, center.y - h * 0.45f))
        drawCircle(accent, w * 0.18f, Offset(center.x + w * 0.55f, center.y - h * 0.45f))
        // Body
        drawLine(
            color = Color(0xFF3E2723),
            start = Offset(center.x, center.y - h * 0.55f),
            end = Offset(center.x, center.y + h * 0.55f),
            strokeWidth = 2.2f,
            cap = StrokeCap.Round
        )
    }
}

private fun DrawScope.drawSongbird(
    center: Offset,
    span: Float,
    wingCycle: Float
) {
    val flap = sin(wingCycle) * span * 0.42f
    val path = Path().apply {
        moveTo(center.x - span, center.y - flap)
        quadraticTo(center.x - span * 0.45f, center.y - span * 0.25f - flap * 0.4f, center.x, center.y)
        quadraticTo(center.x + span * 0.45f, center.y - span * 0.25f - flap * 0.4f, center.x + span, center.y - flap)
    }
    drawPath(
        path = path,
        color = Color(0xFF334155).copy(alpha = 0.75f),
        style = Stroke(width = 2.4f, cap = StrokeCap.Round)
    )
}

private fun DrawScope.drawSparkleStar(
    center: Offset,
    radius: Float,
    color: Color
) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x, center.y, center.x + radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + radius)
        quadraticTo(center.x, center.y, center.x - radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - radius)
        close()
    }
    drawPath(path, color)
}
