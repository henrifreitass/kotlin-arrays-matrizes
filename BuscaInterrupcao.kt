fun main() {
    val codigos = arrayOf("A101", "B202", "C303", "D404", "E505")
    val procurado = "C303"

    for (i in codigos.indices) {
        if (codigos[i] == procurado) {
            println("Código encontrado na posição ${i + 1}")
            break
        }
    }
}
