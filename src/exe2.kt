fun exeDois() {
    val familiaMap: MutableMap<String, String> = mutableMapOf(Pair("Pai",
        "Pedro"), Pair("Mãe", "Marcela"),
        Pair("Filho", "João"),
        Pair("Caçula", "Cadu"),
        Pair("Pet", "Paçoca"))

    familiaMap.forEach { (pai, nome) -> println("$pai: $nome") }
}