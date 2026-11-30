import java.io.File
import java.util.Locale

fun main() {
    val nomes = arrayOf("Alice", "Bruno", "Camila", "Daniel")
    val notas = Array(4) { DoubleArray(3) }

    notas[0] = doubleArrayOf(8.0, 7.5, 9.0)
    notas[1] = doubleArrayOf(5.0, 6.0, 5.5)
    notas[2] = doubleArrayOf(9.5, 8.5, 9.0)
    notas[3] = doubleArrayOf(6.5, 7.0, 7.0)

    val boletim = File("boletim_final.txt")
    boletim.writeText("")

    for (i in nomes.indices) {
        val media = notas[i].average()
        val situacao = if (media >= 7.0) "Aprovado" else "Reprovado"
        val mediaFormatada = String.format(Locale.US, "%.1f", media)
        boletim.appendText("Aluno: ${nomes[i]} | Média: $mediaFormatada | Situação: $situacao\n")
    }

    println("Relatório gravado em boletim_final.txt:\n")
    println(boletim.readText())
}
