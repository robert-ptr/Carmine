package carmine.compiler.passes

import org.junit.jupiter.api.Test

class ParserTests : ParserTestBase() {
    @Test fun testIfInsideModule() = runTest()
    @Test fun testBlockWithVariable() = runTest()

    @Test fun testEnumAndVariables() = runTest()
    @Test fun testEnumIntensity() = runTest()

    @Test fun testArithmeticExpression() = runTest()

    @Test fun testComplexModulesWithLoops() = runTest()

    @Test fun testWhileInsideModule() = runTest()

    @Test fun testEmptyProgram() = runTest()
    @Test fun testSimpleComment() = runTest()

    @Test fun testModulesAndLogic() = runTest()
    @Test fun testEmptyModules() = runTest()

    @Test fun testVariablesAndModules() = runTest()
}
