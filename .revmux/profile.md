# Advent of Code Kotlin Multiplatform Template

## What it is

- A GitHub template repository for Advent of Code solutions in Kotlin Multiplatform. It has one
  maintainer. A user creates a repository from it once a year and solves the puzzles there.
- It has no logic of its own. It is a Gradle build for the JVM and for the native target of the host,
  the kodvent library as a dependency, a small file reader for the tests, 12 day skeletons,
  2 workflows and 2 READMEs.
- A repository created from the template gets a copy of every file at that moment and no update
  later. `Template cleanup` runs there once, and `Stars badge` on every push to `main`.

## What a real failure looks like

- A repository created from the template does not build, or its tests fail, on the JVM or natively.
- An input file is missing when a test runs, or does not appear after a Gradle sync in IntelliJ IDEA.
- A test passes or fails for a reason other than the solution, like a wrong working directory, a
  filter that runs nothing, or a result left from an earlier run.
- `Template cleanup` fails, applies a part of its changes, or runs in the template itself.
- `Stars badge` counts wrongly, publishes a wrong image, commits to `main`, or fails on a push that
  changes nothing.
- A README states something the build or the workflows do not do. The user follows both READMEs
  literally, command by command.

## Blast radius

- A defect is copied into every repository created before the fix. The user meets it during the
  event, with a puzzle open and no time for the build.
- Both workflows run with `contents: write` in the repository of the user. `Template cleanup` deletes
  files and pushes to `main`, and `Stars badge` force-pushes the `badges` branch.
- There are no secrets, no services and no untrusted input, because only the owner of a repository
  pushes to it.

## The reporting bar

A finding must matter to a person who creates a repository from the template and solves puzzles in
it. Noise here:

- machinery the template leaves out on purpose, like a JVM toolchain, a version catalog, more Gradle
  modules, a linter, CI for the template, or a generator for the day skeletons
- tests for the day skeletons or for `readLines`
- hardening of the workflows against the owner of the repository, and pinning an action to a SHA
- support for hosts outside the 3 native targets of the build script
- style points on the day skeleton, and anything in the list of deliberate conventions below

## Where the rules live

- `README.md` is what the user is told to do. `.github/template-cleanup/README.md` is the README of
  a created repository, with `%NAME%` and `%REPOSITORY%` for `Template cleanup` to replace.
- `build.gradle.kts` has the targets, the task that creates the input files and the test settings.
- `.github/workflows/` has `stars.yml` and `template-cleanup.yml`. Their steps are bash scripts that
  run on `ubuntu-latest`.
- There is no `CLAUDE.md`, `AGENTS.md` or `CONTRIBUTING.md`.
- The versions of Kotlin, Gradle and the actions are recent. A claim about their API, defaults or
  deprecations needs a run or the real sources, not memory.

## Conventions that are deliberate

- A commit is a star when its subject ends with the word `AC`, not when it contains `AC`.
- The badge is the only file of an orphan `badges` branch, so the workflow never commits to `main`.
  The commit there keeps the URL of its image in the body, and a push that changes neither the count
  nor that URL does not call shields.io.
- The 2 workflows are separate, and each skips a repository that has the name of the template or its
  template flag.
- `Template cleanup` deletes `LICENSE`, `.revmux` and its own file in a created repository.
- A workflow cannot set the description and the topics of a repository, so the README gives `gh`
  commands for them.
- The 12 day skeletons are committed files. They follow the skeleton the maintainer uses by hand,
  which is a class with `part1` and `part2`, and a test with a companion object and a private
  `readInput`, where the parsing of a day goes. Days 1 to 11 are the same except for the day
  number. The last day has only one puzzle, so `Day12` has `solve` instead of the 2 parts, with a
  test on the sample and one on the full input that prints `Result = ...`.
- The input files are created empty, and the skeleton tests expect 0, so a new repository passes its
  tests. Git ignores the input files.
- `createInputFiles` runs before `prepareKotlinIdeaImport`, the task IntelliJ IDEA runs on a Gradle
  sync, and before every test task.
- The test tasks run every time, because they print the answers.
- A failed test prints its message without the stack trace.
- A native `--tests` filter that matches nothing fails.
- JVM tests get a 4 GB heap and a 64 MB stack. Native tests keep their default stack, and the README
  says so.
- The native target is the host only, on 3 hosts. Any other host gets the JVM target and a warning.
- There is no JVM toolchain, so the code compiles with the JDK that runs Gradle.
- The configuration cache is on.
- `readLines` drops the empty lines at the end of a file and no other line.
- Only the tests depend on kotlinx-io.
- The versions are in the build files only. The README does not repeat them.
- The READMEs use simple English, with short literal sentences, counts as digits, and no bold or
  italics.

## Languages

- Gradle Kotlin DSL for the build, Kotlin for the reader and the skeletons, YAML with bash for the
  workflows, Markdown for the READMEs.
