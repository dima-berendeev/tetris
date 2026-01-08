package nl.berendeev.game.tetris


/**
 * Clockwise orientation
 */
enum class Orientation {
    Up,
    Right,
    Down,
    Left;

    fun next(): Orientation {
        return when (this) {
            Up -> Right
            Right -> Down
            Down -> Left
            Left -> Up
        }
    }

    fun previous(): Orientation {
        return when (this) {
            Up -> Left
            Right -> Up
            Down -> Right
            Left -> Down
        }
    }
}


fun orientationExample(orientation: Orientation) {
    orientation.next()
}

enum class BlockType {
    T, S, Clearing, Empty
}

data class Posn(val x: Int, val y: Int) {
    fun withY(value: Int): Posn {
        return this.copy(y = value)
    }

    fun withX(value: Int): Posn {
        return this.copy(x = value)
    }
}

data class PosnF(val x: Float, val y: Float)


data class Cap private constructor(val cells: List<List<BlockType>>) {
    operator fun get(x: Int, y: Int) = cells[x][y]

    fun set(x: Int, y: Int, value: BlockType) = Cap(
        cells.mapIndexed { rowIndex, row ->
            if (rowIndex == x) row.mapIndexed { colIndex, block ->
                if (colIndex == y) value else block
            } else row
        }
    )

    companion object {
        val height = 25
        val width = 20

        val Empty = Cap(
            List(width) {
                List(height) {
                    BlockType.Empty
                }
            }
        )
    }
}

fun example(cap: Cap) {
    val a: BlockType = cap[1, 0]
    val b = cap.set(1, 2, BlockType.T)
}

enum class TetrominoType {
    T
}

private val blockStyleByTetrominoType = mapOf(
    TetrominoType.T to BlockType.T
)


data class TetrominoGeometry(val pivot: PosnF, val positions: Set<Posn>)


fun TetrominoType.toBlockType(): BlockType {
    return requireNotNull(blockStyleByTetrominoType[this])
}


val TetrominoT = TetrominoGeometry(
    pivot = PosnF(1f, 1f),
    setOf(
        Posn(0, 1),
        Posn(1, 1),
        Posn(2, 1),
        Posn(1, 0),
    ),
)

fun TetrominoType.toGeometry(): TetrominoGeometry {
    return when (this) {
        TetrominoType.T -> TetrominoT
    }
}

data class Game(
    val cap: Cap,
    val orientation: Orientation,
    val tetrominoLeftTop: Posn,
    val tetrominoType: TetrominoType,
    val tetrominoAsCapBlocks: Set<Posn>
)
