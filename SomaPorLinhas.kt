fun main() {
    val matriz = arrayOf(
        intArrayOf(1, 2, 3, 4),
        intArrayOf(5, 6, 7, 8),
        intArrayOf(9, 10, 11, 12)
    )

    for (linha in matriz) {
        var soma = 0

        for (numero in linha) {
            soma += numero
        }

        println("Soma: $soma")
    }
}
