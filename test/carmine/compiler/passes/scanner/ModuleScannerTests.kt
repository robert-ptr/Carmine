package carmine.compiler.passes.scanner

import carmine.compiler.structures.Token
import carmine.compiler.structures.TokenType
import org.junit.jupiter.api.Test

class ModuleScannerTests {
    @Test
    fun testModulesAndLogic() {
        val tokens = scan(loadResource("modules_logic"))
        val expectedTokens = listOf(
            Token(TokenType.MODULE, "module", null, 1),
            Token(TokenType.IDENTIFIER, "XOR", null, 1),
            Token(TokenType.LPAREN, "(", null, 1),
            Token(TokenType.IDENTIFIER, "a", null, 1),
            Token(TokenType.COMMA, ",", null, 1),
            Token(TokenType.IDENTIFIER, "b", null, 1),
            Token(TokenType.RPAREN, ")", null, 1),
            Token(TokenType.ARROW, "->", null, 1),
            Token(TokenType.IDENTIFIER, "out", null, 1),
            Token(TokenType.LBRACE, "{", null, 2),
            Token(TokenType.IDENTIFIER, "out", null, 3),
            Token(TokenType.ASSIGN, "=", null, 3),
            Token(TokenType.AND, "and", null, 3),
            Token(TokenType.LPAREN, "(", null, 3),
            Token(TokenType.OR, "or", null, 3),
            Token(TokenType.LPAREN, "(", null, 3),
            Token(TokenType.IDENTIFIER, "a", null, 3),
            Token(TokenType.COMMA, ",", null, 3),
            Token(TokenType.IDENTIFIER, "b", null, 3),
            Token(TokenType.RPAREN, ")", null, 3),
            Token(TokenType.COMMA, ",", null, 3),
            Token(TokenType.NOT, "not", null, 3),
            Token(TokenType.LPAREN, "(", null, 3),
            Token(TokenType.AND, "and", null, 3),
            Token(TokenType.LPAREN, "(", null, 3),
            Token(TokenType.IDENTIFIER, "a", null, 3),
            Token(TokenType.COMMA, ",", null, 3),
            Token(TokenType.IDENTIFIER, "b", null, 3),
            Token(TokenType.RPAREN, ")", null, 3),
            Token(TokenType.RPAREN, ")", null, 3),
            Token(TokenType.RPAREN, ")", null, 3),
            Token(TokenType.SEMICOLON, ";", null, 3),
            Token(TokenType.RBRACE, "}", null, 4),

            Token(TokenType.MODULE, "module", null, 6),
            Token(TokenType.IDENTIFIER, "NAND", null, 6),
            Token(TokenType.LPAREN, "(", null, 6),
            Token(TokenType.IDENTIFIER, "a", null, 6),
            Token(TokenType.COMMA, ",", null, 6),
            Token(TokenType.IDENTIFIER, "b", null, 6),
            Token(TokenType.RPAREN, ")", null, 6),
            Token(TokenType.ARROW, "->", null, 6),
            Token(TokenType.IDENTIFIER, "out", null, 6),
            Token(TokenType.LBRACE, "{", null, 7),
            Token(TokenType.IDENTIFIER, "out", null, 8),
            Token(TokenType.ASSIGN, "=", null, 8),
            Token(TokenType.NOT, "not", null, 8),
            Token(TokenType.LPAREN, "(", null, 8),
            Token(TokenType.AND, "and", null, 8),
            Token(TokenType.LPAREN, "(", null, 8),
            Token(TokenType.IDENTIFIER, "a", null, 8),
            Token(TokenType.COMMA, ",", null, 8),
            Token(TokenType.IDENTIFIER, "b", null, 8),
            Token(TokenType.RPAREN, ")", null, 8),
            Token(TokenType.RPAREN, ")", null, 8),
            Token(TokenType.SEMICOLON, ";", null, 8),
            Token(TokenType.RBRACE, "}", null, 9),

            Token(TokenType.MODULE, "module", null, 11),
            Token(TokenType.IDENTIFIER, "operand1", null, 11),
            Token(TokenType.ASSIGN, "=", null, 11),
            Token(TokenType.DECIMAL, "1", 1, 11),
            Token(TokenType.SEMICOLON, ";", null, 11),

            Token(TokenType.MODULE, "module", null, 12),
            Token(TokenType.IDENTIFIER, "operand2", null, 12),
            Token(TokenType.ASSIGN, "=", null, 12),
            Token(TokenType.DECIMAL, "0", 0, 12),
            Token(TokenType.SEMICOLON, ";", null, 12),

            Token(TokenType.MODULE, "module", null, 13),
            Token(TokenType.IDENTIFIER, "output", null, 13),
            Token(TokenType.ASSIGN, "=", null, 13),
            Token(TokenType.IDENTIFIER, "XOR", null, 13),
            Token(TokenType.LPAREN, "(", null, 13),
            Token(TokenType.IDENTIFIER, "NAND", null, 13),
            Token(TokenType.LPAREN, "(", null, 13),
            Token(TokenType.IDENTIFIER, "operand1", null, 13),
            Token(TokenType.COMMA, ",", null, 13),
            Token(TokenType.IDENTIFIER, "operand2", null, 13),
            Token(TokenType.RPAREN, ")", null, 13),
            Token(TokenType.COMMA, ",", null, 13),
            Token(TokenType.DECIMAL, "1", 1, 13),
            Token(TokenType.RPAREN, ")", null, 13),
            Token(TokenType.SEMICOLON, ";", null, 13),
            Token(TokenType.EOF, "", null, 14))

        assertTokensEqual(expectedTokens, tokens)
    }

    @Test
    fun testEmptyModules() {
        scan(loadResource("modules_empty"))
    }
}
