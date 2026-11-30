fun main() {
    val notas = Array(3) { DoubleArray(2) }
    notas[0] = doubleArrayOf(8.0, 7.5)
    notas[1] = doubleArrayOf(5.5, 6.0)
    notas[2] = doubleArrayOf(9.0, 8.5)

    var somaMediasTurma = 0.0

    for (i in notas.indices) {
        val mediaAluno = (notas[i][0] + notas[i][1]) / 2.0
        somaMediasTurma += mediaAluno

        val status = if (mediaAluno >= 7.0) "Aprovado" else "Reprovado"
        println("Aluno ${i + 1} - Média: %.2f - Situação: $status".format(mediaAluno))
    }

    val mediaGeral = somaMediasTurma / notas.size
    println("\nMédia geral da turma: %.2f".format(mediaGeral))
}
