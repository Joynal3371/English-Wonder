package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.QuizQuestion
import com.example.model.QuizStyle
import com.example.model.WordCategory
import com.example.model.WordItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "word_wonder_progress")

object VocabularyRepository {

    val allCategories: List<WordCategory> by lazy {
        VocabularyPart1.categories +
            VocabularyPart2.categories +
            VocabularyPart3.categories +
            VocabularyPart4.categories +
            VocabularyPart5.categories
    }

    val allWords: List<WordItem> by lazy {
        allCategories.flatMap { it.words }
    }

    fun getCategoryById(categoryId: String): WordCategory? {
        return allCategories.find { it.id == categoryId }
    }

    fun getWordById(wordId: Int): WordItem? {
        return allWords.find { it.id == wordId }
    }

    fun generateQuizQuestions(
        categoryId: String?, // null = all 25 categories (500 words)
        questionCount: Int,
        quizStyle: QuizStyle
    ): List<QuizQuestion> {
        val pool = if (categoryId == null) {
            allWords
        } else {
            getCategoryById(categoryId)?.words ?: allWords
        }

        val count = questionCount.coerceAtMost(pool.size)
        val selectedTargets = pool.shuffled().take(count)

        return selectedTargets.mapIndexed { idx, target ->
            val distractors = pool
                .filter { it.id != target.id }
                .shuffled()
                .take(3)
            val options = (distractors + target).shuffled()
            QuizQuestion(
                questionNumber = idx + 1,
                totalQuestions = count,
                targetWord = target,
                options = options,
                quizStyle = quizStyle
            )
        }
    }
}

class ProgressDataStore(private val context: Context) {

    companion object {
        private val LEARNED_WORD_IDS = stringSetPreferencesKey("learned_word_ids")
        private val TOTAL_QUIZ_STARS = intPreferencesKey("total_quiz_stars")
        private val QUIZZES_COMPLETED = intPreferencesKey("quizzes_completed")
    }

    val learnedWordIdsFlow: Flow<Set<Int>> = context.dataStore.data.map { prefs ->
        prefs[LEARNED_WORD_IDS]?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()
    }

    val totalQuizStarsFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[TOTAL_QUIZ_STARS] ?: 0
    }

    val quizzesCompletedFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[QUIZZES_COMPLETED] ?: 0
    }

    suspend fun toggleWordLearned(wordId: Int) {
        context.dataStore.edit { prefs ->
            val current = prefs[LEARNED_WORD_IDS]?.toMutableSet() ?: mutableSetOf()
            val key = wordId.toString()
            if (current.contains(key)) {
                current.remove(key)
            } else {
                current.add(key)
            }
            prefs[LEARNED_WORD_IDS] = current
        }
    }

    suspend fun markWordVisited(wordId: Int) {
        context.dataStore.edit { prefs ->
            val current = prefs[LEARNED_WORD_IDS]?.toMutableSet() ?: mutableSetOf()
            current.add(wordId.toString())
            prefs[LEARNED_WORD_IDS] = current
        }
    }

    suspend fun recordQuizResult(starsEarned: Int) {
        context.dataStore.edit { prefs ->
            val currentStars = prefs[TOTAL_QUIZ_STARS] ?: 0
            val currentQuizzes = prefs[QUIZZES_COMPLETED] ?: 0
            prefs[TOTAL_QUIZ_STARS] = currentStars + starsEarned
            prefs[QUIZZES_COMPLETED] = currentQuizzes + 1
        }
    }
}
