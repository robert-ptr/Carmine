package carmine.compiler.helpers

import org.slf4j.LoggerFactory

import carmine.compiler.structures.Expr
import carmine.compiler.structures.Token

object CarmineLogger {
    private val log = LoggerFactory.getLogger(CarmineLogger::class.java)

    fun log(message : String , level : LogLevel)
    {
        when (level)
        {
            LogLevel.INFO -> log.info(message)
            LogLevel.WARN -> log.warn(message)
            LogLevel.ERROR -> log.error(message)
            LogLevel.DEBUG -> log.debug(message)
            LogLevel.TRACE -> log.trace(message)
        }
    }

    fun log(token : Token , message : String, level : LogLevel)
    {
        log("${token.line}  $message", level)
    }

    fun log(expr : Expr, message : String, level : LogLevel)
    {
        log("${expr.line}  $message", level)
    }
}
