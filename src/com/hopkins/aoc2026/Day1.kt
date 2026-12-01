package com.hopkins.aoc2026

import java.io.File
import java.io.FileInputStream


fun main(args: Array<String>) {
    val inputFilename = args[0]
    val lines = FileInputStream(File(inputFilename)).bufferedReader().readLines()

    val countMap = lines
        .map { it.trim() }
        .filter { it.isNotEmpty() }
        .map { it.toInt() }
        .groupingBy { it }
        .eachCount()
    println("First 10 items: ${countMap.entries.take(10)}")

    val topThree = countMap
        .entries
        .sortedByDescending { it.value }
        .take(3)
    println("top 3 items: $topThree")

    val leastThree = countMap
        .entries
        .sortedBy { it.value }
        .take(3)
    println("lease 3 items: $leastThree")

    val topProduct = multiplyAll(topThree.map { it.key } )
    println("Top product: $topProduct")
    val leastProduct = multiplyAll(leastThree.map { it.key })
    println("Least product: $leastProduct")
}

private fun multiplyAll(items: List<Int>): Long {
    return items.map { it.toLong() }.reduce { acc, i -> acc * i }
}
