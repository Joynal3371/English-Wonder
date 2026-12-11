package com.example.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Lightweight Material-style vector icons bundled directly so the app does not need
 * the ~54 MB `material-icons-extended` DEX library.
 */
object AppIcons {

    val MenuBook: ImageVector by lazy {
        ImageVector.Builder(
            name = "MenuBook",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
            autoMirror = true
        ).apply {
            path(
                fill = SolidColor(Color.Black),
                fillAlpha = 1f,
                stroke = null,
                strokeLineWidth = 1f,
                strokeLineCap = StrokeCap.Butt,
                strokeLineJoin = StrokeJoin.Miter,
                strokeLineMiter = 1f,
                pathFillType = PathFillType.NonZero
            ) {
                moveTo(21f, 5f)
                curveTo(19.89f, 4.65f, 18.67f, 4.5f, 17.5f, 4.5f)
                curveTo(15.55f, 4.5f, 13.45f, 4.9f, 12f, 6f)
                curveTo(10.55f, 4.9f, 8.45f, 4.5f, 6.5f, 4.5f)
                curveTo(4.55f, 4.5f, 2.45f, 4.9f, 1f, 6f)
                verticalLineTo(20.65f)
                curveTo(1f, 20.9f, 1.25f, 21.15f, 1.5f, 21.15f)
                curveTo(1.6f, 21.15f, 1.65f, 21.1f, 1.75f, 21.1f)
                curveTo(3.1f, 20.45f, 5.05f, 20f, 6.5f, 20f)
                curveTo(8.45f, 20f, 10.55f, 20.4f, 12f, 21.5f)
                curveTo(13.35f, 20.65f, 15.8f, 20f, 17.5f, 20f)
                curveTo(19.15f, 20f, 20.85f, 20.3f, 22.25f, 21.05f)
                curveTo(22.35f, 21.1f, 22.4f, 21.1f, 22.5f, 21.1f)
                curveTo(22.75f, 21.1f, 23f, 20.85f, 23f, 20.6f)
                verticalLineTo(6f)
                curveTo(22.4f, 5.55f, 21.75f, 5.25f, 21f, 5f)
                close()
                moveTo(21f, 18.5f)
                curveTo(19.9f, 18.15f, 18.7f, 18f, 17.5f, 18f)
                curveTo(15.8f, 18f, 13.35f, 18.65f, 12f, 19.5f)
                verticalLineTo(8f)
                curveTo(13.35f, 7.15f, 15.8f, 6.5f, 17.5f, 6.5f)
                curveTo(18.7f, 6.5f, 19.9f, 6.65f, 21f, 7f)
                verticalLineTo(18.5f)
                close()
            }
        }.build()
    }

    val Quiz: ImageVector by lazy {
        ImageVector.Builder(
            name = "Quiz",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(4f, 6f)
                horizontalLineTo(2f)
                verticalLineTo(20f)
                curveTo(2f, 21.1f, 2.9f, 22f, 4f, 22f)
                horizontalLineTo(18f)
                verticalLineTo(20f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveTo(20f, 2f)
                horizontalLineTo(8f)
                curveTo(6.9f, 2f, 6f, 2.9f, 6f, 4f)
                verticalLineTo(16f)
                curveTo(6f, 17.1f, 6.9f, 18f, 8f, 18f)
                horizontalLineTo(20f)
                curveTo(21.1f, 18f, 22f, 17.1f, 22f, 16f)
                verticalLineTo(4f)
                curveTo(22f, 2.9f, 21.1f, 2f, 20f, 2f)
                close()
                moveTo(14.01f, 15f)
                curveTo(13.42f, 15f, 12.93f, 14.52f, 12.93f, 13.92f)
                curveTo(12.93f, 13.33f, 13.41f, 12.84f, 14.01f, 12.84f)
                curveTo(14.6f, 12.84f, 15.09f, 13.32f, 15.09f, 13.92f)
                curveTo(15.09f, 14.51f, 14.6f, 15f, 14.01f, 15f)
                close()
                moveTo(16.52f, 9.37f)
                curveTo(16.29f, 9.74f, 15.92f, 10.09f, 15.54f, 10.45f)
                curveTo(15.17f, 10.8f, 14.84f, 11.12f, 14.79f, 11.73f)
                horizontalLineTo(13.21f)
                curveTo(13.25f, 10.67f, 13.73f, 10.17f, 14.21f, 9.72f)
                curveTo(14.56f, 9.39f, 14.92f, 9.04f, 15.08f, 8.66f)
                curveTo(15.27f, 8.19f, 15.16f, 7.64f, 14.77f, 7.31f)
                curveTo(14.4f, 7f, 13.8f, 6.96f, 13.35f, 7.22f)
                curveTo(12.95f, 7.45f, 12.71f, 7.87f, 12.68f, 8.33f)
                horizontalLineTo(11.09f)
                curveTo(11.14f, 6.84f, 12.34f, 5.71f, 13.86f, 5.65f)
                curveTo(15.32f, 5.59f, 16.65f, 6.45f, 16.87f, 7.82f)
                curveTo(16.97f, 8.43f, 16.79f, 8.94f, 16.52f, 9.37f)
                close()
            }
        }.build()
    }

