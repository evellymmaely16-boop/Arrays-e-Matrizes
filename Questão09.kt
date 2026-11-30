fun main() {
    val matriz = arrayOf(
        intArrayOf(10, 0, 5),
        intArrayOf(0, 8, 2),
        intArrayOf(4, 0, 1)
    )
    var somaMaioresQueZero = 0

    for (i in matriz.indices) {
        for (j in matriz[i].indices) {
            val valor = matriz[i][j]
            if (valor == 0) {
                continue
            }
            if (valor > 0) {
                somaMaioresQueZero += valor
            }
        }
    }

    println("Soma dos valores maiores que zero: $somaMaioresQueZero")
}
