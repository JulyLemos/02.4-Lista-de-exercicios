fun exeUm() {
    val listaCursos: MutableList<String> = mutableListOf(
        "Sistemas para Dispositivos Móveis",
        "Análise e Desenvolvimento de Sistemas"
    )
    listaCursos.add("Técnico em Informática para Internet")
    listaCursos.add("Manutenção de Aeronaves")
    listaCursos.add("Técnico em Células")
    listaCursos.add("Processos Gerenciais")

    println("Cursos:\n")
    val cursosSistemas = listaCursos.filter { it.contains("Sistema") }.forEachIndexed<String> { num, curso
        ->     println("$num - $curso")}

}