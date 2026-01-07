package nl.berendeev.game.tetris

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform