# %NAME%

[![Advent of Code stars](https://raw.githubusercontent.com/%REPOSITORY%/badges/stars.svg)](https://adventofcode.com/)

My solutions for [Advent of Code](https://adventofcode.com/) in Kotlin Multiplatform. They build for the JVM and for the native target of the host.

This repository was created from the [Advent of Code Kotlin Multiplatform Template](https://github.com/DmitryNekrasov/advent-of-code-kotlin-multiplatform-template) and uses the [kodvent](https://github.com/DmitryNekrasov/kodvent) library.

- The solution of a day is in `src/commonMain/kotlin/dayNN`, and its tests are in `src/commonTest/kotlin/dayNN`.
- The puzzle inputs are in `DayNN.txt` and `DayNN_test01.txt` next to the tests. Gradle creates these files, and git ignores them.
- `./gradlew jvmTest` runs the tests on the JVM, and `./gradlew check` runs them on every target.
- The badge counts the commits whose subject ends with `AC`, like `Day 3, Part 1: AC`.
