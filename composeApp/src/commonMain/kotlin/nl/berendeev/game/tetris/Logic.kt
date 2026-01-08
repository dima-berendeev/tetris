package nl.berendeev.game.tetris

import kotlin.math.roundToInt

fun rotatePosnCw(position: Posn, pivot: PosnF): Posn {
    val dx = position.x - pivot.x
    val dy = position.y - pivot.y
    val x = pivot.x - dy
    val y = pivot.y + dx
    return Posn(x.roundToInt(), y.roundToInt())
}


fun orientPosn(posn: Posn, pivot: PosnF, orientation: Orientation): Posn {
    val rotateNumber = when (orientation) {
        Orientation.Up -> 0
        Orientation.Right -> 1
        Orientation.Down -> 2
        Orientation.Left -> 3
    }
    var mutablePosn = posn
    repeat(rotateNumber) {
        mutablePosn = rotatePosnCw(mutablePosn, pivot)
    }

    return mutablePosn
}


fun orientAllPosn(positions: Set<Posn>, pivot: PosnF, orientation: Orientation): Set<Posn> {
    return positions.map { orientPosn(it, pivot, orientation) }.toSet()
}

fun moveBocks(blocks: Set<Posn>, to: Posn): Set<Posn> {
    return blocks.map { Posn(it.x + to.x, it.y + to.y) }
        .toSet()
}

fun getTetrominoAsCapBlocks(geometry: TetrominoGeometry, orientation: Orientation, to: Posn): Set<Posn> {
    return moveBocks(orientAllPosn(geometry.positions, geometry.pivot, orientation), to)
}

fun handleTick(game: Game): Game {
    val tetrominoGeometry = game.tetrominoType.toGeometry()
    val newLeftTop = game.tetrominoLeftTop.withY(game.tetrominoLeftTop.y + 1)
    return game.copy(
        tetrominoLeftTop = newLeftTop,
        tetrominoAsCapBlocks = getTetrominoAsCapBlocks(tetrominoGeometry, game.orientation, game.tetrominoLeftTop)
    )
}


