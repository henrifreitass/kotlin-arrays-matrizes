# 📊 Arrays e Matrizes em Kotlin

## 🧠 Conceitos Abordados

* **Arrays Unidimensionais:** Declaração com `arrayOf` e tipos primitivos otimizados (`IntArray`, `DoubleArray`), mutabilidade de elementos e acesso por índice.
* **Matrizes Bidimensionais:** Construção tabular como array de arrays (`Array<IntArray>`, `Array<DoubleArray>`).
* **Estruturas de Repetição e Controle:** Uso de `for`, `while`, `.withIndex()`, `step`, laços aninhados e instruções de desvio (`break` e `continue`).

---

## 📂 Estrutura do Repositório

Os códigos estão organizados por exercício, divididos entre manipulação de vetores e matrizes:

### Bloco I: Arrays Unidimensionais
| Arquivo | Exercício | Descrição |
| :--- | :--- | :--- |
| `InversaoVetor.kt` | **1. Inversão de Vetor** | Inverte os elementos de um `IntArray` de 6 posições usando `while`, trocando os extremos *in-place* (sem vetor auxiliar). |
| `BuscaInterrupcao.kt` | **2. Busca e Interrupção** | Percorre um array de `String` com códigos de transação e interrompe a busca imediatamente com `break` ao encontrar o alvo. |
| `MediaTemperaturas.kt` | **3. Média de Temperaturas** | Calcula a média semanal em um `DoubleArray` e exibe apenas os índices (dias) com temperaturas acima da média. |
| `FiltragemPares.kt` | **4. Filtragem de Pares com Step** | Soma os valores localizados exclusivamente nos índices pares de um array de 1 a 20 utilizando `step 2`. |
| `ListagemIndices.kt` | **5. Listagem com Índices** | Exibe tarefas numeradas a partir de 1 utilizando `.withIndex()` em um laço `for`. |

### Bloco II: Matrizes Bidimensionais
| Arquivo | Exercício | Descrição |
| :--- | :--- | :--- |
| `SomaPorLinhas.kt` | **6. Soma por Linhas** | Calcula e imprime a soma individual dos elementos de cada linha em uma matriz `3x4`. |
| `MatrizTransposta.kt` | **7. Matriz Transposta** | Converte uma matriz `2x3` em sua transposta `3x2` (linhas viram colunas) e exibe ambas no console. |
| `AnaliseDiagonais.kt` | **8. Análise de Diagonais** | Renderiza uma matriz quadrada `4x4` e calcula a soma exclusiva dos elementos da Diagonal Principal. |
| `IdentificacaoZeros.kt` | **9. Identificação de Zeros com Continue** | Percorre uma matriz `3x3` utilizando `continue` para ignorar valores iguais a zero e somar apenas os positivos. |
| `BoletimAlunos.kt` | **10. Boletim de Alunos** | Armazena 2 notas para 3 alunos (`Array(3) { DoubleArray(2) }`), calcula médias individuais, verifica aprovação (`>= 7.0`) e exibe a média geral da turma. |
