plugins {
    kotlin("multiplatform") version "2.4.21"
}

repositories {
    mavenCentral()
}

kotlin {
    jvm()

    // The native target is the machine that runs the build, if Kotlin/Native can build on it.
    val os = System.getProperty("os.name")
    val arch = System.getProperty("os.arch")
    when {
        os == "Mac OS X" && arch == "aarch64" -> macosArm64()
        os == "Linux" && arch == "amd64" -> linuxX64()
        os.startsWith("Windows") && arch == "amd64" -> mingwX64()
        else -> logger.warn("Kotlin/Native cannot build on $os $arch, so only the JVM target is configured.")
    }

    sourceSets {
        commonMain.dependencies {
            implementation("io.github.dmitrynekrasov:kodvent:0.4.1")
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation("org.jetbrains.kotlinx:kotlinx-io-core:0.9.3")
        }
    }
}

val testSources = layout.projectDirectory.dir("src/commonTest/kotlin")

val createInputFiles = tasks.register("createInputFiles") {
    group = "advent of code"
    description = "Creates the puzzle input files that are missing."
    val root = testSources.asFile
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
    // The tests read the inputs by path, so without this Gradle does not rerun them after an input changes.
    inputs.files(fileTree(testSources) { include("**/*.txt") }).withPropertyName("puzzleInputs")
    testLogging {
        showStandardStreams = true
    }
}
