import java.io.File

data class JogadorPontuacao(val jogador: String, val pontos: Int)

fun main() {
    val arquivoRanking = File("ranking.txt")
    arquivoRanking.writeText(
        """
        Jogador1; 1500
        Jogador2; 2300
        Jogador3; 1850
        Jogador4; 1200
        Jogador5; 2900
        """.trimIndent()
    )

    val ranking = mutableListOf<JogadorPontuacao>()
    if (arquivoRanking.exists()) {
        arquivoRanking.forEachLine { linha ->
            if (linha.isNotBlank()) {
                val partes = linha.split(";")
                if (partes.size >= 2) {
                    val nome = partes[0].trim()
                    val pontos = partes[1].trim().toInt()
                    ranking.add(JogadorPontuacao(nome, pontos))
                }
            }
        }
    }

    print("Nome do novo jogador: ")
    val novoNome = readln().trim()
    print("Pontuação de $novoNome: ")
    val novosPontos = readln().trim().toInt()

    ranking.add(JogadorPontuacao(novoNome, novosPontos))

    val top5 = ranking
        .sortedByDescending { it.pontos }
        .take(5)

    arquivoRanking.writeText("")
    for (entry in top5) {
        arquivoRanking.appendText("${entry.jogador}; ${entry.pontos}\n")
    }

    println("\n=== TOP 5 ATUALIZADO ===")
    top5.forEachIndexed { idx, entry ->
        println("${idx + 1}. ${entry.jogador} — ${entry.pontos} pts")
    }
}
