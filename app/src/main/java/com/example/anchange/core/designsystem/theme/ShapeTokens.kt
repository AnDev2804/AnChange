package com.example.anchange.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val AnChangeShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

object ShapeTokens {
    val chip = RoundedCornerShape(12.dp)
    val card = RoundedCornerShape(20.dp)
    val button = RoundedCornerShape(14.dp)
    val circle = RoundedCornerShape(50)
}
