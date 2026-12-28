package carmine.compiler.passes.parser

import carmine.compiler.structures.Expr
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ExpressionParserTests {
    @Test
    fun testArithmeticExpression() {
        val statements = parse(loadResource("arithmetic_expression"))

        assertEquals(1, statements.size)
        assertExpressionOf<Expr.Binary>(statements[0])
    }
}
