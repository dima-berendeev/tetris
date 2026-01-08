package nl.berendeev.game.tetris

import androidx.compose.ui.input.key.*

fun handleKeyEvent(game: Game, keyEvent: KeyEvent): Game {
    if (keyEvent.type != KeyEventType.KeyDown) return game
    val newOrientation = updateOrientation(keyEvent.key, game.orientation) ?: return game
    return game.copy(
        orientation = newOrientation,
        tetrominoAsCapBlocks = getTetrominoAsCapBlocks(
            game.tetrominoType.toGeometry(),
            game.orientation,
            game.tetrominoLeftTop
        )
    )
}

fun updateOrientation(key: Key, orientation: Orientation): Orientation? = when (key) {
    Key.DirectionLeft -> orientation.next()
    Key.DirectionRight -> orientation.previous()
    else -> null
}