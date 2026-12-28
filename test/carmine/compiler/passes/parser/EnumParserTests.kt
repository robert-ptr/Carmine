package carmine.compiler.passes.parser

import carmine.compiler.structures.Expr
import carmine.compiler.structures.Stmt
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Test

class EnumParserTests {
    @Test
    fun testEnumAndVariables() {
        val statements = parse(loadResource("enum_and_variables"))

        assertEquals(4, statements.size)
        assertInstanceOf(Stmt.Enum::class.java, statements[0])
        assertInstanceOf(Stmt.Expression::class.java, statements[1]) // 3+7

        assertExpressionOf<Expr.Variable>(statements[2]) // var b = 7
        assertExpressionOf<Expr.Variable>(statements[3]) // var a = ...
    }

    @Test
    fun testEnumIntensity() {
        val statements = parse(loadResource("enum_named_intensity"))

        assertEquals(3, statements.size)

        assertInstanceOf(Stmt.Enum::class.java, statements[0])

        assertExpressionOf<Expr.Variable>(statements[1]) // var val
        assertExpressionOf<Expr.Module>(statements[2]) // module mod1
    }
}
