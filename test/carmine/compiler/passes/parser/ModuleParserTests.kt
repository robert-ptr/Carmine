package carmine.compiler.passes.parser

import carmine.compiler.structures.Expr
import carmine.compiler.structures.Stmt
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Test

class ModuleParserTests {
    @Test
    fun testModulesAndLogic() {
        val statements = parse(loadResource("modules_logic"))

        assertEquals(5, statements.size)

        val xor = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[0])
        assertEquals("XOR", xor.name.lexeme)

        val nand = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[1])
        assertEquals("NAND", nand.name.lexeme)

        assertEquals("operand1", assertExpressionOf<Expr.Module>(statements[2]).assignment.name.lexeme)
        assertEquals("operand2", assertExpressionOf<Expr.Module>(statements[3]).assignment.name.lexeme)
        assertEquals("output", assertExpressionOf<Expr.Module>(statements[4]).assignment.name.lexeme)
    }

    @Test
    fun testEmptyModules() {
        val statements = parse(loadResource("modules_empty"))

        assertEquals(2, statements.size)

        val inv = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[0])
        assertEquals("INV", inv.name.lexeme)

        val and3 = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[1])
        assertEquals("AND3", and3.name.lexeme)
    }
}
