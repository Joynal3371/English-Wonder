package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.AnimatedParkScene
import com.example.ui.theme.FredokaFontFamily

@Composable
fun HomeScreen(
    onStartLearningClick: () -> Unit,
    onStartQuizClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val compactHeight = maxHeight < 660.dp
        val bannerTopOffset = if (compactHeight) maxHeight * 0.22f else maxHeight * 0.24f

        // 1. Edge-to-edge fixed sunny park theme with individually animated elements
        AnimatedParkScene(
            backgroundResId = R.drawable.img_park_fixed_bg,
            modifier = Modifier.fillMaxSize()
        )

        // Subtle atmospheric bottom edge scrim so buttons remain crisp without covering the scene
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Transparent,
                            0.74f to Color.Transparent,
                            1.0f to Color(0xFF0F172A).copy(alpha = 0.28f)
                        )
                    )
                )
        )

        // 2. Safe-area foreground overlay for the Paper Bunting Title Banner and Action Buttons
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 16.dp, vertical = if (compactHeight) 10.dp else 14.dp)
        ) {
            // Craft paper swallowtail bunting banner spelling "ENGLISH WONDER" along the open sky horizon
            PaperBuntingBanner(
                compact = compactHeight,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = bannerTopOffset)
                    .widthIn(max = 460.dp)
                    .fillMaxWidth()
            )

            // Action Buttons ("Learn English" above "Play Quizzes") cleanly showing only their main titles
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (compactHeight) 42.dp else 58.dp)
                    .widthIn(max = 316.dp)
                    .fillMaxWidth()
            ) {
                VideoOverlayActionPill(
                    title = stringResource(R.string.btn_learning_title),
                    icon = Icons.AutoMirrored.Filled.MenuBook,
                    gradientColors = listOf(Color(0xFF3B82F6), Color(0xFF1D4ED8)),
                    lipColor = Color(0xFF1E40AF),
                    onClick = onStartLearningClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("learning_button")
                )

                VideoOverlayActionPill(
                    title = stringResource(R.string.btn_quiz_title),
                    icon = Icons.Filled.Quiz,
                    gradientColors = listOf(Color(0xFFF59E0B), Color(0xFFEA580C)),
                    lipColor = Color(0xFFC2410C),
                    onClick = onStartQuizClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quizzes_button")
                )
            }
        }
    }
}

private data class BuntingFlagSpec(
    val letter: Char,
    val paperColor: Color,
    val paperDarkShade: Color,
    val baseTiltDeg: Float
)

@Composable
private fun PaperBuntingBanner(
    compact: Boolean,
    modifier: Modifier = Modifier
) {
    val bannerDesc = stringResource(R.string.app_name)
    val orange = Color(0xFFEA580C)
    val orangeShade = Color(0xFFC2410C)
    val crimson = Color(0xFFBE123C)
    val crimsonShade = Color(0xFF9F1239)
    val navy = Color(0xFF1E3A8A)
    val navyShade = Color(0xFF172554)
    val gold = Color(0xFFEAB308)
    val goldShade = Color(0xFFCA8A04)
    val green = Color(0xFF4D7C0F)
    val greenShade = Color(0xFF3F6212)

    val topRowFlags = remember {
        listOf(
            BuntingFlagSpec('E', orange, orangeShade, -4.5f),
            BuntingFlagSpec('N', crimson, crimsonShade, 2.5f),
            BuntingFlagSpec('G', navy, navyShade, -2.0f),
            BuntingFlagSpec('L', gold, goldShade, 3.0f),
            BuntingFlagSpec('I', green, greenShade, -2.5f),
            BuntingFlagSpec('S', orange, orangeShade, 3.5f),
            BuntingFlagSpec('H', crimson, crimsonShade, -4.0f)
        )
    }

    val bottomRowFlags = remember {
        listOf(
            BuntingFlagSpec('W', navy, navyShade, -4.0f),
            BuntingFlagSpec('O', gold, goldShade, 3.0f),
            BuntingFlagSpec('N', green, greenShade, -2.5f),
            BuntingFlagSpec('D', orange, orangeShade, 2.5f),
            BuntingFlagSpec('E', crimson, crimsonShade, -3.0f),
            BuntingFlagSpec('R', navy, navyShade, 4.0f)
        )
    }

    val infiniteTransition = rememberInfiniteTransition(label = "bunting_breeze")
    val swayPhase by infiniteTransition.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bunting_sway"
    )

    BoxWithConstraints(
        modifier = modifier
            .testTag("paper_bunting_banner")
            .semantics { contentDescription = bannerDesc }
    ) {
        val maxFlagW = ((maxWidth - 44.dp) / 7f).coerceIn(30.dp, 46.dp)
        val flagWidth = if (compact) minOf(maxFlagW, 38.dp) else maxFlagW
        val flagHeight = flagWidth * 1.28f
        val letterSize = flagWidth.value * 0.56f

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            PaperBuntingGarlandRow(
                flags = topRowFlags,
                flagWidth = flagWidth,
                flagHeight = flagHeight,
                letterSize = letterSize,
                swayPhase = swayPhase,
                maxCenterSag = if (compact) 8.dp else 11.dp
            )

            PaperBuntingGarlandRow(
                flags = bottomRowFlags,
                flagWidth = flagWidth,
                flagHeight = flagHeight,
                letterSize = letterSize,
                swayPhase = -swayPhase * 0.85f,
                maxCenterSag = if (compact) 7.dp else 10.dp
            )
        }
    }
}

