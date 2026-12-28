package carmine.compiler.passes.parser

import carmine.compiler.structures.Stmt
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Test

class ConditionalParserTests {
    @Test
    fun testIfInsideModule() {
        val statements = parse(loadResource("modules_with_loops_and_conditionals"))

        val xorc = assertInstanceOf(Stmt.ModuleFunction::class.java, statements[3])
        assertEquals("xorc", xorc.name.lexeme)
        // check if inside xorc
        assertEquals(1, xorc.statements.statements.size)
        assertInstanceOf(Stmt.If::class.java, xorc.statements.statements[0])
    }
}
