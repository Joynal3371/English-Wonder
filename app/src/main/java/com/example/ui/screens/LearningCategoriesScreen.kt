package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.WordCategory
import com.example.model.WordItem
import com.example.ui.components.BlurredCategoriesBackground
import com.example.ui.components.RealisticWordVisual
import com.example.ui.theme.FredokaFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningCategoriesScreen(
    categories: List<WordCategory>,
    onCategoryClick: (categoryId: String, initialWordIndex: Int) -> Unit,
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
                    text = stringResource(R.string.categories_title),
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = FredokaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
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
                        modifier = Modifier.testTag("categories_back_button")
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
                    onClick = { onCategoryClick(category.id, 0) },
                    testTag = "learn_category_${category.id}"
                )
            }
        }
        }
    }
}

private fun selectCategoryCoverWord(category: WordCategory): WordItem {
    val preferredWordId = when (category.id) {
        "clothing" -> 170 // Boots: centered studio shot in 16:9
        "family" -> 198 // Family portrait without overlaid callout tags
        "space" -> 305 // Saturn on dark space backdrop
        else -> null
    }
    return category.words.find { it.id == preferredWordId } ?: category.words.first()
}

private data class CategoryCardPalette(
    val topColor: Color,
    val bottomColor: Color,
    val borderColor: Color
)

private val DistinctCategoryPalettes = listOf(
    CategoryCardPalette(Color(0xFFFFD86B), Color(0xFFFFBC36), Color(0xFFD97706)), // 0: Wild Animals - Warm Safari Gold
    CategoryCardPalette(Color(0xFF9DF2A8), Color(0xFF5CD674), Color(0xFF16A34A)), // 1: Farm Animals - Meadow Green
    CategoryCardPalette(Color(0xFF7EF0E4), Color(0xFF3FD6C6), Color(0xFF0D9488)), // 2: Pets - Sky Turquoise
    CategoryCardPalette(Color(0xFF8AD2FF), Color(0xFF4CAFF5), Color(0xFF0284C7)), // 3: Ocean Life - Ocean Sky
    CategoryCardPalette(Color(0xFFD4B8FF), Color(0xFFAF88FA), Color(0xFF7C3AED)), // 4: Birds - Lavender Violet
    CategoryCardPalette(Color(0xFFF0B8FF), Color(0xFFD685F7), Color(0xFF9333EA)), // 5: Insects - Orchid Purple
    CategoryCardPalette(Color(0xFFFFA8B8), Color(0xFFFF7591), Color(0xFFE11D48)), // 6: Fruits - Strawberry Rose
    CategoryCardPalette(Color(0xFFD2F77C), Color(0xFFA0DF48), Color(0xFF4D7C0F)), // 7: Vegetables - Fresh Lime
    CategoryCardPalette(Color(0xFFFFC185), Color(0xFFFF984A), Color(0xFFEA580C)), // 8: Food - Tangerine
    CategoryCardPalette(Color(0xFFFFB5DE), Color(0xFFF782C4), Color(0xFFDB2777)), // 9: Body Parts - Bubblegum Pink
    CategoryCardPalette(Color(0xFFFFACA0), Color(0xFFFF7A6E), Color(0xFFDC2626)), // 10: Internal Organs - Coral Salmon
    CategoryCardPalette(Color(0xFFB5C4FF), Color(0xFF859EFF), Color(0xFF4F46E5)), // 11: Clothing - Periwinkle
    CategoryCardPalette(Color(0xFF88F0C4), Color(0xFF48D49B), Color(0xFF059669)), // 12: Family - Mint Emerald
    CategoryCardPalette(Color(0xFF92E2FF), Color(0xFF52C5FA), Color(0xFF0369A1)), // 13: People - Bright Cerulean
    CategoryCardPalette(Color(0xFFFFD699), Color(0xFFFFB35C), Color(0xFFB45309)), // 14: Furniture - Warm Honey
    CategoryCardPalette(Color(0xFFFFC299), Color(0xFFFF9659), Color(0xFFC2410C)), // 15: Home - Peach Apricot
    CategoryCardPalette(Color(0xFF82ECFF), Color(0xFF3DCBE8), Color(0xFF0891B2)), // 16: Kitchen - Aqua Cyan
    CategoryCardPalette(Color(0xFF9CC5FF), Color(0xFF66A2FF), Color(0xFF2563EB)), // 17: School - Cobalt Sky
    CategoryCardPalette(Color(0xFFFF9E9E), Color(0xFFFF6E6E), Color(0xFFB91C1C)), // 18: Transportation - Cherry Coral
    CategoryCardPalette(Color(0xFFB4F292), Color(0xFF79DB52), Color(0xFF15803D)), // 19: Nature - Spring Leaf
    CategoryCardPalette(Color(0xFF99DEFF), Color(0xFF5EC2FF), Color(0xFF0284C7)), // 20: Weather - Sunny Sky
    CategoryCardPalette(Color(0xFFB3B0FF), Color(0xFF8D88FA), Color(0xFF4338CA)), // 21: Space - Cosmic Indigo
    CategoryCardPalette(Color(0xFFF7ADFF), Color(0xFFE77AF5), Color(0xFFC026D3)), // 22: Colors - Candy Magenta
    CategoryCardPalette(Color(0xFFC8B6FF), Color(0xFFA287FA), Color(0xFF6D28D9)), // 23: Shapes - Amethyst Purple
    CategoryCardPalette(Color(0xFFA6D3FF), Color(0xFF6FB4FF), Color(0xFF1D4ED8)), // 24: Numbers - Bright Azure
    CategoryCardPalette(Color(0xFF92F2DC), Color(0xFF4FD4B8), Color(0xFF0F766E)), // 25: Math - Seafoam Jade
    CategoryCardPalette(Color(0xFFFFCE78), Color(0xFFFFA940), Color(0xFFD97706)), // 26: Action Verbs - Mango Sunset
    CategoryCardPalette(Color(0xFFFFB0C6), Color(0xFFF97EA2), Color(0xFFBE185D)), // 27: Feelings - Cotton Rose
    CategoryCardPalette(Color(0xFF99C8FF), Color(0xFF5EA3FA), Color(0xFF1D4ED8)), // 28: Jobs - Cornflower Blue
    CategoryCardPalette(Color(0xFFA8F587), Color(0xFF6CE048), Color(0xFF15803D)), // 29: Sports - Turf Green
    CategoryCardPalette(Color(0xFF7CE8D8), Color(0xFF3CCBB8), Color(0xFF0D9488)), // 30: Hobbies - Lagoon Teal
    CategoryCardPalette(Color(0xFFE2B8FF), Color(0xFFC688FA), Color(0xFF9333EA)), // 31: Musical Instruments - Grape Lilac
    CategoryCardPalette(Color(0xFFB8F2CC), Color(0xFF6EE09C), Color(0xFF059669)), // 32: Places in Town - Pistachio Mint
    CategoryCardPalette(Color(0xFFC4BDFF), Color(0xFF9B92FA), Color(0xFF4F46E5)), // 33: Opposites - Iris Violet
    CategoryCardPalette(Color(0xFFFFEF70), Color(0xFFFFD838), Color(0xFFCA8A04)), // 34: Road Signs - Sunny Buttercup
    CategoryCardPalette(Color(0xFFFFD978), Color(0xFFFFB338), Color(0xFFD97706))  // 35: Hazard Signs - Amber Gold
)

