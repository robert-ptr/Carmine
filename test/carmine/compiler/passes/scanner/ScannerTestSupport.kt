package carmine.compiler.passes.scanner

import carmine.compiler.passes.Scanner
import carmine.compiler.structures.Token
import org.junit.jupiter.api.Assertions.assertEquals

private object ResourceAnchor

fun loadResource(name: String): String {
    val path = "/scanner/$name.txt"
    val stream = ResourceAnchor::class.java.getResourceAsStream(path)
        ?: throw IllegalStateException("Test resource not found on classpath: $path")
    return stream.use { String(it.readBytes(), Charsets.UTF_8) }
}

fun scan(source: String): List<Token> = Scanner(source).scanTokens()

fun assertTokensEqual(expected: List<Token>, actual: List<Token>) {
    assertEquals(expected.size, actual.size)

    for (i in 0 until minOf(actual.size, expected.size)) {
        assertEquals(expected[i], actual[i])
    }
}
