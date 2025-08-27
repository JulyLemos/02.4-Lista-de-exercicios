fun cat(i: String, j: String): String = "${i}${j}"
fun main() {
        println(foo(10, 20, ::soma))
        println(bar("Ped", "ro", ::cat))
}
fun foo(i: Int, j: Int, op:(Int, Int) -> Int): Int {
        return  op(i,j)
}

fun bar(i: String, j: String, op: (String, String) -> String): String{
        return op(i,j)
}
