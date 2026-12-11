package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.VocabularyRepository
import com.example.model.QuizStyle
import com.example.ui.screens.ActiveQuizScreen
import com.example.ui.screens.FlashcardLearningScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearningCategoriesScreen
import com.example.ui.screens.QuizCategoryPickerScreen
import com.example.ui.screens.QuizHubScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.ScreenDestination
import com.example.viewmodel.WordWonderViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                WordWonderApp()
            }
        }
    }
}

@Composable
fun WordWonderApp(
    viewModel: WordWonderViewModel = viewModel()
) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.pronunciationManager.isSpeaking.collectAsStateWithLifecycle()
    val ttsReady by viewModel.pronunciationManager.ttsReady.collectAsStateWithLifecycle()
    val quizSession by viewModel.quizSession.collectAsStateWithLifecycle()
    val learningCategoriesGridState = rememberLazyGridState()
    val quizCategoriesGridState = rememberLazyGridState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { _ ->
        AnimatedContent(
            targetState = currentScreen,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "screen_transition",
            modifier = Modifier.fillMaxSize()
        ) { destination ->
            when (destination) {
                is ScreenDestination.Home -> {
                    HomeScreen(
                        onStartLearningClick = { viewModel.navigateToLearningCategories() },
                        onStartQuizClick = { viewModel.navigateToQuizHub() }
                    )
                }

                is ScreenDestination.LearningCategories -> {
                    LearningCategoriesScreen(
                        categories = viewModel.categories,
                        onCategoryClick = { catId, wordIdx ->
                            viewModel.openCategoryFlashcards(catId, wordIdx)
                        },
                        onBackClick = { viewModel.navigateToHome() },
                        gridState = learningCategoriesGridState,
                        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
                    )
                }

                is ScreenDestination.FlashcardPager -> {
                    val category = VocabularyRepository.getCategoryById(destination.categoryId)
                        ?: viewModel.categories.first()
                    FlashcardLearningScreen(
                        category = category,
                        initialWordIndex = destination.initialWordIndex,
                        isSpeaking = isSpeaking,
                        ttsReady = ttsReady,
                        onPageChanged = { pageIdx ->
                            viewModel.onFlashcardPageChanged(category, pageIdx)
                        },
                        onSpeakWord = { word ->
                            viewModel.speakWord(word, slowMode = false)
                        },
                        onBackClick = { viewModel.navigateToLearningCategories() },
                        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
                    )
                }

                is ScreenDestination.QuizHub -> {
                    QuizHubScreen(
                        onStartAllCategoriesQuiz = {
                            viewModel.startQuiz(
                                categoryId = null,
                                questionCount = 10,
                                quizStyle = QuizStyle.PICTURE_AND_CLUE
                            )
                        },
                        onSelectSpecificCategoryClick = {
                            viewModel.navigateToQuizCategoryPicker()
                        },
                        onBackClick = { viewModel.navigateToHome() },
                        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
                    )
                }

                is ScreenDestination.QuizCategoryPicker -> {
                    QuizCategoryPickerScreen(
                        categories = viewModel.categories,
                        onCategorySelected = { catId ->
                            viewModel.startQuiz(
                                categoryId = catId,
                                questionCount = 10,
                                quizStyle = QuizStyle.PICTURE_AND_CLUE
                            )
                        },
                        onBackClick = { viewModel.navigateToQuizHub() },
                        gridState = quizCategoriesGridState,
                        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
                    )
                }

                is ScreenDestination.QuizActive -> {
                    ActiveQuizScreen(
                        quizSession = quizSession,
                        onSelectOption = { option ->
                            viewModel.selectAndSubmitQuizOption(option)
                        },
                        onNextQuestion = {
                            viewModel.nextQuizQuestion()
                        },
                        onSpeakWord = { word ->
                            viewModel.speakWord(word, slowMode = false)
                        },
                        onPlayAgain = {
                            viewModel.startQuiz(
                                categoryId = quizSession.categoryId,
                                questionCount = quizSession.totalQuestions,
                                quizStyle = quizSession.quizStyle
                            )
                        },
                        onBackToQuizHub = {
                            viewModel.navigateToQuizHub()
                        },
                        onBackToHome = {
                            viewModel.navigateToHome()
                        },
                        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
                    )
                }
            }
        }
    }
}
