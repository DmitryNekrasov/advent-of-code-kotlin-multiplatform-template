import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import kotlinx.io.readLine

/**
 * Returns the lines of the text file at [path], without the line breaks and without the empty lines at the end.
 *
 * A relative [path] starts at the project directory, because Gradle runs the tests of every target from there.
 */
fun readLines(path: String): List<String> =
    SystemFileSystem.source(Path(path)).buffered().use { source ->
        generateSequence { source.readLine() }.toList()
    }.dropLastWhile { it.isEmpty() }
