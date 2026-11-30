fun main() {
    val tarefas = arrayOf(
        "Configurar projeto no IntelliJ",
        "Testar exemplos do FoodExpress",
        "Resolver lista de Arrays",
        "Fazer commit no GitHub"
    )

    for ((indice, tarefa) in tarefas.withIndex()) {
        println("${indice + 1}. $tarefa")
    }
}
