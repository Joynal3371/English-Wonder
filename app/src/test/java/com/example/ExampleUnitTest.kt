package com.example

import com.example.data.VocabularyRepository
import com.example.model.QuizStyle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun vocabularyRepository_has36CleanCategoriesAnd559UniqueWordIds() {
        val categories = VocabularyRepository.allCategories
        assertEquals(36, categories.size)

        categories.forEach { category ->
            assertFalse("Category '${category.title}' should not contain '&'", category.title.contains("&"))
            assertFalse(
                "Category '${category.title}' should not contain combined 'and'",
                Regex("\\band\\b", RegexOption.IGNORE_CASE).containsMatchIn(category.title)
            )
            assertTrue("Category '${category.title}' must have at least 4 words for quizzes", category.words.size >= 4)
        }

        val bodyParts = VocabularyRepository.getCategoryById("body_parts")
        assertNotNull(bodyParts)
        assertEquals(19, bodyParts!!.words.size)
        assertFalse(bodyParts.words.any { it.word.equals("Heart", ignoreCase = true) })

        val internalOrgans = VocabularyRepository.getCategoryById("internal_organs")
        assertNotNull(internalOrgans)
        assertEquals(20, internalOrgans!!.words.size)
        assertTrue(internalOrgans.words.any { it.word.equals("Heart", ignoreCase = true) && it.id == 160 })

        // Verify separated categories and preserved word IDs
        assertEquals(12, VocabularyRepository.getCategoryById("farm_animals")!!.words.size)
        assertEquals(8, VocabularyRepository.getCategoryById("pets")!!.words.size)
        assertEquals(10, VocabularyRepository.getCategoryById("birds")!!.words.size)
        assertEquals(10, VocabularyRepository.getCategoryById("insects")!!.words.size)
        assertEquals(12, VocabularyRepository.getCategoryById("family")!!.words.size)
        assertEquals(8, VocabularyRepository.getCategoryById("people")!!.words.size)
        assertEquals(7, VocabularyRepository.getCategoryById("furniture")!!.words.size)
        assertEquals(13, VocabularyRepository.getCategoryById("home")!!.words.size)
        assertEquals(12, VocabularyRepository.getCategoryById("nature")!!.words.size)
        assertEquals(8, VocabularyRepository.getCategoryById("weather")!!.words.size)
        assertEquals(10, VocabularyRepository.getCategoryById("colors")!!.words.size)
        assertEquals(10, VocabularyRepository.getCategoryById("shapes")!!.words.size)
        assertEquals(14, VocabularyRepository.getCategoryById("numbers")!!.words.size)
        assertEquals(6, VocabularyRepository.getCategoryById("math")!!.words.size)
        assertEquals(13, VocabularyRepository.getCategoryById("sports")!!.words.size)
        assertEquals(7, VocabularyRepository.getCategoryById("hobbies")!!.words.size)

        val expectedIds = ((1..519) + (521..560)).toSet()
        val allWords = VocabularyRepository.allWords
        assertEquals(559, allWords.size)
        assertEquals(expectedIds, allWords.map { it.id }.toSet())
    }

    @Test
    fun quizGenerator_supportsAllCategoriesAndSpecificSeparatedCategories() {
        val allCatQuestions = VocabularyRepository.generateQuizQuestions(
            categoryId = null,
            questionCount = 10,
            quizStyle = QuizStyle.PICTURE_AND_CLUE
        )
        assertEquals(10, allCatQuestions.size)
        allCatQuestions.forEach { q ->
            assertEquals(4, q.options.size)
            assertTrue(q.options.any { it.id == q.targetWord.id })
        }

        for (catId in listOf("pets", "weather", "colors", "shapes", "math", "hobbies", "internal_organs", "road_signs", "hazard_signs")) {
            val cat = VocabularyRepository.getCategoryById(catId)!!
            val expectedCount = 10.coerceAtMost(cat.words.size)
            val specificCatQuestions = VocabularyRepository.generateQuizQuestions(
                categoryId = catId,
                questionCount = 10,
                quizStyle = QuizStyle.LISTEN_AND_MATCH
            )
            assertEquals(expectedCount, specificCatQuestions.size)
            specificCatQuestions.forEach { q ->
                assertEquals(catId, q.targetWord.categoryId)
                assertEquals(4, q.options.size)
                assertEquals(4, q.options.map { it.id }.toSet().size)
            }
        }
    }
}
