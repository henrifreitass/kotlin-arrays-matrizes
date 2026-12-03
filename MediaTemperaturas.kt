fun main() {
    val temperaturas = doubleArrayOf(28.0, 30.0, 27.0, 32.0, 29.0, 31.0, 26.0)

    var soma = 0.0

    for (temperatura in temperaturas) {
        soma += temperatura
    }

    val media = soma / temperaturas.size

    println("Média: $media")

    for (i in temperaturas.indices) {
        if (temperaturas[i] > media) {
            println("Dia ${i + 1}: ${temperaturas[i]}°C")
        }
    }
}
