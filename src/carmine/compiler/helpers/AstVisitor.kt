package carmine.compiler.helpers

import carmine.compiler.structures.Expr
import carmine.compiler.structures.Stmt

interface AstVisitor<T> {
    fun visitLiteralExpr(expr : Expr.Literal ) : T
    fun visitUnaryExpr(expr : Expr.Unary) : T
    fun visitBinaryExpr(expr : Expr.Binary) : T
    fun visitCallExpr(call : Expr.Call) : T
    fun visitGroupExpr(group : Expr.Group) : T
    fun visitAssignmentExpr(assignment : Expr.Assignment ) : T
    fun visitModuleExpr(module : Expr.Module) : T
    fun visitVarExpr(varExpr : Expr.Variable) : T
    fun visitIdentifierExpr(identifier : Expr.Identifier) : T
    fun visitForStmt(forStmt : Stmt.For) : T
    fun visitWhileStmt(whileStmt : Stmt.While) : T
    fun visitIfStmt(ifStmt : Stmt.If) : T
    fun visitEnumStmt(enumStmt : Stmt.Enum) : T
    fun visitConstFunctionStmt(varFunction : Stmt.VarFunction) : T
    fun visitModuleFunctionStmt(moduleFunction : Stmt.ModuleFunction) : T
    fun visitBlockStmt(block : Stmt.Block) : T
    fun visitExpressionStmt(expression : Stmt.Expression) : T
}
