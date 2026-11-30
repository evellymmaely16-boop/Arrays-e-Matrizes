import java.io.File

fun main() {
    print("Escreve uma frase sobre o teu dia: ")
    val frase = readln()

    val diario = File("diario.txt")
    diario.writeText(frase)

    if (diario.exists()) {
        println("\n=== Conteúdo de diario.txt ===")
        println(diario.readText())
    }
}
