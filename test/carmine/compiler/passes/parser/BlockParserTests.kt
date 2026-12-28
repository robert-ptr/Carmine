package carmine.compiler.passes.parser

import carmine.compiler.structures.Expr
import carmine.compiler.structures.Stmt
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Test

class BlockParserTests {
    @Test
    fun testBlockWithVariable() {
        val statements = parse(loadResource("block_with_variable"))

        // 1 block statement expected
        assertEquals(1, statements.size)

        val block = assertInstanceOf(Stmt.Block::class.java, statements[0])
        assertEquals(1, block.statements.size)
        // var test = 0; inside block is parsed as Expression(Variable)
        assertExpressionOf<Expr.Variable>(block.statements[0])
    }
}
