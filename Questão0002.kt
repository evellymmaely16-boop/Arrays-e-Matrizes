import java.io.File

fun main() {
    val eventos = arrayOf(
        "Sistema iniciado",
        "Usuário logado",
        "Backup concluído",
        "Sistema encerrado"
    )

    val logFile = File("sistema.log")
    for (evento in eventos) {
        logFile.appendText("$evento\n")
    }

    println("Eventos registados em ${logFile.absolutePath}")
}
