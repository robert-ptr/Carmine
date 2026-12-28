package carmine.compiler.passes.scanner

import org.junit.jupiter.api.Test

class ExpressionScannerTests {
    @Test
    fun testArithmeticExpression() {
        scan(loadResource("arithmetic_expression"))
    }
}
