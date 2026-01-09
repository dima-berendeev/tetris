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


data class Cap(private val cells: PersistentList<PersistentList<BlockType>>) {

    operator fun get(x: Int, y: Int) = cells[x][y]

//    fun forEach((x:Int, y:Int)->Unit){
//
//    }

    fun set(x: Int, y: Int, value: BlockType): Cap {
        val oldColumn = cells[x]
        val newColumn = oldColumn.set(y, value)
        val newCells = cells.set(x, newColumn)
        return Cap(
            newCells
        )
    }

    companion object {
        val height = 10
        val width = 10

        val Empty = Cap(
            List(width) {
                List(height) {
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
