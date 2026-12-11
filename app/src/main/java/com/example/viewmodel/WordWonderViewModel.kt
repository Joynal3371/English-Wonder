package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ProgressDataStore
import com.example.data.VocabularyRepository
import com.example.model.QuizSessionState
import com.example.model.QuizStyle
import com.example.model.WordCategory
import com.example.model.WordItem
import com.example.speech.PronunciationManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed class ScreenDestination {
    data object Home : ScreenDestination()
    data object LearningCategories : ScreenDestination()
    data class FlashcardPager(
        val categoryId: String,
        val initialWordIndex: Int = 0
    ) : ScreenDestination()
    data object QuizHub : ScreenDestination()
    data object QuizCategoryPicker : ScreenDestination()
    data object QuizActive : ScreenDestination()
}

class WordWonderViewModel(application: Application) : AndroidViewModel(application) {

    private val progressDataStore = ProgressDataStore(application.applicationContext)
    val pronunciationManager = PronunciationManager(application.applicationContext)

    val categories: List<WordCategory> = VocabularyRepository.allCategories
    val allWords: List<WordItem> = VocabularyRepository.allWords

    private val _currentScreen = MutableStateFlow<ScreenDestination>(ScreenDestination.Home)
    val currentScreen: StateFlow<ScreenDestination> = _currentScreen.asStateFlow()

    private val _quizSession = MutableStateFlow(
        QuizSessionState(
            categoryId = null,
            categoryTitle = "All Categories"
        )
    )
    val quizSession: StateFlow<QuizSessionState> = _quizSession.asStateFlow()

    fun navigateToHome() {
        pronunciationManager.stop()
        _currentScreen.value = ScreenDestination.Home
    }

    fun navigateToLearningCategories() {
        pronunciationManager.stop()
        _currentScreen.value = ScreenDestination.LearningCategories
    }

    fun openCategoryFlashcards(categoryId: String, initialWordIndex: Int = 0) {
        _currentScreen.value = ScreenDestination.FlashcardPager(
            categoryId = categoryId,
            initialWordIndex = initialWordIndex
        )
        val category = VocabularyRepository.getCategoryById(categoryId)
        val initialWord = category?.words?.getOrNull(initialWordIndex)
        if (initialWord != null) {
            markWordVisited(initialWord.id)
        }
    }

    fun onFlashcardPageChanged(category: WordCategory, pageIndex: Int) {
        val current = category.words.getOrNull(pageIndex)
        if (current != null) {
            markWordVisited(current.id)
        }
    }

    fun navigateToQuizHub() {
        pronunciationManager.stop()
        _currentScreen.value = ScreenDestination.QuizHub
    }

    fun navigateToQuizCategoryPicker() {
        pronunciationManager.stop()
        _currentScreen.value = ScreenDestination.QuizCategoryPicker
    }

    private var hasSpokenHomeWelcome = false

    fun speakWord(word: String, slowMode: Boolean = false) {
        pronunciationManager.speakWord(word, slowMode)
    }

    fun speakWelcomeDuet() {
        pronunciationManager.speakWelcomeDuet()
    }

    fun speakGirlInvite(fallbackText: String) {
        pronunciationManager.speakKidLine(com.example.speech.KidSpeaker.LILY, fallbackText)
    }

    fun speakBoyInvite(fallbackText: String) {
        pronunciationManager.speakKidLine(com.example.speech.KidSpeaker.LEO, fallbackText)
    }

    fun triggerHomeWelcomeIfNeeded() {
        if (!hasSpokenHomeWelcome) {
            hasSpokenHomeWelcome = true
            pronunciationManager.speakWelcomeDuet()
        }
    }

    fun markWordVisited(wordId: Int) {
        viewModelScope.launch {
            progressDataStore.markWordVisited(wordId)
        }
    }

    fun startQuiz(
        categoryId: String?,
        questionCount: Int = 10,
        quizStyle: QuizStyle = QuizStyle.PICTURE_AND_CLUE
    ) {
        val categoryTitle = if (categoryId == null) {
            "All Categories"
        } else {
            VocabularyRepository.getCategoryById(categoryId)?.title ?: "All Categories"
        }

        val questions = VocabularyRepository.generateQuizQuestions(
            categoryId = categoryId,
            questionCount = questionCount,
            quizStyle = quizStyle
        )

        _quizSession.value = QuizSessionState(
            categoryId = categoryId,
            categoryTitle = categoryTitle,
            quizStyle = quizStyle,
            totalQuestions = questions.size,
            questions = questions,
            currentIndex = 0,
            selectedOptionId = null,
            isAnswerSubmitted = false,
            correctCount = 0,
            missedWords = emptyList(),
            isCompleted = false
        )
        _currentScreen.value = ScreenDestination.QuizActive
    }

    fun selectAndSubmitQuizOption(optionWord: WordItem) {
        val session = _quizSession.value
        if (session.isAnswerSubmitted || session.isCompleted) return
        val currentQ = session.questions.getOrNull(session.currentIndex) ?: return

        val isCorrect = optionWord.id == currentQ.targetWord.id
        pronunciationManager.speakWord(currentQ.targetWord.word, slowMode = false)

        if (isCorrect) {
            markWordVisited(currentQ.targetWord.id)
        }

        _quizSession.update { state ->
            state.copy(
                selectedOptionId = optionWord.id,
                isAnswerSubmitted = true,
                correctCount = if (isCorrect) state.correctCount + 1 else state.correctCount,
                missedWords = if (isCorrect) state.missedWords else (state.missedWords + currentQ.targetWord).distinctBy { it.id }
            )
        }
    }

    fun nextQuizQuestion() {
        val session = _quizSession.value
        val nextIdx = session.currentIndex + 1
        if (nextIdx >= session.questions.size) {
            val ratio = if (session.totalQuestions > 0) {
                session.correctCount.toFloat() / session.totalQuestions.toFloat()
            } else 0f
            val starsEarned = when {
                ratio >= 0.9f -> 3
                ratio >= 0.6f -> 2
                session.correctCount > 0 -> 1
                else -> 0
            }
            viewModelScope.launch {
                if (starsEarned > 0) {
                    progressDataStore.recordQuizResult(starsEarned)
                }
            }
            _quizSession.update { it.copy(isCompleted = true) }
        } else {
            _quizSession.update {
                it.copy(
                    currentIndex = nextIdx,
                    selectedOptionId = null,
                    isAnswerSubmitted = false
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        pronunciationManager.shutdown()
    }
}