private fun paletteForCategory(category: WordCategory): CategoryCardPalette {
    val paletteIndex = when (category.id) {
        "wild_animals" -> 0
        "farm_animals" -> 1
        "pets" -> 2
        "ocean_life" -> 3
        "birds" -> 4
        "insects" -> 5
        "fruits" -> 6
        "vegetables" -> 7
        "food" -> 8
        "body_parts" -> 9
        "internal_organs" -> 10
        "clothing" -> 11
        "family" -> 12
        "people" -> 13
        "furniture" -> 14
        "home" -> 15
        "kitchen" -> 16
        "school" -> 17
        "transportation" -> 18
        "nature" -> 19
        "weather" -> 20
        "space" -> 21
        "colors" -> 22
        "shapes" -> 23
        "numbers" -> 24
        "math" -> 25
        "action_verbs" -> 26
        "feelings" -> 27
        "jobs" -> 28
        "sports" -> 29
        "hobbies" -> 30
        "musical_instruments" -> 31
        "places_in_town" -> 32
        "opposites" -> 33
        "road_signs" -> 34
        "hazard_signs" -> 35
        else -> (category.index.coerceAtLeast(0)) % DistinctCategoryPalettes.size
    }
    return DistinctCategoryPalettes[paletteIndex]
}

@Composable
fun ColorfulCategoryCard(
    category: WordCategory,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    val palette = remember(category.id) { paletteForCategory(category) }
    val coverWord = remember(category.id) { selectCategoryCoverWord(category) }
    val cardShape = RoundedCornerShape(22.dp)

    Card(
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = palette.bottomColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .clickable(onClick = onClick)
            .border(
                width = 2.dp,
                color = palette.borderColor.copy(alpha = 0.5f),
                shape = cardShape
            )
            .testTag(testTag)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(palette.topColor, palette.bottomColor)
                    )
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Crisp white-framed inset picture showcase on top of the colorful card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 7.dp, start = 7.dp, end = 7.dp)
                    .aspectRatio(1.42f)
                    .clip(RoundedCornerShape(16.dp))
                    .border(
                        width = 1.5.dp,
                        color = Color.White.copy(alpha = 0.88f),
                        shape = RoundedCornerShape(16.dp)
                    )
            ) {
                RealisticWordVisual(
                    wordItem = coverWord,
                    cornerRadius = 16.dp,
                    contentScale = ContentScale.Crop,
                    showFrame = false,
                    modifier = Modifier.fillMaxSize()
                )
            }

            // High-contrast category title on colorful lower band
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FredokaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.5.sp,
                        lineHeight = 19.sp,
                        color = Color(0xFF0F172A)
                    ),
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
