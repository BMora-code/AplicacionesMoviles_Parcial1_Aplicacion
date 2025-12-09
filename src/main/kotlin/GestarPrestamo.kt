import kotlinx.coroutines.*

object GestorPrestamos {

    fun inicializarCatalogo(): List<Libro> {
        return listOf(
            LibroFisico("Estructuras de Datos", "Goodrich", 12990.0, 7, esReferencia = false),
            LibroFisico("Diccionario Enciclopedico", "Varios", 15990.0, 0, esReferencia = true),
            LibroDigital("Programacion en Kotlin", "JetBrains", 9990.0, 10, drm = true),
            LibroDigital("Algoritmos Basicos", "Cormen", 11990.0, 10, drm = false)
        )
    }

    fun calcularDescuento(precio: Double, tipoUsuario: String): Double {
        return when (tipoUsuario.lowercase()) {
            "estudiante" -> precio * 0.10
            "docente" -> precio * 0.15
            else -> 0.0
        }
    }

    fun calcularMulta(diasRetraso: Int, precio: Double): Double {
        return if (diasRetraso > 0) diasRetraso * 500.0 else 0.0
    }

    suspend fun procesarPrestamo(libro: Libro, tipoUsuario: String): EstadoPrestamo {
        delay(2000) // Simula proceso asincrono
        return try {
            if (libro is LibroFisico && libro.esReferencia) {
                EstadoPrestamo.Error("No se puede prestar un libro de referencia.")
            } else if (libro.precioBase < 0 || libro.diasPrestamo < 0) {
                EstadoPrestamo.Error("Datos del libro invalidos.")
            } else {
                EstadoPrestamo.Devuelto
            }
        } catch (e: Exception) {
            EstadoPrestamo.Error("Error inesperado: ${e.message}")
        }
    }
}
