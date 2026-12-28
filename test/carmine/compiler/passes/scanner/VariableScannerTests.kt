package carmine.compiler.passes.scanner

import org.junit.jupiter.api.Test

class VariableScannerTests {
    @Test
    fun testVariablesAndModules() {
        scan(loadResource("modules_with_variables"))
    }
}
