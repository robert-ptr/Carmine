package carmine.compiler.passes

import carmine.compiler.helpers.AstVisitor
import carmine.compiler.structures.*

class ConstantPropagator : AstVisitor<Any?> {
    var varEnvironment: Environment? = Environment()

    override fun visitLiteralExpr(expr : Expr.Literal) : Any? = expr.objVal

    override fun visitUnaryExpr(expr : Expr.Unary) : Any? {
        val right = expr.right?.accept(this)

        if (right != null)
            expr.right = Expr.Literal(expr.line, right)

        return null
    }

    override fun visitBinaryExpr(expr : Expr.Binary) : Any? {
        val left = expr.left?.accept(this)
        val right = expr.right?.accept(this)

        if (left != null)
            expr.left = Expr.Literal(expr.line, left)
        if (right != null)
            expr.right = Expr.Literal(expr.line, right)

        return null
    }

    // TO DO: write the body of this function
    override fun visitCallExpr(call : Expr.Call) : Any? {
        return null
    }

    override fun visitGroupExpr(group : Expr.Group) : Any? {
        group.expr?.accept(this)

        return null
    }

    override fun visitAssignmentExpr(assignment : Expr.Assignment) : Any? {
        assignment.right?.accept(this)

        return null
    }

    // TO DO: test this function
    override fun visitIdentifierExpr(identifier : Expr.Identifier) : Any? {
        var varEnv : Environment? = varEnvironment

        while (varEnv != null)
        {
            if (varEnv.contains(identifier.name))
                return (varEnv.get(identifier.name) as Expr.Literal).objVal

            varEnv = varEnv.getEnclosing()
        }

        return null
    }

    override fun visitForStmt(forStmt : Stmt.For ) : Any? {
        forStmt.minValue?.accept(this)
        forStmt.maxValue?.accept(this)
        forStmt.body.accept(this)

        return null
    }

    override fun visitWhileStmt(whileStmt : Stmt.While) : Any? {
        whileStmt.condition?.accept(this)
        whileStmt.body.accept(this)

        return null
    }

    override fun visitIfStmt(ifStmt : Stmt.If) : Any? {
        ifStmt.condition?.accept(this)
        ifStmt.thenStmt.accept(this)

        ifStmt.elseStmt?.accept(this)

        return null
    }

    // TO DO: check this function again
    override fun visitEnumStmt(enumStmt : Stmt.Enum) : Any? {

        val newEnv = Environment()
        newEnv.addEnclosing(varEnvironment)
        varEnvironment = newEnv

        for (expr in enumStmt.assignments) {
            expr?.accept(this)
            if (expr?.right is Expr.Literal)
                varEnvironment?.getVariables()[expr.name.lexeme] = expr.right!! // maybe this could be cleaner

        }

        varEnvironment = varEnvironment?.getEnclosing()
        return null
    }

    override fun visitConstFunctionStmt(varFunction : Stmt.VarFunction) : Any?
    {
        val newEnv = Environment()
        newEnv.addEnclosing(varEnvironment)
        varEnvironment = newEnv

        varFunction.statements.accept(this)

        varEnvironment = varEnvironment?.getEnclosing()

        return null
    }

    override fun visitModuleFunctionStmt(moduleFunction : Stmt.ModuleFunction) : Any?
    {
        val newEnv = Environment()
        newEnv.addEnclosing(varEnvironment)
        varEnvironment = newEnv

        moduleFunction.statements.accept(this)

        varEnvironment = varEnvironment?.getEnclosing()

        return null
    }

    // TO DO: write body for this function
    override fun visitModuleExpr(module : Expr.Module) : Any? {

        return null
    }

    // TO DO: check this function again
    override fun visitVarExpr(varExpr : Expr.Variable) : Any?
    {
        var env = varEnvironment
        while (env != null && !env.contains(varExpr.name)) {
            env = env.getEnclosing()
        }

        if (env != null)
            throw RuntimeException("Variable " + varExpr.name + " is already defined.")

        varExpr.assignment.accept(this)

        if (varExpr.assignment.right is Expr.Literal)
            varEnvironment?.put(varExpr.name.lexeme, varExpr.assignment.right!!) // maybe this could be cleaner

        return null
    }

    override fun visitBlockStmt(block : Stmt.Block) : Any?
    {
        val newEnv = Environment()
        newEnv.addEnclosing(varEnvironment)
        varEnvironment = newEnv

        for (stmt in block.statements) {
            stmt?.accept(this)
        }

        varEnvironment = varEnvironment?.getEnclosing()

        return null
    }

    override fun visitExpressionStmt(expression : Stmt.Expression) : Any?
    {
        expression.expr?.accept(this)

        return null
    }

}