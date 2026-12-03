fun main() {
    val notas = Array(3) { DoubleArray(2) }

    var somaGeral = 0.0

    for (i in notas.indices) {
        println("Aluno ${i + 1}")

        for (j in notas[i].indices) {
            print("Digite a nota ${j + 1}: ")
            notas[i][j] = readLine()!!.toDouble()
        }
    }

    for (i in notas.indices) {
        val media = (notas[i][0] + notas[i][1]) / 2

        somaGeral += media

        if (media >= 7.0) {
            println("Aluno ${i + 1}: Aprovado - Média: $media")
        } else {
            println("Aluno ${i + 1}: Reprovado - Média: $media")
        }
    }

    val mediaGeral = somaGeral / notas.size

    println("Média geral da turma: $mediaGeral")
}
