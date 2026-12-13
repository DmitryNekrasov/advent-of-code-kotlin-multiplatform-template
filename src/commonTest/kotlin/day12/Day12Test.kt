package day12

import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day12Test {

    companion object {
        const val DAY = "12"
        val solution = Day12()
    }

    private fun readInput(fileName: String): List<String> {
        return readLines("src/commonTest/kotlin/day$DAY/$fileName")
    }

    @Test
    fun testSolveWithTestData() {
        val input = readInput("Day${DAY}_test01.txt")
        val result = solution.solve(input)
        assertEquals(0, result)
    }

    @Test
    fun testSolveWithFullData() {
        val input = readInput("Day${DAY}.txt")
        val result = solution.solve(input)
        println("Result = $result")
    }
}
