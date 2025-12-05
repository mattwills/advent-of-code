package org.avent.adventofcode.day1

import java.io.BufferedReader
import java.io.FileReader

const val INITIAL_POSITION = 50
const val LEFT = "L"
const val RIGHT = "R"
const val RANGE = 100
const val ROTATIONS_FILE = "src/main/resources/rotations.txt"

fun main() {
    val instructions = BufferedReader(FileReader(ROTATIONS_FILE))
    val password = getSecretEntrancePassword(instructions);

    println(password)
}

internal fun getSecretEntrancePassword(rotations: BufferedReader): Int {
    var position = INITIAL_POSITION
    var zeroCount = 0

    rotations.lineSequence().forEach { line ->
        val direction = getDirection(line)
        val amount = getAmount(line)

        position = when (direction) {
            LEFT -> position - amount
            RIGHT -> position + amount
            else -> throw InvalidRotationException("Invalid direction: $direction")
        }

        // Wrap around 0–99
        position = ((position % RANGE) + RANGE) % RANGE

        if (position == 0) {
            zeroCount++
        }
    }
    return zeroCount
}

private fun getDirection(line: String) = line.first().toString()

private fun getAmount(line: String): Int {
    val amountString = line.drop(1)
    if (!amountString.isNumeric()) {
        throw InvalidRotationException("Invalid amount: $amountString")
    }
    return amountString.toInt()
}
