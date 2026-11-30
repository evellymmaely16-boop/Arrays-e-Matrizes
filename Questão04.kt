fun main() {
    val numeros = IntArray(20) { it + 1 } // [1, 2, 3, ..., 20]
    var somaIndicesPares = 0

    for (i in numeros.indices step 2) {
        somaIndicesPares += numeros[i]
    }

    println("Soma dos valores nos índices pares: $somaIndicesPares")
}
