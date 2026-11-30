import java.io.File

fun main() {
    val arquivoEstoque = File("estoque_galpao.txt")
    arquivoEstoque.writeText(
        """
        -1, 12, 8, 5
        4, -1, 0, 9
        10, 3, 7, 2
        """.trimIndent()
    )

    if (!arquivoEstoque.exists()) {
        println("Ficheiro estoque_galpao.txt não encontrado.")
        return
    }

    val linhas = arquivoEstoque.readLines().filter { it.isNotBlank() }
    val numLinhas = linhas.size
    val numColunas = linhas.first().split(",").size
    val grade = Array(numLinhas) { IntArray(numColunas) }

    for (i in 0 until numLinhas) {
        val valores = linhas[i].split(",")
        for (j in 0 until numColunas) {
            grade[i][j] = valores[j].trim().toInt()
        }
    }

    var rupturaEncontrada = false
    for (i in grade.indices) {
        for (j in grade[i].indices) {
            val valor = grade[i][j]
            if (valor == -1) {
                continue
            }
            if (valor == 0) {
                println("ALERTA CRÍTICO: Ruptura de estoque na linha $i, coluna $j!")
                rupturaEncontrada = true
                break
            }
        }
        if (rupturaEncontrada) {
            break
        }
    }
}
