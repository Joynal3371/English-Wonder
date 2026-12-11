package com.example.model

import androidx.compose.ui.graphics.vector.ImageVector

data class WordCategory(
    val id: String,
    val index: Int,
    val title: String,
    val subtitle: String,
    val accentColorHex: Long,
    val containerColorHex: Long,
    val icon: ImageVector,
    val badgeEmoji: String,
    val words: List<WordItem>
)

data class WordItem(
    val id: Int,
    val word: String,
    val phonetic: String,
    val categoryId: String,
    val categoryName: String,
    val definition: String,
    val exampleSentence: String,
    val photoKeyword: String,
    val primaryColorHex: Long,
    val secondaryColorHex: Long,
    val visualSymbol: String
)

enum class QuizStyle(val title: String, val description: String) {
    PICTURE_AND_CLUE("Picture & Definition", "See the realistic picture & clue, then pick the matching word"),
    LISTEN_AND_MATCH("Listen & Choose", "Hear the pronunciation and pick the right word & picture")
}

data class QuizQuestion(
    val questionNumber: Int,
    val totalQuestions: Int,
    val targetWord: WordItem,
    val options: List<WordItem>,
    val quizStyle: QuizStyle
)

data class QuizSessionState(
    val categoryId: String?, // null means ALL 25 categories (500 words)
    val categoryTitle: String,
    val quizStyle: QuizStyle = QuizStyle.PICTURE_AND_CLUE,
    val totalQuestions: Int = 10,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptionId: Int? = null,
    val isAnswerSubmitted: Boolean = false,
    val correctCount: Int = 0,
    val missedWords: List<WordItem> = emptyList(),
    val isCompleted: Boolean = false
)
