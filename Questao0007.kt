import java.io.File

fun main() {
    val turmaA = File("turma_a.txt")
    val turmaB = File("turma_b.txt")
    val listaGeral = File("lista_geral.txt")

    turmaA.writeText("Lucas\nAna\nRafael\nBeatriz\n")
    turmaB.writeText("Gabriel\nMariana\nCaio\nFernanda\n")

    val alunos = mutableListOf<String>()

    if (turmaA.exists()) {
        alunos.addAll(turmaA.readLines().map { it.trim() }.filter { it.isNotEmpty() })
    }
    if (turmaB.exists()) {
        alunos.addAll(turmaB.readLines().map { it.trim() }.filter { it.isNotEmpty() })
    }

    val ordenados = alunos.sortedBy { it.lowercase() }
    listaGeral.writeText(ordenados.joinToString("\n") + if (ordenados.isNotEmpty()) "\n" else "")

    println("Lista geral ordenada gerada em lista_geral.txt:")
    ordenados.forEach { println(it) }
}
