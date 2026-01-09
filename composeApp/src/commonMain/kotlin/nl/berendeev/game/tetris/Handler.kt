package nl.berendeev.game.tetris

import androidx.compose.ui.input.key.*

fun handleKeyEvent(game: Game, keyEvent: KeyEvent): Game {
    if (keyEvent.type != KeyEventType.KeyDown) return game

    val key = keyEvent.key
    return when(key){
        Key.DirectionLeft -> moveTetrominoHorizontally(game,-1)
        Key.DirectionRight -> moveTetrominoHorizontally(game,+1)
        Key.DirectionUp -> rotateGameCw(game)
        else -> game
    }
}


