package carmine.compiler.passes

import carmine.compiler.helpers.AstVisualizer
import carmine.compiler.helpers.GoldTestBase
import carmine.compiler.helpers.VisualizationMode

abstract class ParserTestBase : GoldTestBase("parser") {
    override fun execute(fileContent: String) : String {
        val scanner = Scanner(fileContent)
        val parser = Parser(scanner.scanTokens())
        val visualizer = AstVisualizer()

        val dotContent = visualizer.visualizeAST(parser.parse(), VisualizationMode.PRETTY_PRINT)

        return dotContent
    }
}