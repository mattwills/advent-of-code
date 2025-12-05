package org.avent.adventofcode.day1

fun String.isNumeric(): Boolean {
    return this.all { char -> char.isDigit() }
}