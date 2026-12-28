package carmine.compiler.passes.scanner

import org.junit.jupiter.api.Test

class BlockScannerTests {
    @Test
    fun testBlockWithVariable() {
        scan(loadResource("block_with_variable"))
    }
}
