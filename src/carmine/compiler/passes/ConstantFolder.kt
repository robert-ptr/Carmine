package carmine.compiler.passes

import carmine.compiler.helpers.AstVisitor
import carmine.compiler.helpers.CarmineLogger
import carmine.compiler.helpers.LogLevel
import carmine.compiler.structures.*
import kotlin.math.pow

class ConstantFolder : AstVisitor<Any?>
{
    //var changeDetected = false
    var varEnvironment : Environment? = Environment()

    fun isTruthy(o : Any?): Boolean =
        when (o) {
            is Int -> o != 0
            is Number -> o != 0.0
            else -> false
        }

    override fun visitLiteralExpr(expr : Expr.Literal) : Any? = expr.objVal

    override fun visitIdentifierExpr(identifier : Expr.Identifier) : Any? {
        var varEnv = varEnvironment

        while (varEnv != null) {
            if (varEnv.contains(identifier.name))
                return (varEnv.get(identifier.name) as Expr.Literal).objVal

            varEnv = varEnv.getEnclosing()
        }

        return null
    }

    override fun visitUnaryExpr(expr : Expr.Unary) : Any?
    {
        val right = expr.right?.accept(this)

        val operator = expr.op

        if (right is Int)
        {
            CarmineLogger.log(expr, "Right is of type Integer", LogLevel.DEBUG)
            if (operator.type == TokenType.MINUS)
                return -right
            else
                CarmineLogger.log(expr, "Can't apply operator $operator to $right", LogLevel.ERROR)
        }
        else if (right is Number)
        {
            CarmineLogger.log(expr, "Right is of type Number", LogLevel.DEBUG)
            if (operator.type == TokenType.MINUS)
                return -right.toDouble()
            else
                CarmineLogger.log(expr, "Can't apply operator $operator to $right", LogLevel.ERROR)
        }
        else if (right is Boolean)
        {
            CarmineLogger.log(expr, "Right is of type Boolean", LogLevel.DEBUG)
            if (operator.type == TokenType.NOT)
                return !right
            else
                CarmineLogger.log(expr, "Can't apply operator $operator to $right", LogLevel.ERROR)
        }

        if (right != null) {
            CarmineLogger.log(expr, "Can't apply unary operator to non-const value.", LogLevel.ERROR)
            return null
        }
        CarmineLogger.log(expr, "Can't apply unary operator to non-const value.", LogLevel.WARN) // most likely an identifier

        return null
    }

