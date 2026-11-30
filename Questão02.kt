fun main() {
    val transacoes = arrayOf("TX1001", "TX1002", "TX1003", "TX1004", "TX1005")
    val codigoBuscado = "TX1003"
    var encontrado = false

    for (i in transacoes.indices) {
        if (transacoes[i] == codigoBuscado) {
            println("Código $codigoBuscado encontrado no índice: $i")
            encontrado = true
            break
        }
    }

    if (!encontrado) {
        println("Código $codigoBuscado não encontrado.")
    }
}
