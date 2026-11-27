package com.example.anchange.core.designsystem.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Feather Icons library for AnChange.
 * Provides recognizable, beautifully crafted vector icons adhering to the Feather / Lucide icon system.
 */
object FeatherIcons {

    val ArrowDownUp: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.ArrowDownUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(7f, 20f)
                lineTo(7f, 4f)
                moveTo(3f, 8f)
                lineTo(7f, 4f)
                lineTo(11f, 8f)
                moveTo(17f, 4f)
                lineTo(17f, 20f)
                moveTo(13f, 16f)
                lineTo(17f, 20f)
                lineTo(21f, 16f)
            }
        }.build()
    }

    val RefreshCw: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.RefreshCw",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(23f, 4f)
                lineTo(23f, 10f)
                lineTo(17f, 10f)
                moveTo(1f, 20f)
                lineTo(1f, 14f)
                lineTo(7f, 14f)
                moveTo(3.51f, 9f)
                arcTo(9f, 9f, 0f, isMoreThanHalf = false, isPositiveArc = true, 20.49f, 5.64f)
                lineTo(23f, 10f)
                moveTo(1f, 14f)
                lineTo(3.51f, 18.36f)
                arcTo(9f, 9f, 0f, isMoreThanHalf = false, isPositiveArc = false, 20.49f, 15f)
            }
        }.build()
    }

    val Copy: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.Copy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // outer rect
                moveTo(9f, 9f)
                lineTo(20f, 9f)
                arcTo(2f, 2f, 0f, false, true, 22f, 11f)
                lineTo(22f, 20f)
                arcTo(2f, 2f, 0f, false, true, 20f, 22f)
                lineTo(9f, 22f)
                arcTo(2f, 2f, 0f, false, true, 7f, 20f)
                lineTo(7f, 11f)
                arcTo(2f, 2f, 0f, false, true, 9f, 9f)
                close()
                // inner path
                moveTo(5f, 15f)
                lineTo(4f, 15f)
                arcTo(2f, 2f, 0f, false, true, 2f, 13f)
                lineTo(2f, 4f)
                arcTo(2f, 2f, 0f, false, true, 4f, 2f)
                lineTo(13f, 2f)
                arcTo(2f, 2f, 0f, false, true, 15f, 4f)
                lineTo(15f, 5f)
            }
        }.build()
    }

    val Check: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.Check",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(20f, 6f)
                lineTo(9f, 17f)
                lineTo(4f, 12f)
            }
        }.build()
    }

    val Clock: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.Clock",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Circle centered at 12,12 with r=10
                moveTo(22f, 12f)
                arcTo(10f, 10f, 0f, true, true, 2f, 12f)
                arcTo(10f, 10f, 0f, true, true, 22f, 12f)
                close()
                // Clock hands
                moveTo(12f, 6f)
                lineTo(12f, 12f)
                lineTo(16f, 14f)
            }
        }.build()
    }

    val WifiOff: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.WifiOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(1f, 1f)
                lineTo(23f, 23f)
                moveTo(16.72f, 11.06f)
                arcTo(10.94f, 10.94f, 0f, false, true, 19f, 12.55f)
                moveTo(5f, 12.55f)
                arcTo(10.94f, 10.94f, 0f, false, true, 8.46f, 10.61f)
                moveTo(1.42f, 9f)
                arcTo(15.91f, 15.91f, 0f, false, true, 4.7f, 6.27f)
                moveTo(8.53f, 3.55f)
                arcTo(16f, 16f, 0f, false, true, 22.58f, 9f)
                moveTo(12f, 20f)
                lineTo(12.01f, 20f)
            }
        }.build()
    }

    val DollarSign: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.DollarSign",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 1f)
                lineTo(12f, 23f)
                moveTo(17f, 5f)
                lineTo(9.5f, 5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9.5f, 12f)
                lineTo(14.5f, 12f)
                arcTo(3.5f, 3.5f, 0f, false, true, 14.5f, 19f)
                lineTo(7f, 19f)
            }
        }.build()
    }

    val Coins: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.Coins",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Circle 1
                moveTo(16f, 8f)
                arcTo(6f, 6f, 0f, true, true, 4f, 8f)
                arcTo(6f, 6f, 0f, true, true, 16f, 8f)
                close()
                // Second coin arc
                moveTo(18f, 12f)
                arcTo(6f, 6f, 0f, false, true, 12f, 18f)
                moveTo(14f, 6f)
                arcTo(6f, 6f, 0f, false, true, 20f, 12f)
            }
        }.build()
    }

    val TrendingUp: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.TrendingUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(23f, 6f)
                lineTo(13.5f, 15.5f)
                lineTo(8.5f, 10.5f)
                lineTo(1f, 18f)
                moveTo(17f, 6f)
                lineTo(23f, 6f)
                lineTo(23f, 12f)
            }
        }.build()
    }

    val ShieldCheck: ImageVector by lazy {
        ImageVector.Builder(
            name = "Feather.ShieldCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 22f)
                arcTo(19.9f, 19.9f, 0f, false, true, 3f, 12f)
                lineTo(3f, 5f)
                lineTo(12f, 2f)
                lineTo(21f, 5f)
                lineTo(21f, 12f)
                arcTo(19.9f, 19.9f, 0f, false, true, 12f, 22f)
                close()
                moveTo(9f, 12f)
                lineTo(11f, 14f)
                lineTo(15f, 10f)
            }
        }.build()
    }
}
