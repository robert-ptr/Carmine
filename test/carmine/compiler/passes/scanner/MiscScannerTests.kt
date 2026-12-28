package carmine.compiler.passes.scanner

import carmine.compiler.structures.Token
import carmine.compiler.structures.TokenType
import org.junit.jupiter.api.Test

class MiscScannerTests {
    @Test
    fun testEmptyProgram() {
        val tokens = scan("")
        val expectedTokens = listOf(
            Token(TokenType.EOF, "", null, 1))

        assertTokensEqual(expectedTokens, tokens)
    }

    @Test
    fun testSimpleComment() {
        val tokens = scan("// hello")
        val expectedTokens = listOf(
            Token(TokenType.EOF, "", null, 1))

        assertTokensEqual(expectedTokens, tokens)
    }
}
