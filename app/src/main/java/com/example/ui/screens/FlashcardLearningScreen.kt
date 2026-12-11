package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.WordCategory
import com.example.model.WordItem
import com.example.ui.components.RealisticWordVisual
import com.example.ui.components.drawIntricateCategoriesBackground
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashcardLearningScreen(
    category: WordCategory,
    initialWordIndex: Int,
    isSpeaking: Boolean,
    onPageChanged: (Int) -> Unit,
    onSpeakWord: (word: String) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    ttsReady: Boolean = true
) {
    BackHandler(onBack = onBackClick)

    val words = category.words
    val pagerState = rememberPagerState(
        initialPage = initialWordIndex.coerceIn(0, (words.size - 1).coerceAtLeast(0)),
        pageCount = { words.size }
    )
    val coroutineScope = rememberCoroutineScope()
    val accent = Color(category.accentColorHex)
    val softColor = Color(category.containerColorHex)

    LaunchedEffect(pagerState.currentPage) {
        onPageChanged(pagerState.currentPage)
    }

    LaunchedEffect(pagerState.currentPage, ttsReady) {
        if (ttsReady) {
            words.getOrNull(pagerState.currentPage)?.let { wordItem ->
                onSpeakWord(wordItem.word)
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .drawBehind { drawIntricateCategoriesBackground(subtle = true) }
    ) {
        TopAppBar(
            title = {
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
                )
            },
            navigationIcon = {
                Surface(
                    color = Color.White,
                    shape = CircleShape,
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(44.dp)
                        .border(1.dp, Color(0xFFE2E8F0), CircleShape)
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("flashcard_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back_button)
                        )
                    }
                }
            },
            actions = {
                Surface(
                    color = softColor,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.padding(end = 16.dp)
                ) {
                    Text(
                        text = "${pagerState.currentPage + 1} / ${words.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            )
        )

        LinearProgressIndicator(
            progress = { (pagerState.currentPage + 1).toFloat() / words.size.toFloat() },
            color = accent,
            trackColor = softColor,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(6.dp)
                .clip(RoundedCornerShape(50))
        )

        // Centered flashcard stage with left/right sharp chevron buttons vertically centered on page
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            HorizontalPager(
                state = pagerState,
                contentPadding = PaddingValues(0.dp),
                pageSpacing = 0.dp,
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("word_horizontal_pager")
            ) { pageIndex ->
                val wordItem = words[pageIndex]
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                ) {
                    WordFlashcard(
                        wordItem = wordItem,
                        isSpeaking = isSpeaking,
                        accentColor = accent,
                        softColor = softColor,
                        onSpeakClick = { onSpeakWord(wordItem.word) }
                    )
                }
            }

            // Center-Left Chevron Button
            CenterChevronButton(
                isNext = false,
                enabled = pagerState.currentPage > 0,
                contentDescription = stringResource(R.string.prev_word),
                onClick = {
                    if (pagerState.currentPage > 0) {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage - 1)
                        }
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 2.dp)
                    .testTag("prev_word_button")
            )

            // Center-Right Chevron Button
            CenterChevronButton(
                isNext = true,
                enabled = pagerState.currentPage < words.size - 1,
                contentDescription = stringResource(R.string.next_word),
                onClick = {
                    if (pagerState.currentPage < words.size - 1) {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 2.dp)
                    .testTag("next_word_button")
            )
        }
    }
}

@Composable
private fun CenterChevronButton(
    isNext: Boolean,
    enabled: Boolean,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .size(width = 48.dp, height = 64.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White.copy(alpha = if (enabled) 0.86f else 0.35f))
            .border(
                width = 1.dp,
                color = Color(0xFFE2E8F0).copy(alpha = if (enabled) 0.9f else 0.4f),
                shape = RoundedCornerShape(24.dp)
            )
            .semantics {
                this.contentDescription = contentDescription
                this.role = Role.Button
            }
            .clickable(
                enabled = enabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(bounded = false, radius = 28.dp),
                onClick = onClick
            )
    ) {
        val chevronColor = Color(0xFF0F172A).copy(alpha = if (enabled) 0.90f else 0.16f)
        Canvas(
            modifier = Modifier.size(width = 18.dp, height = 34.dp)
        ) {
            val w = size.width
            val h = size.height
            val thickness = w * 0.27f
            val path = Path().apply {
                if (isNext) {
                    // Clean sharp '>' chevron matching reference icon
                    moveTo(0f, 0f)
                    lineTo(thickness, 0f)
                    lineTo(w, h * 0.5f)
                    lineTo(thickness, h)
                    lineTo(0f, h)
                    lineTo(w - thickness, h * 0.5f)
                    close()
                } else {
                    // Clean sharp '<' chevron mirrored
                    moveTo(w, 0f)
                    lineTo(w - thickness, 0f)
                    lineTo(0f, h * 0.5f)
                    lineTo(w - thickness, h)
                    lineTo(w, h)
                    lineTo(thickness, h * 0.5f)
                    close()
                }
            }
            drawPath(path = path, color = chevronColor)
        }
    }
}

@Composable
private fun WordFlashcard(
    wordItem: WordItem,
    isSpeaking: Boolean,
    accentColor: Color,
    softColor: Color,
    onSpeakClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "speaker_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isSpeaking) 1.09f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 450),
            repeatMode = RepeatMode.Reverse
        ),
        label = "speaker_scale"
    )

    Card(
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
        modifier = Modifier
            .fillMaxSize()
            .border(
                width = 2.dp,
                color = accentColor.copy(alpha = 0.22f),
                shape = RoundedCornerShape(30.dp)
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Large offline bundled illustration
            RealisticWordVisual(
                wordItem = wordItem,
                cornerRadius = 22.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Word only — zero phonetic notation, zero example sentences
            Text(
                text = wordItem.word,
                style = MaterialTheme.typography.displayLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.testTag("flashcard_word_title")
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Tactile 3D-feel Speaker Button with soft halo
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(80.dp)
                    .scale(pulseScale)
                    .clip(CircleShape)
                    .background(softColor)
                    .padding(7.dp)
                    .clip(CircleShape)
                    .background(accentColor)
                    .clickable(onClick = onSpeakClick)
                    .testTag("speaker_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = stringResource(R.string.pronounce_word),
                    tint = Color.White,
                    modifier = Modifier.size(34.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}