@Composable
private fun PaperBuntingGarlandRow(
    flags: List<BuntingFlagSpec>,
    flagWidth: Dp,
    flagHeight: Dp,
    letterSize: Float,
    swayPhase: Float,
    maxCenterSag: Dp,
    modifier: Modifier = Modifier
) {
    val gap = 5.dp
    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier.fillMaxWidth()
    ) {
        // Natural brown twisted twine draping smoothly across the exact punched-hole curve
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(flagHeight * 0.55f)
        ) {
            val holeYLocal = flagHeight.toPx() * 0.13f
            val sagPx = maxCenterSag.toPx()
            val totalRowW = flags.size * flagWidth.toPx() + (flags.size - 1) * gap.toPx()
            val startX = (size.width - totalRowW) * 0.5f
            val endX = startX + totalRowW
            val midX = size.width * 0.5f

            val twinePath = Path().apply {
                moveTo(0f, (holeYLocal - sagPx * 0.4f).coerceAtLeast(2f))
                quadraticTo(startX * 0.5f, holeYLocal * 0.85f, startX, holeYLocal)
                quadraticTo(midX, holeYLocal + sagPx * 2.0f, endX, holeYLocal)
                quadraticTo(
                    endX + (size.width - endX) * 0.5f,
                    holeYLocal * 0.85f,
                    size.width,
                    (holeYLocal - sagPx * 0.4f).coerceAtLeast(2f)
                )
            }
            // Subtle drop shadow under twine
            drawPath(
                path = twinePath,
                color = Color.Black.copy(alpha = 0.22f),
                style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round)
            )
            // Main brown craft twine
            drawPath(
                path = twinePath,
                color = Color(0xFF8B6544),
                style = Stroke(width = 2.0.dp.toPx(), cap = StrokeCap.Round)
            )
            // Warm highlight strand along top of twine
            drawPath(
                path = twinePath,
                color = Color(0xFFC29B74).copy(alpha = 0.65f),
                style = Stroke(width = 0.9.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        // Individual swallowtail cardstock letter flags hung along the quadratic curve
        Row(
            horizontalArrangement = Arrangement.spacedBy(gap, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.Top,
            modifier = Modifier.fillMaxWidth()
        ) {
            val halfSpan = (flags.size - 1).coerceAtLeast(1) / 2f
            flags.forEachIndexed { index, spec ->
                val normU = (index - halfSpan) / halfSpan
                val curveSagDp = maxCenterSag.value * (1f - normU * normU)
                val swayTilt = spec.baseTiltDeg + swayPhase * (if (index % 2 == 0) 1.6f else -1.4f)
                PaperSwallowtailFlag(
                    letter = spec.letter,
                    paperColor = spec.paperColor,
                    paperDarkShade = spec.paperDarkShade,
                    tiltDegrees = swayTilt,
                    letterSizeSp = letterSize,
                    modifier = Modifier
                        .offset(y = curveSagDp.dp)
                        .width(flagWidth)
                        .height(flagHeight)
                )
            }
        }
    }
}

@Composable
private fun PaperSwallowtailFlag(
    letter: Char,
    paperColor: Color,
    paperDarkShade: Color,
    tiltDegrees: Float,
    letterSizeSp: Float,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier.graphicsLayer {
            rotationZ = tiltDegrees
            transformOrigin = TransformOrigin(0.5f, 0.08f)
        }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val notchDepth = h * 0.24f
            val notchApexY = h - notchDepth
            val topInset = w * 0.02f

            // Soft drop shadow behind cardstock pennant
            val shadowOffsetX = 2.dp.toPx()
            val shadowOffsetY = 3.dp.toPx()
            val shadowPath = Path().apply {
                moveTo(topInset + shadowOffsetX, shadowOffsetY)
                lineTo(w - topInset + shadowOffsetX, shadowOffsetY)
                lineTo(w + shadowOffsetX, h + shadowOffsetY)
                lineTo(w * 0.5f + shadowOffsetX, notchApexY + shadowOffsetY)
                lineTo(shadowOffsetX, h + shadowOffsetY)
                close()
            }
            drawPath(
                path = shadowPath,
                color = Color.Black.copy(alpha = 0.25f)
            )

            // Main swallowtail cardstock silhouette
            val flagPath = Path().apply {
                moveTo(topInset, 0f)
                lineTo(w - topInset, 0f)
                lineTo(w, h)
                lineTo(w * 0.5f, notchApexY)
                lineTo(0f, h)
                close()
            }
            drawPath(
                path = flagPath,
                brush = Brush.verticalGradient(
                    colors = listOf(paperColor, paperDarkShade),
                    startY = 0f,
                    endY = h
                )
            )

            // Crisp paper bevel rim
            drawPath(
                path = flagPath,
                color = Color.White.copy(alpha = 0.24f),
                style = Stroke(width = 1.dp.toPx())
            )

            // Punched corner holes & brown twine loops threading into the holes
            val holeRadius = (w * 0.068f).coerceAtLeast(2.2f)
            val holeY = h * 0.13f
            val leftHoleCenter = Offset(w * 0.18f, holeY)
            val rightHoleCenter = Offset(w * 0.82f, holeY)

            // Punched hole shadows/openings
            drawCircle(
                color = Color(0xFF2B2118).copy(alpha = 0.72f),
                radius = holeRadius,
                center = leftHoleCenter
            )
            drawCircle(
                color = Color(0xFF2B2118).copy(alpha = 0.72f),
                radius = holeRadius,
                center = rightHoleCenter
            )

            // Twine thread tying into each punched corner hole
            drawLine(
                color = Color(0xFF9C7654),
                start = Offset(0f, holeY * 0.65f),
                end = leftHoleCenter,
                strokeWidth = 1.7.dp.toPx(),
                cap = StrokeCap.Round
            )
            drawLine(
                color = Color(0xFF9C7654),
                start = rightHoleCenter,
                end = Offset(w, holeY * 0.65f),
                strokeWidth = 1.7.dp.toPx(),
                cap = StrokeCap.Round
            )
        }

        // Single bold alphabet letter centered neatly in upper cardstock body above the V-notch
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 6.dp, bottom = 11.dp)
        ) {
            Text(
                text = letter.toString(),
                style = TextStyle(
                    fontFamily = FredokaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = letterSizeSp.sp,
                    color = Color.Black.copy(alpha = 0.28f)
                ),
                modifier = Modifier.offset(x = 1.dp, y = 1.5.dp)
            )
            Text(
                text = letter.toString(),
                style = TextStyle(
                    fontFamily = FredokaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = letterSizeSp.sp,
                    color = Color.White
                )
            )
        }
    }
}

