package nl.berendeev.game.tetris

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlin.time.Duration.Companion.milliseconds

class StateHolder(initState: Game) {
    val state = MutableStateFlow(initState)

    fun dispatch(action: Action) {
        state.update { game ->
            game.reduce(action)
        }
    }
}

sealed interface Action {
    object LeftPressed : Action
    object RightPressed : Action
    object UpPressed : Action
    object DownPressed : Action
    object DownReleased : Action
    object OnTick : Action
}

fun Game.reduce(action: Action): Game {
    return when (action) {
        Action.OnTick -> handleTick(this)
        Action.LeftPressed -> moveTetrominoHorizontally(this, -1)
        Action.RightPressed -> moveTetrominoHorizontally(this, +1)
        Action.DownPressed -> copy(fallInterval = 100.milliseconds)
        Action.DownReleased -> copy(fallInterval = 500.milliseconds)
        Action.UpPressed -> rotateGameCw(this)
    }
}
