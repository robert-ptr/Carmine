package carmine.compiler.passes.parser

import carmine.compiler.structures.Expr
import carmine.compiler.structures.Stmt
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Test

class LoopParserTests {
    // also keeps the original whole-program assertions of the combined loops/conditionals test
    @Test
    fun testComplexModulesWithLoops() {
        val statements = parse(loadResource("modules_with_loops_and_conditionals"))

        assertEquals(5, statements.size)

        assertInstanceOf(Stmt.Enum::class.java, statements[0])

        assertExpressionOf<Expr.Variable>(statements[1]) // var val

        val xor10 = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[2])
        assertEquals("xor10", xor10.name.lexeme)
        // check while loop inside xor10
        // xor10 statements: var i = 0; while...
        assertEquals(2, xor10.statements.statements.size)
        assertInstanceOf(Stmt.While::class.java, xor10.statements.statements[1])

        val xorc = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[3])
        assertEquals("xorc", xorc.name.lexeme)

        val xor1 = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[4])
        assertEquals("xor1", xor1.name.lexeme)
    }

    @Test
    fun testWhileInsideModule() {
        val statements = parse(loadResource("modules_with_loops_and_conditionals"))

        val xor10 = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[2])
        assertEquals("xor10", xor10.name.lexeme)
        assertEquals(2, xor10.statements.statements.size)
        assertInstanceOf(Stmt.While::class.java, xor10.statements.statements[1])
    }
}
