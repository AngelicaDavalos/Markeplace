package mx.edu.utez.marketplace.data.model

data class Producto(
    val id: String = "",
    val titulo: String = "",
    val precio: Double = 0.0,
    val descripcion: String = "",
    val telefono: String = "",
    val imagenUrl: String = "",
    val latitud: Double = 0.0,
    val longitud: Double = 0.0
)