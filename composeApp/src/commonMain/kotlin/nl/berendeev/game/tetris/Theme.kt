package nl.berendeev.game.tetris

import androidx.compose.ui.graphics.Color


data class TetrominoStyle(
    val baseColor: Color,
    val borderColor: Color
)

object TetrisTheme {
    val I = TetrominoStyle(Color(0xFF00ACC1), Color(0xFF004D55))
    val O = TetrominoStyle(Color(0xFFFBC02D), Color(0xFFC17900))
    val T = TetrominoStyle(Color(0xFF7B1FA2), Color(0xFF4A0072))
    val S = TetrominoStyle(Color(0xFF388E3C), Color(0xFF1B4D20))
    val Z = TetrominoStyle(Color(0xFFD32F2F), Color(0xFF7F1A1A))
    val J = TetrominoStyle(Color(0xFF1976D2), Color(0xFF0D47A1))
    val L = TetrominoStyle(Color(0xFFF57C00), Color(0xFFBF360C))

    val EmptyCellColor =  Color(0xFF263238)
    val CapBorderColor = Color(0xFFB0BEC5)

    val segmentOnColor = Color(0xFF4DD0E1)
    val segmentOffColor = Color(0xFF2E3A40)
}