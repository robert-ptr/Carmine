package carmine.compiler.helpers

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.TestInfo
import java.io.File

abstract class GoldTestBase (val resourcePath : String){
    private object ResourceAnchor

    private lateinit var testName: String

    @BeforeEach
    fun captureTestName(info: TestInfo) {
        testName = info.testMethod.get().name
    }

    private fun loadResource(name: String): String {
        val path = "/$name.carm"
        val stream = ResourceAnchor::class.java.getResourceAsStream(path)
            ?: throw IllegalStateException("Test resource not found on classpath: $path")
        return stream.use { String(it.readBytes(), Charsets.UTF_8) }
    }

    private fun writeGold(name: String, actual: String) {
        val file = File(System.getProperty("gold.dir", "test/resources"), "$name.gold")

        if (!file.exists()) {
            file.parentFile.mkdirs()
            file.writeText(actual)
            println("Created gold file: ${file.path}")
            return
        }

        val expected = file.readText()
        val newFile = File(file.path + ".new")
        if (expected.replace("\r\n", "\n") == actual.replace("\r\n", "\n")) {
            newFile.delete()
            return
        }

        newFile.writeText(actual)
        val script = File("scripts/update-gold.sh").absoluteFile
        org.junit.jupiter.api.Assertions.assertEquals(
            expected.replace("\r\n", "\n"),
            actual.replace("\r\n", "\n"),
            "Output differs from gold file ${file.path}\n" +
                "New output saved to: file://${newFile.absolutePath}\n" +
                "To accept it, run: $script ${file.path}\n" +
                "(or accept all: $script)"
        )
    }

    protected abstract fun execute(fileContent: String) : String

    protected fun runTest() {
        val path = "$resourcePath/$testName"

        val fileContent = loadResource(path)

        val result = execute(fileContent)

        writeGold(path, result)
    }
}