@Composable
private fun VideoOverlayActionPill(
    title: String,
    icon: ImageVector,
    gradientColors: List<Color>,
    lipColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(22.dp))
            .clip(RoundedCornerShape(22.dp))
            .background(lipColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(color = Color.White),
                onClick = onClick
            )
            .padding(bottom = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Brush.horizontalGradient(gradientColors))
                .border(1.2.dp, Color.White.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Surface(
                color = Color.White.copy(alpha = 0.24f),
                shape = CircleShape,
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = Color.White,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.size(14.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = FredokaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 19.sp,
                    lineHeight = 22.sp,
                    color = Color.White
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun TactileActionButton(
    title: String,
    subtitle: String,
    icon: ImageVector,
    gradientColors: List<Color>,
    lipColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(24.dp))
            .background(lipColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(color = Color.White),
                onClick = onClick
            )
            .padding(bottom = 5.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(Brush.horizontalGradient(gradientColors))
                .border(
                    width = 1.dp,
                    color = Color.White.copy(alpha = 0.28f),
                    shape = RoundedCornerShape(22.dp)
                )
                .padding(horizontal = 20.dp, vertical = 17.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Surface(
                    color = Color.White.copy(alpha = 0.24f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .size(54.dp)
                        .border(
                            width = 1.dp,
                            color = Color.White.copy(alpha = 0.28f),
                            shape = RoundedCornerShape(16.dp)
                        )
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = FredokaFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            lineHeight = 26.sp,
                            color = Color.White
                        )
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color.White.copy(alpha = 0.92f),
                            fontWeight = FontWeight.Medium,
                            fontSize = 13.5.sp
                        )
                    )
                }
            }
        }
    }
}
