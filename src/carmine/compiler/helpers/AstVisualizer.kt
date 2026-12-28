package carmine.compiler.helpers

import carmine.compiler.structures.*

import java.util.ArrayList

class AstVisualizer : AstVisitor<Unit> {
    companion object {
        val environments = ArrayList<Environment>()
    }

    var mode = VisualizationMode.DEFAULT

    var tabSize = 0
    var nodeId = 0
    var builder = StringBuilder()

    fun printEnvironments(env : Environment) {
        environments.add(env)

        for (variableEnvironment in environments) {
            println("environment")
            val variables = variableEnvironment.getVariables()

            for ((key, value) in variables) {
                println("$key: $value")
            }
        }
    }

    fun visualizeAST(statements : List<Stmt?>, mode : VisualizationMode ) : String{

        this.mode = mode

        if (mode == VisualizationMode.DEFAULT)
            builder.append("digraph AST {\n")

        for (stmt in statements)
        {
            stmt?.accept(this)
        }

        if (mode == VisualizationMode.DEFAULT)
            builder.append("}\n")
        return builder.toString()
    }

    fun createNode(expr : Expr)
    {
        createNode(expr.toString())
    }

    fun createNode(expr : Token)
    {
        createNode(expr.toString())
    }

    fun createNode(expr : String)
    {
        if (mode == VisualizationMode.PRETTY_PRINT)
        {
            for (_ in 0 until tabSize)
                builder.append("\t")
            builder.append("└──$expr\n")
        }
        else
            builder.append("node ${nodeId++} [label= \"$expr\" ];\n")
    }

    fun createNode(obj : Any?)
    {
        if (mode == VisualizationMode.PRETTY_PRINT)
        {
            for (_ in 0 until tabSize)
                builder.append("\t")
            builder.append("└──$obj\n")
        }
        else
            builder.append("node ${nodeId++} [label= \"$obj\" ];\n")
    }

    fun createConnection(id1 : Int, id2 : Int)
    {
        if (mode == VisualizationMode.DEFAULT)
            builder.append("node$id1 -> node$id2;\n")
    }

    override fun visitLiteralExpr(expr : Expr.Literal) {
        createNode(expr.objVal)
    }

    override fun visitUnaryExpr(expr : Expr.Unary) {
        createNode(expr.op)
        tabSize++
        createConnection(nodeId - 1, nodeId)
        expr.right?.accept(this)

        tabSize--
    }

    override fun visitBinaryExpr(expr : Expr.Binary) {
        val initialId = nodeId
        createNode(expr.op)

        tabSize++
        createConnection(initialId, nodeId)

        expr.left?.accept(this)
        createConnection(initialId, nodeId)
        expr.right?.accept(this)
        tabSize--
    }

    override fun visitCallExpr(call : Expr.Call ) {
        val initialId = nodeId

        createNode(call.callee)

        tabSize++
        for (argument in call.arguments)
        {
            createConnection(initialId, nodeId)
            createNode(argument)
        }

        tabSize--
    }

    override fun visitGroupExpr(group : Expr.Group) {
        createNode("GROUP")
        tabSize++
        createConnection(nodeId - 1, nodeId)
        group.expr?.accept(this)
        tabSize--
    }

    override fun visitAssignmentExpr(assignment : Expr.Assignment) {
        createNode("ASSIGNMENT ${assignment.name}")
        createConnection(nodeId - 1, nodeId)
        if (assignment.right != null) {
            tabSize++
            assignment.right!!.accept(this) // TO DO:check this
            tabSize--
        }
    }

    override fun visitIdentifierExpr(identifier : Expr.Identifier) = createNode(identifier.name)

    override fun visitForStmt(forStmt : Stmt.For) { // TO DO
        val initialId = nodeId

        createNode("FOR")
        tabSize++
        createConnection(initialId, nodeId)
        forStmt.body.accept(this)

        tabSize--
    }

    override fun visitWhileStmt(whileStmt : Stmt.While) {
        val initialId = nodeId

        createNode("WHILE")
        tabSize++
        createConnection(initialId, nodeId)
        whileStmt.condition?.accept(this)
        createConnection(initialId, nodeId)
        whileStmt.body.accept(this)

        tabSize--
    }

    override fun visitIfStmt(ifStmt : Stmt.If) {
        val initialId = nodeId

        createNode("IF")
        tabSize++
        createConnection(initialId, nodeId)
        ifStmt.condition?.accept(this)

        createConnection(initialId, nodeId)
        ifStmt.thenStmt.accept(this)

        if (ifStmt.elseStmt != null) {
            createConnection(initialId, nodeId)
            ifStmt.elseStmt.accept(this)
        }

        tabSize--
    }

    override fun visitEnumStmt(enumStmt : Stmt.Enum) {
        val initialId = nodeId
        createNode("ENUM")

        tabSize++
        for (assignment in enumStmt.assignments)
        {
            createConnection(initialId, nodeId)
            assignment?.accept(this)
        }

        tabSize--
    }

    override fun visitConstFunctionStmt(varFunction : Stmt.VarFunction)
    {
        val initialId = nodeId
        createNode("CONST FUNC " + varFunction.name)

        tabSize++
        for (parameter in varFunction.parameters)
        {
            createConnection(initialId, nodeId)
            createNode(parameter)
        }

        for (returnValue in varFunction.returnValues)
        {
            createConnection(initialId, nodeId)
            createNode(returnValue)
        }

        tabSize++
        createConnection(initialId, nodeId)
        varFunction.statements.accept(this)

        tabSize -= 2
    }

    override fun visitModuleFunctionStmt(moduleFunction : Stmt.ModuleFunction)
    {
        val initialId = nodeId
        createNode("MODULE FUNC " + moduleFunction.name)

        tabSize++
        for (parameter in moduleFunction.parameters)
        {
            createConnection(initialId, nodeId)
            createNode(parameter)
        }


        for (returnValue in moduleFunction.returnValues)
        {
            createConnection(initialId, nodeId)
            createNode(returnValue)
        }

        tabSize++
        createConnection(initialId, nodeId)
        moduleFunction.statements.accept(this)

        tabSize -= 2
    }

    override fun visitModuleExpr(module : Expr.Module)
    {
        val initialId = nodeId

        createNode("MODULE ${module.name}")
        tabSize++
        createConnection(initialId, nodeId)
        module.assignment.accept(this)

        tabSize--
    }

    override fun visitVarExpr(varExpr : Expr.Variable) {
        val initialId = nodeId

        createNode("VAR ${varExpr.name}")
        tabSize++
        createConnection(initialId, nodeId)
        varExpr.assignment.accept(this)

        tabSize--
    }

    override fun visitBlockStmt(block : Stmt.Block)
    {
        val initialId = nodeId
        createNode("BLOCK")

        tabSize++
        for (stmt in block.statements)
        {
            createConnection(initialId, nodeId)
            stmt?.accept(this)
        }

        tabSize--
    }

    override fun visitExpressionStmt(expression : Stmt.Expression)
    {
        createNode("EXPRESSION")
        tabSize++
        createConnection(nodeId - 1, nodeId)
        expression.expr?.accept(this)
        tabSize--
    }
}
