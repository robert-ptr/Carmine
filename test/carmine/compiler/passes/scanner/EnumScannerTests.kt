package carmine.compiler.passes.scanner

import carmine.compiler.structures.Token
import carmine.compiler.structures.TokenType
import org.junit.jupiter.api.Test

class EnumScannerTests {
    @Test
    fun testEnumAndVariables() {
        val tokens = scan(loadResource("enum_and_variables"))
        val expectedTokens = listOf(
            Token(TokenType.ENUM, "enum", null, 1),
            Token(TokenType.LBRACE, "{", null, 2),
            Token(TokenType.IDENTIFIER, "MIN", null, 3),
            Token(TokenType.ASSIGN, "=", null, 3),
            Token(TokenType.DECIMAL, "5", 5, 3),
            Token(TokenType.PLUS, "+", null, 3),
            Token(TokenType.DECIMAL, "3", 3, 3),
            Token(TokenType.COMMA, ",", null, 3),
            Token(TokenType.IDENTIFIER, "MAX", null, 4),
            Token(TokenType.ASSIGN, "=", null, 4),
            Token(TokenType.IDENTIFIER, "MIN", null, 4),
            Token(TokenType.PLUS, "+", null, 4),
            Token(TokenType.DECIMAL, "10", 10, 4),
            Token(TokenType.RBRACE, "}", null, 5),
            Token(TokenType.SEMICOLON, ";", null, 5),

            Token(TokenType.DECIMAL, "3", 3, 7),
            Token(TokenType.PLUS, "+", null, 7),
            Token(TokenType.DECIMAL, "7", 7, 7),
            Token(TokenType.SEMICOLON, ";", null, 7),

            Token(TokenType.VAR, "var", null, 9),
            Token(TokenType.IDENTIFIER, "b", null, 9),
            Token(TokenType.ASSIGN, "=", null, 9),
            Token(TokenType.DECIMAL, "7", 7, 9),
            Token(TokenType.SEMICOLON, ";", null, 9),

            Token(TokenType.VAR, "var", null, 10),
            Token(TokenType.IDENTIFIER, "a", null, 10),
            Token(TokenType.ASSIGN, "=", null, 10),
            Token(TokenType.LPAREN, "(", null, 10),
            Token(TokenType.MINUS, "-", null, 10),
            Token(TokenType.DECIMAL, "5", 5, 10),
            Token(TokenType.PLUS, "+", null, 10),
            Token(TokenType.DECIMAL, "3", 3, 10),
            Token(TokenType.MUL, "*", null, 10),
            Token(TokenType.LPAREN, "(", null, 10),
            Token(TokenType.MINUS, "-", null, 10),
            Token(TokenType.DECIMAL, "2", 2, 10),
            Token(TokenType.RPAREN, ")", null, 10),
            Token(TokenType.RPAREN, ")", null, 10),
            Token(TokenType.PLUS, "+", null, 10),
            Token(TokenType.IDENTIFIER, "b", null, 10),
            Token(TokenType.SEMICOLON, ";", null, 10),
            Token(TokenType.EOF, "", null, 11))

        assertTokensEqual(expectedTokens, tokens)
    }

    @Test
    fun testEnumIntensity() {
        scan(loadResource("enum_named_intensity"))
    }
}
