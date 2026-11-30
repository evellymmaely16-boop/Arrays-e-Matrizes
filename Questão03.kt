fun main() {
    val temperaturas = doubleArrayOf(28.5, 31.0, 29.2, 33.4, 30.1, 27.8, 32.0)
    var soma = 0.0

    for (temp in temperaturas) {
        soma += temp
    }

    val media = soma / temperaturas.size
    println("Média semanal: %.2f°C".format(media))
    println("Dias (índices) acima da média:")

    for (i in temperaturas.indices) {
        if (temperaturas[i] > media) {
            println("Dia $i: ${temperaturas[i]}°C")
        }
    }
}
