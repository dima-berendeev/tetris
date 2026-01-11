package nl.berendeev.game.tetris

import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.toPersistentList
import kotlin.math.roundToInt
import kotlin.time.Duration.Companion.milliseconds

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
    return positions.any { it.y >= Cap.HEIGHT || it.x < 0 || it.x >= Cap.WIDTH }
}

fun hitSettledBlocksIncap(positions: Set<Posn>, cap: Cap): Boolean {
    return positions.any { cap[it.x, it.y] != BlockType.Empty }
}

fun handleTick(game: Game): Game {
    return game.moveTetrominoDown()
        .clearCompletedLines()
}

fun Game.clearCompletedLines(): Game {
    val capWithoutCompletedLines = cap.deleteCompletedLines()
    val completedCount = Cap.HEIGHT - capWithoutCompletedLines.lines.size
    val newScore = score + completedCount
    return copy(cap = capWithoutCompletedLines.restoreHeight(), score = newScore)
}

fun Cap.restoreHeight(): Cap {
    val needLines = Cap.HEIGHT - lines.size
    val newLines: PersistentList<PersistentList<BlockType>> = (1..needLines).map { Cap.EmptyLine }
        .toPersistentList()
    val fullLines = lines.addAll(0, newLines)
    return Cap(fullLines)
}

fun Cap.deleteCompletedLines(): Cap {
    val newLines = lines.filter { !it.isCompletedLine() }.toPersistentList()
    return Cap(newLines)
}

fun PersistentList<BlockType>.isCompletedLine(): Boolean {
    return all { it != BlockType.Empty }
}

fun Game.moveTetrominoDown(): Game {
    val tetrominoGeometry = tetrominoType.toGeometry()
    val newLeftTop = tetrominoLeftTop.withY(tetrominoLeftTop.y + 1)
    val newTetrominoAsCapBlocks = getTetrominoAsCapBlocks(tetrominoGeometry, orientation, newLeftTop)
    val tetrominoStopped =
        hitBorder(newTetrominoAsCapBlocks) || hitSettledBlocksIncap(newTetrominoAsCapBlocks, cap)
    return if (tetrominoStopped) {
        generateNewTetromino(settleTetromino(this))
    } else {
        copy(
            tetrominoLeftTop = newLeftTop,
            tetrominoAsCapBlocks = newTetrominoAsCapBlocks
        )
    }
}

fun Game.updateTetrominoAsCapBlocks(): Game {
    return this.copy(
        tetrominoAsCapBlocks = getTetrominoAsCapBlocks(
            tetrominoType.toGeometry(),
            orientation,
            tetrominoLeftTop
        )
    )
}

fun generateNewTetromino(game: Game): Game {
    val newTetrominoType = generateRandomTetrominoType()
    val newTetrominoGeometry = newTetrominoType.toGeometry()
    return game.copy(
        orientation = Orientation.Up,
        tetrominoLeftTop = Posn(5, 0),
        tetrominoType = newTetrominoType,
        tetrominoAsCapBlocks = getTetrominoAsCapBlocks(newTetrominoGeometry, Orientation.Up, Posn(5, 0))
    )
}

fun settleTetromino(game: Game): Game {
    return game.copy(cap = putTetrominoIntoCap(game.cap, game.tetrominoAsCapBlocks, game.tetrominoType))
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

fun generateRandomTetrominoType(): TetrominoType {
    return TetrominoType.entries.toList().random()
}

fun createNewGame(tetrominoType: TetrominoType = generateRandomTetrominoType()): Game {
    return Game(
        cap = Cap.Empty,
        orientation = Orientation.Up,
        tetrominoLeftTop = Posn(5, 0),
        tetrominoType = tetrominoType,
        tetrominoAsCapBlocks = emptySet(),
        fallInterval = 500.milliseconds,
        score = 0
    ).updateTetrominoAsCapBlocks()
}
