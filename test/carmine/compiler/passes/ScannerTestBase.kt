package carmine.compiler.passes

import carmine.compiler.helpers.GoldTestBase

abstract class ScannerTestBase : GoldTestBase("scanner") {
    override fun execute(fileContent: String) : String {
        val scanner = Scanner(fileContent)

        return scanner.scanTokens().toString()
    }
}