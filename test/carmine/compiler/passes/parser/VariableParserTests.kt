package carmine.compiler.passes.parser

import carmine.compiler.structures.Expr
import carmine.compiler.structures.Stmt
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Test

class VariableParserTests {
    @Test
    fun testVariablesAndModules() {
        val statements = parse(loadResource("modules_with_variables"))

        // 5 statements expected
        assertEquals(5, statements.size)

        assertExpressionOf<Expr.Variable>(statements[0]) // var b
        assertExpressionOf<Expr.Variable>(statements[1]) // var a
        assertExpressionOf<Expr.Variable>(statements[2]) // var c

        val inv = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[3])
        assertEquals("INV", inv.name.lexeme)

        val and3 = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[4])
        assertEquals("AND3", and3.name.lexeme)
    }
}
