import java.io.File

fun main() {
    val poema = File("poema.txt")
    poema.writeText(
        """
        Linha 1 do poema
        Linha 2 do poema
        Linha 3 do poema
        Linha 4 do poema
        Linha 5 do poema
        """.trimIndent()
    )

    if (poema.exists()) {
        val linhas = poema.readLines()
        val totalCaracteres = linhas.sumOf { it.length }
    

        println("Total de linhas: ${linhas.size}")
        println("Total de caracteres (sem quebras de linha): $totalCaracteres")
    } else {
        println("Erro: o ficheiro poema.txt não existe.")
    }
}
