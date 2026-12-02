import org.gradle.api.tasks.testing.logging.TestExceptionFormat

plugins {
    kotlin("multiplatform") version "2.4.21"
}

repositories {
    mavenCentral()
}

kotlin {
    jvm()

    // The native target is the machine that runs the build, if both Kotlin/Native and kodvent support it.
    val os = System.getProperty("os.name")
    val arch = System.getProperty("os.arch")
    when {
        os == "Mac OS X" && arch == "aarch64" -> macosArm64()
        os == "Linux" && arch == "amd64" -> linuxX64()
        os.startsWith("Windows") && arch == "amd64" -> mingwX64()
        else -> logger.warn("There is no native target for $os $arch, so only the JVM target is configured.")
    }

    sourceSets {
        commonMain.dependencies {
            implementation("io.github.dmitrynekrasov:kodvent:0.4.2")
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation("org.jetbrains.kotlinx:kotlinx-io-core:0.9.3")
        }
    }
}

val createInputFiles = tasks.register("createInputFiles") {
    group = "advent of code"
    description = "Creates the puzzle input files that are missing."
    val root = file("src/commonTest/kotlin")
    doLast {
        val days = root.listFiles { file -> file.isDirectory && Regex("day\\d{2}").matches(file.name) }.orEmpty()
        for (dir in days) {
            val day = dir.name.removePrefix("day")
            dir.resolve("Day$day.txt").createNewFile()
            dir.resolve("Day${day}_test01.txt").createNewFile()
        }
    }
}

// IntelliJ IDEA runs this task on every Gradle sync.
tasks.named("prepareKotlinIdeaImport") {
    dependsOn(createInputFiles)
}

tasks.withType<AbstractTestTask>().configureEach {
    dependsOn(createInputFiles)
    // The tests read the inputs by path and print the answers, so they run every time.
    outputs.upToDateWhen { false }
    // The Kotlin plugin turns this off for native tests, so a mistyped --tests filter would pass without running anything.
    filter.isFailOnNoMatchingTests = true
    testLogging {
        showStandardStreams = true
        // Shows the message of a failure, like the expected and the actual value, without the stack trace.
        exceptionFormat = TestExceptionFormat.FULL
        showStackTraces = false
    }
}

// Gradle gives a test JVM a 512 MB heap and the default thread stack, which a search over many states
// or a recursion over a whole puzzle grid can exceed. This is for the JVM only: a native test keeps
// the default stack of its main thread.
tasks.withType<Test>().configureEach {
    maxHeapSize = "4g"
    jvmArgs("-Xss64m")
}
