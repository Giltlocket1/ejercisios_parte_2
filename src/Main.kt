fun main() {
    println("--- Prueba When ---")
    diaSemana(1)
    evaluarCalificacion(10)
    semaforo("verde")
    verificarAcceso("admin")

    println("\n--- Prueba For ---")
    contar()
    println("-")
    repetirMensaje()
    println("-")
    imprimirNombres()
    println("-")
    mostrarIndices()
}

//Ejercisio 1 dia de la semana
fun diaSemana(dia: Int) {
    val resultado = when (dia) {
        1 -> "Lunes"
        2 -> "Martes"
        3 -> "Miércoles"
        else -> "Día inválido"
    }
    println("Entrada: $dia -> \"$resultado\"")
}

// Calificasion simple
fun evaluarCalificacion(nota: Int) {
    val mensaje = when (nota) {
        10 -> "Excelente"
        9 -> "Muy bien"
        8 -> "Bien"
        else -> "Reprobado"
    }
    println("Entrada: $nota -> \"$mensaje\"")
}

//semaforo
fun semaforo(color: String) {
    val instruccion = when (color.lowercase()) {
        "rojo" -> "Alto"
        "amarillo" -> "Precaución"
        "verde" -> "Avanza"
        else -> "Color inválido"
    }
    println("\"$color\" -> \"$instruccion\"")
}

//Tipo de usuario
fun verificarAcceso(rol: String) {
    val permiso = when (rol.lowercase()) {
        "admin" -> "Acceso total"
        "user" -> "Acceso limitado"
        "invitado" -> "Solo lectura"
        else -> "Rol desconocido"
    }
    println("\"$rol\" -> \"$permiso\"")
}

//contar del 1 al 5
fun contar() {
    for (i in 1..5) {
        println(i)
    }
}

//Repetir un mensaje
fun repetirMensaje() {
    for (i in 1..3) {
        println("Hola Kotlin")
    }
}

//Lista de nombres
fun imprimirNombres() {
    val nombres = arrayOf("Ana", "Luis", "Carlos")
    for (nombre in nombres) {
        println(nombre)
    }
}

//usar until
fun mostrarIndices() {
    val numeros = arrayOf(10, 20, 30)
    // numeros.size es 3, 'until' hará que el rango sea de 0 a 2
    for (i in 0 until numeros.size) {
        println("Índice $i")
    }
}