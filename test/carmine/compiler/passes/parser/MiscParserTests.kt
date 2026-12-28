package carmine.compiler.passes.parser

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MiscParserTests {
    @Test
    fun testEmptyProgram() {
        val statements = parse("")

        // 0 statements expected
        assertEquals(0, statements.size)
    }

    @Test
    fun testSimpleComment() {
        val statements = parse("// hello")

        assertEquals(0, statements.size)
    }
}
