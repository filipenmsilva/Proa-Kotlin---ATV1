@file:Suppress("MISSING_DEPENDENCY_SUPERCLASS_IN_TYPE_ARGUMENT")

fun main(){

    var res: Double
    var n1: Double
    var n2: Double
    var n3: Double
    var tx = "sim"

    while (tx == "sim"|| tx == "Sim") {
        println("escolha uma equação: Area do quadrado - 1, Area do retangulo - 2, Area do losango - 3, Area do trapezio - 4, Area do paralelograma - 5, Area do triangulo - 6, Area do circulo - 7")

    val i: Int = readLine()!!.toInt()
    when (i) {
        1 -> {
            println("qual o tamanho do lado do quadrado? ")
            n1 = readLine()!!.toDouble()
            res = (n1 * n1)

            println("Sua area é de: $res")
        }

        2 -> {
            println("qual o tamanho da altura do retangulo?  ")
            n1 = readLine()!!.toDouble()
            println("qual o tamanho da base do retangulo? ")
            n2 = readLine()!!.toDouble()
            res = n1 * n2

            println("Sua area é de: $res\n")
        }

        3 -> {
            println("qual o tamanho da diagonal maior? ")
            n1 = readLine()!!.toDouble()
            println("qual o tamanho da diagonal menor? ")
            n2 = readLine()!!.toDouble()


            res = (n1 * n2) / 2

            println("Sua area é de: $res\n")
        }

        4 -> {
            println("qual o tamanho da base maior do trapezio? ")
            n1 = readLine()!!.toDouble()
            println("qual o tamanho da base menor do trapezio? ")
            n2 = readLine()!!.toDouble()
            println("qual o tamanho da altura do trapezio? ")
            n3 = readLine()!!.toDouble()

            res = ((n1 + n2) * n3) / 2

            println("Sua area é de: $res")
        }

        5 -> {
            println("qual o tamanho da base do oparalelograma? ")
            n1 = readLine()!!.toDouble()
            println("qual o tamanho da altura do oparalelograma? ")
            n2 = readLine()!!.toDouble()

            res = n1 * n2

            println("Sua area é de: $res")
        }

        6 -> {
            println("qual o tamanho da base do triangulo? ")
            n1 = readLine()!!.toDouble()
            println("qual o tamanho da altura do triangulo? ")
            n2 = readLine()!!.toDouble()

            res = (n1 * n2) / 2

            println("Sua area é de: $res")
        }

        7 -> {
            println("qual o tamanho do raio do circulo? ")
            n1 = readLine()!!.toDouble()
            res = 3.14 * (n1 * n1)

            println("Sua area é de: $res")

        }

        else -> {
            println("Opção inválida!")
        }
    }
        println("deseja continuar? (sim/nao)")
        tx = readLine()!!

    }

}