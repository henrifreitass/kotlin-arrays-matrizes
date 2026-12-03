fun main() {
    val tarefas = arrayOf(
        "Estudar Kotlin",
        "Fazer exercícios",
        "Comprar pão",
        "Limpar casa"
    )

    for ((indice, tarefa) in tarefas.withIndex()) {
        println("${indice + 1} - $tarefa")
    }
}
