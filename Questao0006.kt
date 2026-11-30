import java.io.File

fun main() {
    val arquivoSenhas = File("senhas.txt")
    val arquivoAprovadas = File("senhas_aprovadas.txt")

    arquivoSenhas.writeText(
        """
        123
        segura123
        abc
        kotlin2026
        qwerty
        superSenha!
        """.trimIndent()
    )

    if (!arquivoSenhas.exists()) {
        println("Ficheiro senhas.txt não encontrado.")
        return
    }

    arquivoAprovadas.writeText("")
    arquivoSenhas.forEachLine { senha ->
        val limpa = senha.trim()
        if (limpa.length < 6) {
            continue
        }
        arquivoAprovadas.appendText("$limpa\n")
    }

    println("Senhas válidas guardadas em senhas_aprovadas.txt.")
}
