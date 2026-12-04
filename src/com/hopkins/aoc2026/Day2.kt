package com.hopkins.aoc2026

import java.io.File
import java.io.FileInputStream

const val COLOR_ORDER = "roygbv"
const val LONGEST_ORDER = "rvbgyo"

fun main(args: Array<String>) {
    val inputFilename = args[0]
    val line = "r" + FileInputStream(File(inputFilename)).bufferedReader().readLines().first()

    val validColors = COLOR_ORDER.toSet()
    check(line.all { validColors.contains(it) }) { "All chars must be a valid color"}

    println("colors: $line")
    val distances = line.zipWithNext().map { distance(it.first, it.second) }
    println("distances: $distances")
    val sum = distances.sum()
    println("sum: $sum")

    val sortLookup = LONGEST_ORDER.associateWith { LONGEST_ORDER.indexOf(it) }
    val linePart2 = line.map { it }.sortedBy { sortLookup[it] }
    println("re-ordered colors: $linePart2")
    val distancesPart2 = linePart2.zipWithNext().map { distance(it.first, it.second) }
    println("re-ordered distances: $distancesPart2")
    val sumPart2 = distancesPart2.sum()
    println("re-ordered sum: $sumPart2")
}

private fun distance(from: Char, to: Char): Int {
    val fromIndex = COLOR_ORDER.indexOf(from)
    val toIndex = COLOR_ORDER.indexOf(to)

    if (fromIndex < toIndex) {
        return toIndex - fromIndex
    } else {
        return (toIndex + COLOR_ORDER.length) - fromIndex
    }
}