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

fun hitBorder(positions: Set<Posn>): Boolean {
    return positions.any { it.y >= Cap.height || it.x < 0 || it.x >= Cap.width }
}

fun hitSettledBlocksIncap(positions: Set<Posn>, cap: Cap): Boolean {
    return positions.any { cap[it.x, it.y] != BlockType.Empty }
}

fun handleTick(game: Game): Game {
    val tetrominoGeometry = game.tetrominoType.toGeometry()
    val newLeftTop = game.tetrominoLeftTop.withY(game.tetrominoLeftTop.y + 1)
    val newTetrominoAsCapBlocks = getTetrominoAsCapBlocks(tetrominoGeometry, game.orientation, newLeftTop)
    val tetrominoStopped =
        hitBorder(newTetrominoAsCapBlocks) || hitSettledBlocksIncap(newTetrominoAsCapBlocks, game.cap)
    return if (tetrominoStopped) {
        game.copy(
            cap = putTetrominoIntoCap(game.cap, game.tetrominoAsCapBlocks, game.tetrominoType),
            orientation = Orientation.Up,
            tetrominoLeftTop = Posn(5, 0),
            tetrominoAsCapBlocks = getTetrominoAsCapBlocks(tetrominoGeometry, Orientation.Up, Posn(5, 0))
        )
    } else {
        game.copy(
            tetrominoLeftTop = newLeftTop,
            tetrominoAsCapBlocks = newTetrominoAsCapBlocks
        )
    }
}

fun putTetrominoIntoCap(
    cap: Cap,
    tetrominoAsCapBlocks: Set<Posn>,
    tetrominoType: TetrominoType
): Cap {
    var mutableCap = cap
    tetrominoAsCapBlocks.forEach { posn ->
        mutableCap = mutableCap.set(posn.x, posn.y, tetrominoType.toBlockType())
    }
    return mutableCap
}

fun moveTetrominoHorizontally(game: Game, dx: Int): Game {
    val tetrominoGeometry = game.tetrominoType.toGeometry()
    val newTetrominoLeftTop = game.tetrominoLeftTop.withX(game.tetrominoLeftTop.x + dx)
    val newTetrominoBlocks = getTetrominoAsCapBlocks(tetrominoGeometry, game.orientation, newTetrominoLeftTop)
    return if (!hitBorder(newTetrominoBlocks) && !hitSettledBlocksIncap(newTetrominoBlocks, game.cap)) {
        game.copy(
            tetrominoLeftTop = newTetrominoLeftTop,
            tetrominoAsCapBlocks = newTetrominoBlocks
        )
    } else {
        game
    }
}

fun rotateGameCw(game: Game): Game {
    val newOrientation = game.orientation.next()
    val newTetrominoAsCapBlocks =
        getTetrominoAsCapBlocks(game.tetrominoType.toGeometry(), orientation = newOrientation, game.tetrominoLeftTop)
    return game.copy(
        orientation = newOrientation,
        tetrominoAsCapBlocks = newTetrominoAsCapBlocks
    )
}

