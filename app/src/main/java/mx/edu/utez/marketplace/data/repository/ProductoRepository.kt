package mx.edu.utez.marketplace.data.repository

import android.net.Uri
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import mx.edu.utez.marketplace.data.model.Producto
import java.util.UUID

class ProductoRepository {
    private val db = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance()
    private val coleccion = db.collection("productos")

    suspend fun obtenerProductos(): List<Producto> {
        val snapshot = coleccion.get().await()
        return snapshot.toObjects(Producto::class.java)
    }

    suspend fun subirImagen(uri: Uri): String {
        val nombreArchivo = "${UUID.randomUUID()}.jpg"
        val referencia = storage.reference.child("imagenes_productos/$nombreArchivo")
        referencia.putFile(uri).await()
        return referencia.downloadUrl.await().toString()
    }

    suspend fun guardarProducto(producto: Producto) {
        val docRef = coleccion.document()
        val productoConId = producto.copy(id = docRef.id)
        docRef.set(productoConId).await()
    }
}