open class Libro(
    val titulo: String,
    val autor: String,
    val precioBase: Double,
    val diasPrestamo: Int
) {
    open fun descripcion(): String = "$titulo - $autor"
    open fun costoFinal(): Double = precioBase
}

class LibroFisico(
    titulo: String,
    autor: String,
    precioBase: Double,
    diasPrestamo: Int,
    val esReferencia: Boolean
) : Libro(titulo, autor, precioBase, diasPrestamo) {
    override fun descripcion(): String {
        return if (esReferencia) "$titulo (Fisico - Referencia: NO SE PRESTA)"
        else "$titulo (Fisico)"
    }
}

class LibroDigital(
    titulo: String,
    autor: String,
    precioBase: Double,
    diasPrestamo: Int,
    val drm: Boolean
) : Libro(titulo, autor, precioBase, diasPrestamo) {
    override fun descripcion(): String {
        return if (drm) "$titulo (Digital - DRM)" else "$titulo (Digital)"
    }
}
