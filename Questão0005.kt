import java.io.File

data class Funcionario(val nome: String, val salario: Double)

fun main() {
    val arquivo = File("funcionarios.txt")
    arquivo.writeText(
        """
        Ana; 3500.0
        Bruno; 2800.0
        Carla; 5200.0
        Diego; 4100.0
        """.trimIndent()
    )

    if (!arquivo.exists()) {
        println("Ficheiro funcionarios.txt não encontrado.")
        return
    }

    val funcionarios = mutableListOf<Funcionario>()
    arquivo.forEachLine { linha ->
        if (linha.isNotBlank()) {
            val partes = linha.split(";")
            if (partes.size >= 2) {
                val nome = partes[0].trim()
                val salario = partes[1].trim().toDouble()
                funcionarios.add(Funcionario(nome, salario))
            }
        }
    }

    if (funcionarios.isNotEmpty()) {
        val media = funcionarios.map { it.salario }.average()
        println("Média salarial: $media")
        println("Funcionários acima da média:")
        for (func in funcionarios) {
            if (func.salario > media) {
                println("- ${func.nome} (${func.salario})")
            }
        }
    }
}
