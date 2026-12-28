package carmine.compiler.passes.parser

import carmine.compiler.passes.Parser
import carmine.compiler.passes.Scanner
import carmine.compiler.structures.Expr
import carmine.compiler.structures.Stmt
import org.junit.jupiter.api.Assertions.assertInstanceOf

private object ResourceAnchor

fun loadResource(name: String): String {
    val path = "/parser/$name.txt"
    val stream = ResourceAnchor::class.java.getResourceAsStream(path)
        ?: throw IllegalStateException("Test resource not found on classpath: $path")
    return stream.use { String(it.readBytes(), Charsets.UTF_8) }
}

fun parse(source: String): List<Stmt?> {
    val tokens = Scanner(source).scanTokens()
    return Parser(tokens).parse()
}

// asserts the statement is an expression statement wrapping an Expr of type E,
// and returns that inner expression
inline fun <reified E : Expr> assertExpressionOf(stmt: Stmt?): E {
    val expression = assertInstanceOf(Stmt.Expression::class.java, stmt)
    return assertInstanceOf(E::class.java, expression.expr)
}
