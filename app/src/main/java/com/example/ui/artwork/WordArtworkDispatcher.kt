package com.example.ui.artwork

import androidx.compose.ui.graphics.drawscope.DrawScope
import com.example.model.WordItem

fun DrawScope.drawWordArtwork(wordItem: WordItem) {
    when (wordItem.id) {
        in 1..80 -> drawAnimalArtwork(wordItem)
        in 81..200 -> drawFoodAndBodyArtwork(wordItem)
        in 201..300 -> drawWorldObjectsArtwork(wordItem)
        in 301..400 -> drawSpaceMathFeelingsArtwork(wordItem)
        in 501..520 -> drawInternalOrgansArtwork(wordItem)
        in 521..540 -> drawRoadSignsArtwork(wordItem)
        in 541..560 -> drawHazardSignsArtwork(wordItem)
        else -> drawJobsSportsTownArtwork(wordItem)
    }
}
