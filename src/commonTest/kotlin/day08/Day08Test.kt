package day08

import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day08Test {

    companion object {
        const val DAY = "08"
        val solution = Day08()
    }

    private fun readInput(fileName: String): List<String> {
        return readLines("src/commonTest/kotlin/day$DAY/$fileName")
    }

    @Test
    fun testPart1WithTestData() {
        val input = readInput("Day${DAY}_test01.txt")
        val result = solution.part1(input)
        assertEquals(0, result)
    }

    @Test
    fun testPart1WithFullData() {
        val input = readInput("Day${DAY}.txt")
        val result = solution.part1(input)
        println("Part 1 result = $result")
    }

    @Test
    fun testPart2WithTestData() {
        val input = readInput("Day${DAY}_test01.txt")
        val result = solution.part2(input)
        assertEquals(0, result)
    }

    @Test
    fun testPart2WithFullData() {
        val input = readInput("Day${DAY}.txt")
        val result = solution.part2(input)
        println("Part 2 result = $result")
    }
}
