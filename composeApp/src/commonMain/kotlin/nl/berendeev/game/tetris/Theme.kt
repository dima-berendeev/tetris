package nl.berendeev.game.tetris

import androidx.compose.ui.graphics.Color


data class TetrominoStyle(
    val baseColor: Color,
    val borderColor: Color
)

object TetrisTheme {
    val I = TetrominoStyle(Color(0xFF00ACC1), Color(0xFF33BCD1))
    val O = TetrominoStyle(Color(0xFFFBC02D), Color(0xFFFFD54F))
    val T = TetrominoStyle(Color(0xFF7B1FA2), Color(0xFF9C4DCC))
    val S = TetrominoStyle(Color(0xFF388E3C), Color(0xFF60B060))
    val Z = TetrominoStyle(Color(0xFFD32F2F), Color(0xFFE57373))
    val J = TetrominoStyle(Color(0xFF1976D2), Color(0xFF4A90E2))
    val L = TetrominoStyle(Color(0xFFF57C00), Color(0xFFFFA040))

    val EmptyCellColor = Color(0xFF263238)
    val CapBorderColor = Color(0xFFC0C8CC)

    val segmentOnColor = Color(0xFFFFB75E)
    val segmentOffColor = Color(0xFF5C4033)
}