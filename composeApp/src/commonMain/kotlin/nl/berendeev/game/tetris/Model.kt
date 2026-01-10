package nl.berendeev.game.tetris

import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.toPersistentList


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
    T, S, Z, J, L, O, I, Clearing, Empty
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


data class Cap(private val cells: PersistentList<PersistentList<BlockType>>) {

    operator fun get(x: Int, y: Int) = cells[x][y]

    fun set(x: Int, y: Int, value: BlockType): Cap {
        val oldColumn = cells[x]
        val newColumn = oldColumn.set(y, value)
        val newCells = cells.set(x, newColumn)
        return Cap(newCells)
    }

    companion object {
        const val HEIGHT = 15
        const val WIDTH = 10

        val Empty = Cap(
            List(WIDTH) {
                List(HEIGHT) {
                    BlockType.Empty
                }.toPersistentList()
            }.toPersistentList()
        )
    }
}

fun example(cap: Cap) {
    val a: BlockType = cap[1, 0]
    val b = cap.set(1, 2, BlockType.T)
}

enum class TetrominoType {
    T, O, I, Z, S, J, L
}


fun TetrominoType.toBlockType(): BlockType =
    when (this) {
        TetrominoType.T -> BlockType.T
        TetrominoType.Z -> BlockType.Z
        TetrominoType.S -> BlockType.S
        TetrominoType.J -> BlockType.J
        TetrominoType.L -> BlockType.L
        TetrominoType.O -> BlockType.O
        TetrominoType.I -> BlockType.I
    }


data class TetrominoGeometry(val pivot: PosnF, val positions: Set<Posn>)

data class Game(
    val cap: Cap,
    val orientation: Orientation,
    val tetrominoLeftTop: Posn,
    val tetrominoType: TetrominoType,
    val tetrominoAsCapBlocks: Set<Posn>
)
