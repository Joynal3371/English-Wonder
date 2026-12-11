package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AllInclusive
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.QuizSessionState
import com.example.model.WordCategory
import com.example.model.WordItem
import com.example.ui.components.BlurredCategoriesBackground
import com.example.ui.components.RealisticWordVisual
import com.example.ui.components.drawIntricateCategoriesBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizHubScreen(
    onStartAllCategoriesQuiz: () -> Unit,
    onSelectSpecificCategoryClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBackClick)

    Column(
        modifier = modifier
            .fillMaxSize()
            .drawBehind { drawIntricateCategoriesBackground() }
    ) {
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.quizzes_title),
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                )
            },
            navigationIcon = {
                Surface(
                    color = Color.White,
                    shape = CircleShape,
                    shadowElevation = 3.dp,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(48.dp)
                        .border(1.dp, Color(0xFFE2E8F0), CircleShape)
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("quiz_hub_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back_button),
                            tint = Color(0xFF0F172A)
                        )
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.White.copy(alpha = 0.56f)
            )
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                color = Color.White.copy(alpha = 0.86f),
                shape = RoundedCornerShape(30.dp),
                shadowElevation = 6.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 460.dp)
                    .border(1.5.dp, Color.White, RoundedCornerShape(30.dp))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 26.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Text(
                        text = "Choose Quiz Mode",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F172A)
                        ),
                        textAlign = TextAlign.Center
                    )

                // Button 1: All Categories
                TactileActionButton(
                    title = stringResource(R.string.all_categories_btn),
                    subtitle = "Mixed questions from every topic",
                    icon = Icons.Filled.AllInclusive,
                    gradientColors = listOf(Color(0xFFF97316), Color(0xFFFBBF24)),
                    lipColor = Color(0xFFEA580C),
                    onClick = onStartAllCategoriesQuiz,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_all_categories_button")
                )

                    // Button 2: Select a Category
                    TactileActionButton(
                        title = stringResource(R.string.select_category_btn),
                        subtitle = "Pick one category to play",
                        icon = Icons.Filled.Category,
                        gradientColors = listOf(Color(0xFF7C3AED), Color(0xFF2563EB)),
                        lipColor = Color(0xFF5B21B6),
                        onClick = onSelectSpecificCategoryClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("quiz_select_category_button")
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizCategoryPickerScreen(
    categories: List<WordCategory>,
    onCategorySelected: (categoryId: String) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    gridState: LazyGridState = rememberLazyGridState()
) {
    BackHandler(onBack = onBackClick)

    Box(modifier = modifier.fillMaxSize()) {
        BlurredCategoriesBackground()
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.select_category_btn),
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                )
            },
            navigationIcon = {
                Surface(
                    color = Color.White,
                    shape = CircleShape,
                    shadowElevation = 3.dp,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(48.dp)
                        .border(1.dp, Color(0xFFE2E8F0), CircleShape)
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("quiz_picker_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back_button),
                            tint = Color(0xFF0F172A)
                        )
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.White.copy(alpha = 0.56f)
            )
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 156.dp),
            state = gridState,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(categories, key = { it.id }) { category ->
                ColorfulCategoryCard(
                    category = category,
                    onClick = { onCategorySelected(category.id) },
                    testTag = "quiz_category_${category.id}"
                )
            }
        }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActiveQuizScreen(
    quizSession: QuizSessionState,
    onSelectOption: (WordItem) -> Unit,
    onNextQuestion: () -> Unit,
    onSpeakWord: (String) -> Unit,
    onPlayAgain: () -> Unit,
    onBackToQuizHub: () -> Unit,
    onBackToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBackToQuizHub)

    if (quizSession.isCompleted) {
        ColorfulQuizResultsView(
            quizSession = quizSession,
            onPlayAgain = onPlayAgain,
            onBackToQuizHub = onBackToQuizHub,
            onBackToHome = onBackToHome,
            modifier = modifier
        )
        return
    }

    val currentQuestion = quizSession.questions.getOrNull(quizSession.currentIndex) ?: return
    val targetWord = currentQuestion.targetWord
    val accent = Color(targetWord.primaryColorHex)
    val softColor = Color(targetWord.secondaryColorHex)

    Column(
        modifier = modifier
            .fillMaxSize()
            .drawBehind { drawIntricateCategoriesBackground(subtle = true) }
    ) {
        TopAppBar(
            title = {
                Text(
                    text = quizSession.categoryTitle,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            navigationIcon = {
                Surface(
                    color = Color.White,
                    shape = CircleShape,
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(42.dp)
                ) {
                    IconButton(
                        onClick = onBackToQuizHub,
                        modifier = Modifier.testTag("quiz_active_back_button")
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
                        text = "${currentQuestion.questionNumber} / ${currentQuestion.totalQuestions}",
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
            progress = { currentQuestion.questionNumber.toFloat() / currentQuestion.totalQuestions.toFloat() },
            color = accent,
            trackColor = softColor,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(6.dp)
                .clip(RoundedCornerShape(50))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Large AI-Generated Realistic Picture + Speaker Button
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .border(2.dp, accent.copy(alpha = 0.22f), RoundedCornerShape(26.dp))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    RealisticWordVisual(
                        wordItem = targetWord,
                        cornerRadius = 18.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    )

                    FilledIconButton(
                        onClick = { onSpeakWord(targetWord.word) },
                        shape = CircleShape,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = accent
                        ),
                        modifier = Modifier
                            .size(52.dp)
                            .testTag("quiz_question_speaker")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = stringResource(R.string.pronounce_word),
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }

            // 4 Clean Option Cards
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                currentQuestion.options.forEachIndexed { idx, optionWord ->
                    val isSelected = quizSession.selectedOptionId == optionWord.id
                    val isTarget = optionWord.id == targetWord.id
                    val submitted = quizSession.isAnswerSubmitted

                    val bgColor = when {
                        !submitted -> MaterialTheme.colorScheme.surface
                        isTarget -> Color(0xFFD1FAE5)
                        isSelected && !isTarget -> Color(0xFFFFE4E6)
                        else -> MaterialTheme.colorScheme.surface
                    }

                    val borderColor = when {
                        !submitted -> accent.copy(alpha = 0.25f)
                        isTarget -> Color(0xFF10B981)
                        isSelected && !isTarget -> Color(0xFFF43F5E)
                        else -> Color(0xFFE2E8F0)
                    }

                    Surface(
                        color = bgColor,
                        shape = RoundedCornerShape(16.dp),
                        tonalElevation = if (!submitted) 2.dp else 0.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(enabled = !submitted) {
                                onSelectOption(optionWord)
                            }
                            .border(2.dp, borderColor, RoundedCornerShape(16.dp))
                            .testTag("quiz_option_$idx")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 15.dp)
                        ) {
                            Text(
                                text = optionWord.word,
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            if (submitted) {
                                if (isTarget) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "Correct",
                                        tint = Color(0xFF10B981),
                                        modifier = Modifier.size(24.dp)
                                    )
                                } else if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Filled.Cancel,
                                        contentDescription = "Incorrect",
                                        tint = Color(0xFFF43F5E),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (quizSession.isAnswerSubmitted) {
                Button(
                    onClick = onNextQuestion,
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("quiz_next_button")
                ) {
                    Text(
                        text = if (quizSession.currentIndex + 1 < quizSession.totalQuestions) {
                            "Next"
                        } else {
                            "Finish Quiz"
                        },
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun ColorfulQuizResultsView(
    quizSession: QuizSessionState,
    onPlayAgain: () -> Unit,
    onBackToQuizHub: () -> Unit,
    onBackToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ratio = if (quizSession.totalQuestions > 0) {
        quizSession.correctCount.toFloat() / quizSession.totalQuestions.toFloat()
    } else 0f

    val stars = when {
        ratio >= 0.9f -> 3
        ratio >= 0.6f -> 2
        quizSession.correctCount > 0 -> 1
        else -> 0
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawBehind { drawIntricateCategoriesBackground(subtle = true) }
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, Color(0xFFE0EDFF), RoundedCornerShape(30.dp))
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (i in 1..3) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = null,
                            tint = if (i <= stars) Color(0xFFF59E0B) else Color(0xFFE2E8F0),
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = when (stars) {
                        3 -> "Amazing Job!"
                        2 -> "Great Work!"
                        else -> "Nice Try!"
                    },
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = quizSession.categoryTitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(22.dp))

                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = "${quizSession.correctCount} / ${quizSession.totalQuestions}",
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier.padding(horizontal = 32.dp, vertical = 14.dp)
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                Button(
                    onClick = onPlayAgain,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("quiz_play_again_button")
                ) {
                    Icon(imageVector = Icons.Filled.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Play Again")
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = onBackToQuizHub,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("quiz_choose_category_button")
                ) {
                    Text("Quiz Menu")
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = onBackToHome,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("quiz_home_button")
                ) {
                    Text("Home")
                }
            }
        }
    }
}
