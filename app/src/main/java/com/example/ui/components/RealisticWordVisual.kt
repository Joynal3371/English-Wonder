package com.example.ui.components

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.WordItem
import com.example.ui.artwork.drawWordArtwork
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private object BundledWordPhotoStore {
    private val cache = LruCache<Int, ImageBitmap>(36)

    @Volatile
    private var assetIndex: Map<Int, String>? = null

    fun getAssetFileName(context: Context, wordId: Int): String? {
        val index = assetIndex ?: synchronized(this) {
            assetIndex ?: buildAssetIndex(context).also { assetIndex = it }
        }
        return index[wordId]
    }

    fun getCached(wordId: Int): ImageBitmap? = cache.get(wordId)

    fun load(context: Context, wordId: Int): ImageBitmap? {
        cache.get(wordId)?.let { return it }
        val fileName = getAssetFileName(context, wordId) ?: return null
        return try {
            val options = BitmapFactory.Options().apply {
                inPreferredConfig = Bitmap.Config.ARGB_8888
                inDither = false
                inScaled = false
            }
            context.assets.open("words/$fileName").use { stream ->
                BitmapFactory.decodeStream(stream, null, options)?.asImageBitmap()?.also { img ->
                    cache.put(wordId, img)
                }
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun buildAssetIndex(context: Context): Map<Int, String> {
        val files = try {
            context.assets.list("words").orEmpty()
        } catch (_: Exception) {
            emptyArray()
        }
        val map = HashMap<Int, String>(files.size)
        val priority = listOf("webp", "jpg", "jpeg", "png")
        files.sortedBy { name ->
            val ext = name.substringAfterLast('.', "").lowercase()
            val p = priority.indexOf(ext)
            if (p == -1) Int.MAX_VALUE else p
        }.forEach { fileName ->
            val id = fileName.substringBeforeLast('.').toIntOrNull()
            if (id != null && !map.containsKey(id)) {
                map[id] = fileName
            }
        }
        return map
    }
}

@Composable
fun RealisticWordVisual(
    wordItem: WordItem,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    contentScale: ContentScale = ContentScale.Fit,
    showFrame: Boolean = true
) {
    val context = LocalContext.current
    val primaryColor = Color(wordItem.primaryColorHex)
    val softColor = Color(wordItem.secondaryColorHex)

    val hasBundledPhoto = remember(wordItem.id) {
        BundledWordPhotoStore.getAssetFileName(context, wordItem.id) != null
    }
    var bundledPhoto by remember(wordItem.id) {
        mutableStateOf(BundledWordPhotoStore.getCached(wordItem.id))
    }

    LaunchedEffect(wordItem.id, hasBundledPhoto) {
        if (hasBundledPhoto && bundledPhoto == null) {
            bundledPhoto = withContext(Dispatchers.IO) {
                BundledWordPhotoStore.load(context, wordItem.id)
            }
        }
    }

    val frameModifier = if (showFrame) {
        Modifier.border(
            width = 2.dp,
            color = primaryColor.copy(alpha = 0.25f),
            shape = RoundedCornerShape(cornerRadius)
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        softColor.copy(alpha = 0.45f),
                        Color.White,
                        softColor.copy(alpha = 0.35f)
                    )
                )
            )
            .then(frameModifier)
            .semantics { contentDescription = wordItem.word }
            .testTag("word_visual_${wordItem.id}"),
        contentAlignment = Alignment.Center
    ) {
        val photo = bundledPhoto
        if (photo != null) {
            Image(
                bitmap = photo,
                contentDescription = wordItem.word,
                contentScale = contentScale,
                filterQuality = FilterQuality.High,
                modifier = Modifier.fillMaxSize()
            )
        } else if (!hasBundledPhoto) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .clipToBounds()
            ) {
                drawWordArtwork(wordItem)
            }
        }
    }
}
