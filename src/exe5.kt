//funções de alta ordem
fun processaInteiro(i: Int, f: (Int) -> Int): Int {
    return f(i)
}

fun processaInteiros(i: Int, j:Int, f: (Int, Int) -> Int): Int{
    return f(i, j)
}

//funções normais
fun soma(i: Int, j: Int): Int{
    return i+j
    //retirei a função soma dos outros arquivos, pois
    //estava com erros sendo mostrados
}

fun multiplica(i: Int, j: Int): Int{
    return i * j
}

fun raizQuadrada(numero: Int):Int {
    for (n in 1..numero) {
        if (n * n == numero)
            return n
    }
    return -1
}

fun main() {
    println(processaInteiros(5, 10, ::soma))
    println(processaInteiros(5, 10, ::multiplica))
    println(processaInteiro(4, ::raizQuadrada))

    repeat(10) {
        print("*-")
    }

    println("\n")
    println(processaInteiros(9,8) {a, b -> a + b})
    println(processaInteiros(25, 4) {a, b -> a * b})
    println(processaInteiro(16) { a ->
        var resultado = -1
        for (n in 1..a) {
            if (n * n == a) {
                resultado = n
                break
            }
        }
        resultado
    })
}
