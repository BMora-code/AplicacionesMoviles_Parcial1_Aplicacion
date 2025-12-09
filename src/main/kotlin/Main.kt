import kotlinx.coroutines.*

fun main() = runBlocking {
    println("=== SISTEMA BOOKSMART ===\n")

    val catalogo = GestorPrestamos.inicializarCatalogo()

    println("Catalogo disponible:")
    catalogo.forEachIndexed { index, libro ->
        println(" ${index + 1}. ${libro.descripcion()} - $${"%,.0f".format(libro.precioBase)}")
    }

    print("\nSeleccione libros para prestamo (numeros separados por coma): ")
    val seleccion = readLine()?.split(",")?.mapNotNull { it.trim().toIntOrNull() } ?: emptyList()

    print("Tipo de usuario (estudiante/docente/externo): ")
    val tipoUsuario = readLine()?.trim()?.lowercase() ?: "externo"

    println("\nValidando solicitud...")
    delay(1000)

    val librosPrestables = mutableListOf<Libro>()
    var subtotal = 0.0

    seleccion.forEach { i ->
        if (i in 1..catalogo.size) {
            val libro = catalogo[i - 1]
            if (libro is LibroFisico && libro.esReferencia) {
                println("- Libro #$i (Referencia) no fue seleccionado, no se puede prestar. OK")
            } else {
                librosPrestables.add(libro)
            }
        }
    }

    val tieneDRM = librosPrestables.any { it is LibroDigital && it.drm }
    if (tieneDRM) println("- Verificacion DRM para libros digitales seleccionados... OK")

    println("\nProcesando prestamo...")
    delay(1500)
    println("Estado: En Prestamo\n")

    println("=== RESUMEN DEL PRESTAMO ===")
    librosPrestables.forEach { libro ->
        println("- ${libro.titulo} (${if (libro is LibroFisico) "Fisico" else "Digital"}): $${"%,.0f".format(libro.precioBase)}")
        subtotal += libro.precioBase
    }

    val descuento = GestorPrestamos.calcularDescuento(subtotal, tipoUsuario)
    val multa = GestorPrestamos.calcularMulta(0, subtotal)
    val total = subtotal - descuento + multa

    println("\nSubtotal: $${"%,.0f".format(subtotal)}")
    println("Descuento ${tipoUsuario.replaceFirstChar { it.uppercase() }}: (-$${"%,.0f".format(descuento)})")
    println("Multa por retraso: $${"%,.0f".format(multa)} (sin retraso)")
    println("TOTAL: $${"%,.0f".format(total)}")

    println("\nEstado final: En Prestamo")
    println("Tiempo estimado para retiro o activacion digital: 3 s")
}
