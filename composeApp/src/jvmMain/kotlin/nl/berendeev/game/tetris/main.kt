package nl.berendeev.game.tetris

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "tetris",
        state = WindowState(
        width = 550.dp,
        height = 600.dp,
        position = androidx.compose.ui.window.WindowPosition(600.dp, 100.dp)
        )
    ) {
        App()
    }
}