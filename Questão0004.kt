import java.io.File

fun main() {
    val arquivoNumeros = File("numeros.txt")
    val arquivoPares = File("pares.txt")

    arquivoNumeros.writeText("")
    for (n in 1..50) {
        arquivoNumeros.appendText("$n\n")
    }

   
    if (arquivoNumeros.exists()) {
        arquivoPares.writeText("")
        arquivoNumeros.forEachLine { linha ->
            val numero = linha.trim().toIntOrNull()
            if (numero != null && numero % 2 == 0) {
                arquivoPares.appendText("$numero\n")
            }
        }
        println("Ficheiro pares.txt gerado com sucesso.")
    }
}