    val VolumeUp: ImageVector by lazy {
        ImageVector.Builder(
            name = "VolumeUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
            autoMirror = true
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(3f, 9f)
                verticalLineTo(15f)
                horizontalLineTo(7f)
                lineTo(12f, 20f)
                verticalLineTo(4f)
                lineTo(7f, 9f)
                horizontalLineTo(3f)
                close()
                moveTo(16.5f, 12f)
                curveTo(16.5f, 10.23f, 15.48f, 8.71f, 14f, 7.97f)
                verticalLineTo(16.02f)
                curveTo(15.48f, 15.29f, 16.5f, 13.77f, 16.5f, 12f)
                close()
                moveTo(14f, 3.23f)
                verticalLineTo(5.29f)
                curveTo(16.89f, 6.15f, 19f, 8.83f, 19f, 12f)
                curveTo(19f, 15.17f, 16.89f, 17.85f, 14f, 18.71f)
                verticalLineTo(20.77f)
                curveTo(18.01f, 19.86f, 21f, 16.28f, 21f, 12f)
                curveTo(21f, 7.72f, 18.01f, 4.14f, 14f, 3.23f)
                close()
            }
        }.build()
    }

    val AllInclusive: ImageVector by lazy {
        ImageVector.Builder(
            name = "AllInclusive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.6f, 6.62f)
                curveTo(17.16f, 6.62f, 15.8f, 7.18f, 14.83f, 8.15f)
                lineTo(7.8f, 14.39f)
                curveTo(7.16f, 14.91f, 6.35f, 15.2f, 5.47f, 15.2f)
                curveTo(3.56f, 15.2f, 2f, 13.64f, 2f, 11.73f)
                curveTo(2f, 9.82f, 3.56f, 8.26f, 5.47f, 8.26f)
                curveTo(6.39f, 8.26f, 7.25f, 8.62f, 7.91f, 9.27f)
                lineTo(9.04f, 10.27f)
                lineTo(10.54f, 8.94f)
                lineTo(9.27f, 7.82f)
                curveTo(8.27f, 6.84f, 6.9f, 6.26f, 5.47f, 6.26f)
                curveTo(2.45f, 6.26f, 0f, 8.71f, 0f, 11.73f)
                curveTo(0f, 14.75f, 2.45f, 17.2f, 5.47f, 17.2f)
                curveTo(6.91f, 17.2f, 8.27f, 16.64f, 9.24f, 15.67f)
                lineTo(16.27f, 9.43f)
                curveTo(16.91f, 8.91f, 17.72f, 8.62f, 18.6f, 8.62f)
                curveTo(20.51f, 8.62f, 22.07f, 10.18f, 22.07f, 12.09f)
                curveTo(22.07f, 14f, 20.51f, 15.56f, 18.6f, 15.56f)
                curveTo(17.68f, 15.56f, 16.82f, 15.2f, 16.16f, 14.55f)
                lineTo(15.03f, 13.55f)
                lineTo(13.53f, 14.88f)
                lineTo(14.8f, 16f)
                curveTo(15.8f, 16.98f, 17.17f, 17.56f, 18.6f, 17.56f)
                curveTo(21.62f, 17.56f, 24.07f, 15.11f, 24.07f, 12.09f)
                curveTo(24.07f, 9.07f, 21.62f, 6.62f, 18.6f, 6.62f)
                close()
            }
        }.build()
    }

    val Category: ImageVector by lazy {
        ImageVector.Builder(
            name = "Category",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 2f)
                lineTo(6.5f, 11f)
                horizontalLineTo(17.5f)
                lineTo(12f, 2f)
                close()
                moveTo(17.5f, 13f)
                curveTo(15.01f, 13f, 13f, 15.01f, 13f, 17.5f)
                curveTo(13f, 19.99f, 15.01f, 22f, 17.5f, 22f)
                curveTo(19.99f, 22f, 22f, 19.99f, 22f, 17.5f)
                curveTo(22f, 15.01f, 19.99f, 13f, 17.5f, 13f)
                close()
                moveTo(3f, 21.5f)
                horizontalLineTo(11f)
                verticalLineTo(13.5f)
                horizontalLineTo(3f)
                verticalLineTo(21.5f)
                close()
            }
        }.build()
    }

    val Cancel: ImageVector by lazy {
        ImageVector.Builder(
            name = "Cancel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 2f)
                curveTo(6.47f, 2f, 2f, 6.47f, 2f, 12f)
                curveTo(2f, 17.53f, 6.47f, 22f, 12f, 22f)
                curveTo(17.53f, 22f, 22f, 17.53f, 22f, 12f)
                curveTo(22f, 6.47f, 17.53f, 2f, 12f, 2f)
                close()
                moveTo(17f, 15.59f)
                lineTo(15.59f, 17f)
                lineTo(12f, 13.41f)
                lineTo(8.41f, 17f)
                lineTo(7f, 15.59f)
                lineTo(10.59f, 12f)
                lineTo(7f, 8.41f)
                lineTo(8.41f, 7f)
                lineTo(12f, 10.59f)
                lineTo(15.59f, 7f)
                lineTo(17f, 8.41f)
                lineTo(13.41f, 12f)
                lineTo(17f, 15.59f)
                close()
            }
        }.build()
    }
}