    override fun visitBinaryExpr(expr : Expr.Binary) : Any?
    {
        val obj1 = expr.left?.accept(this)
        val obj2 = expr.right?.accept(this)

        if (obj1 == null)
        {
            if (obj2 != null)
            {
                expr.right = Expr.Literal(expr.line, obj2)
                return null
            }

            CarmineLogger.log(expr, "obj1 and obj2 are null", LogLevel.DEBUG)
            CarmineLogger.log(expr, "Can't apply binary operator to non-const value.", LogLevel.WARN)
            return null
        }

        if (obj2 == null)
        {
            expr.left = Expr.Literal(expr.line, obj1) // obj1 is not null otherwise the function would have returned null

            CarmineLogger.log(expr, "Obj2 is null", LogLevel.DEBUG)
            CarmineLogger.log(expr, "Can't apply binary operator to non-const value.", LogLevel.WARN)
            return null
        }

        val operator = expr.op

        if (obj1 is Int && obj2 is Int)
        {
            CarmineLogger.log(expr, "obj1 and obj2 are of type Integer", LogLevel.DEBUG)

            return when (operator.type) {
                TokenType.PLUS -> obj1 + obj2
                TokenType.MINUS -> obj1 - obj2
                TokenType.MUL -> obj1 * obj2
                TokenType.DIV -> obj1 / obj2
                TokenType.MOD -> obj1 % obj2
                TokenType.EXP -> obj1.toDouble().pow(obj2)
                TokenType.EQUAL -> obj1 == obj2
                TokenType.NOTEQUAL -> obj1 != obj2
                TokenType.GREATER -> obj1 > obj2
                TokenType.LESS -> obj1 < obj2
                TokenType.GREATER_EQUAL -> obj1 >= obj2
                TokenType.LESS_EQUAL -> obj1 <= obj2
                else -> {
                    CarmineLogger.log(expr, "Unknown binary operator: $operator", LogLevel.ERROR)
                    null
                }
            }
        }
        else if (obj1 is Number && obj2 is Number) {
            CarmineLogger.log(expr, "obj1 and obj2 are of type Number", LogLevel.DEBUG)

            return when (operator.type) {
                TokenType.PLUS -> obj1.toDouble() + obj2.toDouble()
                TokenType.MINUS -> obj1.toDouble() - obj2.toDouble()
                TokenType.MUL -> obj1.toDouble() * obj2.toDouble()
                TokenType.DIV -> obj1.toDouble() / obj2.toDouble()
                TokenType.MOD -> obj1.toDouble() % obj2.toDouble()
                TokenType.EXP -> obj1.toDouble().pow(obj2.toDouble())
                TokenType.EQUAL -> obj1 == obj2
                TokenType.NOTEQUAL -> obj1 != obj2
                TokenType.GREATER -> obj1.toDouble() > obj2.toDouble()
                TokenType.LESS -> obj1.toDouble() < obj2.toDouble()
                TokenType.GREATER_EQUAL -> obj1.toDouble() >= obj2.toDouble()
                TokenType.LESS_EQUAL -> obj1.toDouble() <= obj2.toDouble()
                else -> {
                    CarmineLogger.log(expr, "Unknown binary operator: $operator", LogLevel.ERROR)
                    null
                }
            }
        }
        else if (obj1 is Boolean || obj2 is Boolean)
        {
            return when (operator.type)
            {
                TokenType.EQUAL -> obj1 == obj2
                TokenType.NOTEQUAL -> obj1 != obj2
                TokenType.OR -> isTruthy(obj1) || isTruthy(obj2)
                TokenType.AND -> isTruthy(obj1) && isTruthy(obj2)
                else -> {
                    CarmineLogger.log(expr, "Unknown binary operator: $operator", LogLevel.ERROR)
                    null
                }
            }
        }
//        else if (obj1 is Boolean || obj2 is Boolean)
//        {
//            switch (operator.getType()) {
//                case EQUAL:
//                    return isTruthy(obj1) == isTruthy(obj2);
//                case NOTEQUAL:
//                    return isTruthy(obj1) != isTruthy(obj2);
//                default:
//                    CarmineLogger.log(expr, "Unknown binary operator: " + operator, LogLevel.ERROR);
//                    return null;
//            }
//        }
        else if (obj1 is String && obj2 is String)
        {
            return when (operator.type)
            {
                TokenType.PLUS -> obj1 + obj2
                TokenType.EQUAL -> obj1 == obj2
                TokenType.NOTEQUAL -> obj1 != obj2
                else -> {
                    CarmineLogger.log(expr, "Operator can't be used on strings: $operator", LogLevel.ERROR)
                    null
                }

            }
        }
        else if (obj1 is String && obj2 is Double)
        {
            if (operator.type == TokenType.PLUS)
                return obj1 + obj2
            else
            {
                CarmineLogger.log(expr, "Operator can't be used on string and double: $operator", LogLevel.ERROR)
                return null
            }
        }
        else if (obj1 is Double && obj2 is String)
        {
            if (operator.type == TokenType.PLUS)
                return "" + obj1 + obj2
            else
            {
                CarmineLogger.log(expr, "Operator can't be used on string and double: $operator", LogLevel.ERROR)
                return null
            }
        }
        else
        {
            CarmineLogger.log(expr, "obj1 or obj2 are of wrong types", LogLevel.DEBUG)
            CarmineLogger.log(expr, "Can't apply binary operator to non-const value.", LogLevel.ERROR)
            return null
        }
    }

    // TO DO: write function body
    override fun visitCallExpr(call : Expr.Call) : Any?
    {
        return null
    }

    override fun visitGroupExpr(group : Expr.Group) : Any? = group.expr?.accept(this)

    override fun visitAssignmentExpr(assignment : Expr.Assignment) : Any?
    {
        val right = assignment.right?.accept(this)
        if (right != null)
            assignment.right = Expr.Literal(assignment.line, right)

        return right
    }

    override fun visitModuleExpr(module : Expr.Module) : Any?
    {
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
            throw RuntimeException("Variable ${varExpr.name} is already defined.")

        varExpr.assignment.accept(this)

        if (varExpr.assignment.right is Expr.Literal)
            varEnvironment?.put(varExpr.name.lexeme, varExpr.assignment.right!!) // maybe this could be done differently

        return null
    }

    override fun visitForStmt(forStmt : Stmt.For) : Any?
    {
        forStmt.minValue?.accept(this)
        forStmt.maxValue?.accept(this)
        forStmt.body.accept(this)

        return null
    }

    override fun visitWhileStmt(whileStmt : Stmt.While) : Any?
    {
        whileStmt.condition?.accept(this)
        whileStmt.body.accept(this)

        return null
    }

    override fun visitIfStmt(ifStmt : Stmt.If) : Any?
    {
        ifStmt.condition?.accept(this)
        ifStmt.thenStmt.accept(this)

        ifStmt.elseStmt?.accept(this)

        return null
    }

    // TO DO: check this function again
    override fun visitEnumStmt(enumStmt : Stmt.Enum) : Any?
    {
        val newEnv = Environment()
        newEnv.addEnclosing(varEnvironment)
        varEnvironment = newEnv

        for (expr in enumStmt.assignments) {
            expr?.accept(this)
            if (expr?.right is Expr.Literal)
                varEnvironment?.getVariables()?.put(expr.name.lexeme, expr.right!!) // maybe this could be done differently

        }

        varEnvironment = varEnvironment?.getEnclosing()
        return null
    }

    // TO DO: this function and the next have the same body, check if they can be merged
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
        val obj = expression.expr?.accept(this) // if expr is an arithmetic expression, evaluate it and save it
        if (obj is Int ||
                obj is Number ||
                obj is String)
            expression.expr = Expr.Literal(expression.expr!!.line,obj) // TO DO: check if '!!' can be removed

        return null
    }
}
