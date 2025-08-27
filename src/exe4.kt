fun <T, R> xpto(a: T, b: T, op: (T, T) -> R): R {
    return op(a, b)
}

fun main() {
    println(xpto(2, 3, ::soma))
    println(xpto("Jo", "ão", ::cat))
}