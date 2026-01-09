package nl.berendeev.game.tetris


private val allTetrominoesMap = mutableMapOf(
    TetrominoType.T to TetrominoGeometry(
        pivot = PosnF(1f, 1f),
        setOf(
            Posn(0, 1),
            Posn(1, 1),
            Posn(2, 1),
            Posn(1, 0),
        ),
    ),
    TetrominoType.O to TetrominoGeometry(
        pivot = PosnF(0.5f, 0.5f),
        setOf(
            Posn(0, 0),
            Posn(1, 0),
            Posn(0, 1),
            Posn(1, 1),
        ),
    ), 
    TetrominoType.I to TetrominoGeometry(
        pivot = PosnF(1.5f, 1.5f),
        setOf(
            Posn(0, 1),
            Posn(1, 1),
            Posn(2, 1),
            Posn(3, 1),
        ),
    )
)

fun TetrominoType.toGeometry(): TetrominoGeometry {
    return allTetrominoesMap[this]!!
}

private val blockStyleByTetrominoType = mapOf(
    TetrominoType.T to BlockType.T,
    TetrominoType.O to BlockType.O,
    TetrominoType.I to BlockType.I,
)

fun TetrominoType.toBlockType(): BlockType {
    return requireNotNull(blockStyleByTetrominoType[this])
}