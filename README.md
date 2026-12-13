# 🎄 Advent of Code Kotlin Multiplatform Template

A template for [Advent of Code](https://adventofcode.com/) solutions in Kotlin Multiplatform. It is based on the official [Advent of Code Kotlin Template](https://github.com/kotlin-hands-on/advent-of-code-kotlin-template) and adds the things I used to set up by hand every day:

- The solutions build and run for the JVM and for the native target of the host, for example `macosArm64` on a Mac with Apple silicon.
- The [kodvent](https://github.com/DmitryNekrasov/kodvent) library is already a dependency, so its grids, graph search and data structures are available in every solution.
- All 12 days are there from the start. Each day has a solution class, a test class with 2 tests for each part and an empty `README.md` for the write-up.
- Gradle creates the puzzle input files when they are missing, and git ignores them.
- The README of your repository shows a stars badge under the title. It counts the commits whose subject ends with `AC`.

## Create a repository

With the [GitHub CLI](https://cli.github.com/), which also fills in the About section:

```sh
year=2026
gh repo create "AoC-$year" --public \
  --template DmitryNekrasov/advent-of-code-kotlin-multiplatform-template
gh repo edit "$(gh api user --jq .login)/AoC-$year" --description "Advent of Code $year" --add-topic \
  "advent-of-code,advent-of-code-$year,advent-of-code-$year-in-kotlin,advent-of-code-$year-kotlin,advent-of-code-in-kotlin,aoc,aoc-$year,aoc-$year-in-kotlin,aoc-$year-kotlin,aoc-in-kotlin,kodvent"
```

The green "Use this template" button works too. GitHub does not copy the description and the topics from a template, and a workflow is not allowed to set them, so after the button run the second command yourself, with the name of your repository. Do not fork the template. A fork keeps the name and the template flag, and the workflows skip a repository that has either.

Right after the repository is created, the `Template cleanup` workflow replaces this README with a short one that links back here, sets the Gradle project name to the name of the repository, and deletes the `LICENSE` file, the review profile in `.revmux` and itself. It takes about 20 seconds, so clone the repository when the `Template cleanup` commit is there:

```sh
gh repo clone "AoC-$year"
```

Then open it in IntelliJ IDEA. The first Gradle sync creates the input files.

## Layout

```
src
├── commonMain/kotlin/day01
│   ├── Day01.kt              the solution: class Day01 with part1 and part2
│   └── README.md             empty, for the write-up
└── commonTest/kotlin
    ├── Input.kt              readLines(path), which works on every target
    └── day01
        ├── Day01Test.kt      each part on the sample and on the full input
        ├── Day01_test01.txt  the sample from the puzzle text, ignored by git
        └── Day01.txt         your puzzle input, ignored by git
```

The days from `day02` to `day11` look the same. The last day has only one puzzle, so `Day12` has `solve` instead of `part1` and `part2`, and `Day12Test.kt` tests it on the sample and on the full input.

## Solve a day

1. Paste the sample from the puzzle text into `DayNN_test01.txt` and your puzzle input into `DayNN.txt`.
2. In `DayNNTest.kt`, replace the expected `0` of the `WithTestData` tests with the answers from the puzzle text. If the input needs parsing, do it in the `readInput` function of the test.
3. Write `part1` and `part2` in `DayNN.kt`, or `solve` in `Day12.kt`. Use only common Kotlin there. `jvmTest` also accepts a JVM class like `java.util.PriorityQueue`, but the native build fails on it. kodvent has a `Heap` for this.
4. Run the tests. In IntelliJ IDEA the gutter icon lets you choose the target. From the command line:

   ```sh
   ./gradlew jvmTest                     # the JVM
   ./gradlew macosArm64Test              # native, the task has the name of the host target
   ./gradlew check                       # every target
   ./gradlew jvmTest --tests 'day03.*'   # only day 3
   ```

   The `WithFullData` tests print the answers to submit: `Part 1 result = ...` and `Part 2 result = ...`, or `Result = ...` on day 12.
5. When the answer is accepted, commit with a subject that ends with `AC`, like `Day 3, Part 1: AC`.

The input files are empty until you fill them, so a new repository passes its tests. Advent of Code [asks not to publish the inputs](https://adventofcode.com/about#faq_copying), which is why `.gitignore` excludes them. Gradle creates the missing ones on every sync in IntelliJ IDEA and before every test run.

The JVM tests run with a 4 GB heap and a 64 MB stack. The native tests keep the default stack of the main thread, so a deep recursion that passes on the JVM can still overflow there, and then the native run ends with `Test running process exited unexpectedly`.

## Stars badge

The README of your repository shows the badge under the title. With 24 stars it looks like this:

![Advent of Code stars](https://img.shields.io/badge/%F0%9F%8E%84AoC-%E2%AD%9024-forestgreen?labelColor=darkred)

The `Stars badge` workflow runs on every push to `main` and counts the commits whose subject ends with the word `AC`. When the badge has to change, it gets the image from [shields.io](https://shields.io/) and publishes it as `stars.svg` on the `badges` branch. The README loads the image from there. The workflow does not commit to `main`, so your local branch does not fall behind.

- `Day 3, Part 1: AC` is a star. `Day 2, Part 2: AC on pretest` is not, and its revert is not either.
- Every run counts the whole history, so an amended or force-pushed commit does not break the number.
- The badge can be up to 5 minutes behind, because raw.githubusercontent.com caches the file.
- The repository has to be public, otherwise GitHub does not serve the image.
- The last day has only one puzzle, so its second star needs a commit of its own: `git commit --allow-empty -m "Day 12, Part 2: AC"`.

## Requirements

- JDK 17 to 26. The Gradle version of the template does not support JDK 27 yet.
- For the native target, a Mac with Apple silicon and Xcode, Linux x64 or Windows x64. On any other machine Gradle configures only the JVM target.

Only the tests use [kotlinx-io](https://github.com/Kotlin/kotlinx-io), to read the input files on every target.

## License

[Apache License 2.0](LICENSE), the same as the official template.
