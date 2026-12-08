package mx.edu.utez.marketplace.ui.viewModel

import android.net.Uri
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mx.edu.utez.marketplace.data.model.Producto
import mx.edu.utez.marketplace.data.repository.ProductoRepository

class ProductoViewModel : ViewModel() {
    private val repository = ProductoRepository()

    var productos by mutableStateOf(listOf<Producto>())
        private set

    var titulo by mutableStateOf("")
    var precio by mutableStateOf("")
    var descripcion by mutableStateOf("")
    var telefono by mutableStateOf("")
    var imagenUri by mutableStateOf<Uri?>(null)
    var latitud by mutableStateOf(0.0)
    var longitud by mutableStateOf(0.0)

    var cargando by mutableStateOf(false)
    var mensaje by mutableStateOf("")
    var snackIsShown by mutableStateOf(false)

    init {
        cargarProductos()
    }

    fun cargarProductos() {
        viewModelScope.launch {
            try {
                productos = repository.obtenerProductos()
            } catch (e: Exception) {
                Log.e("FIREBASE", "Error al cargar: ${e.message}")
                mensaje = "Error al obtener productos"
                snackIsShown = true
            }
        }
    }

    fun actualizarUbicacion(lat: Double, lng: Double) {
        latitud = lat
        longitud = lng
    }

    fun publicarProducto(onExito: () -> Unit) {
        val precioDouble = precio.toDoubleOrNull() ?: 0.0
        if (titulo.isBlank() || precioDouble <= 0.0 || imagenUri == null || latitud == 0.0) {
            mensaje = "Completa los datos, selecciona una foto y obtén tu ubicación"
            snackIsShown = true
            return
        }

        viewModelScope.launch {
            cargando = true
            try {
                val urlDescarga = repository.subirImagen(imagenUri!!)
                val nuevoProducto = Producto(
                    titulo = titulo,
                    precio = precioDouble,
                    descripcion = descripcion,
                    telefono = telefono,
                    imagenUrl = urlDescarga,
                    latitud = latitud,
                    longitud = longitud
                )
                repository.guardarProducto(nuevoProducto)
                limpiarFormulario()
                cargarProductos()
                onExito()
            } catch (e: Exception) {
                Log.e("FIREBASE", "Error al guardar: ${e.message}")
                mensaje = "No se pudo publicar el producto"
                snackIsShown = true
            } finally {
                cargando = false
            }
        }
    }

    private fun limpiarFormulario() {
        titulo = ""
        precio = ""
        descripcion = ""
        telefono = ""
        imagenUri = null
        latitud = 0.0
        longitud = 0.0
    }
}