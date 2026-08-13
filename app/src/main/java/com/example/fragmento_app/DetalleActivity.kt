package com.example.fragmento_app

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.fragmento_app.databinding.ActivityDetalleBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import java.util.Locale

class DetalleActivity : AppCompatActivity() {

    val db = Firebase.firestore

    private lateinit var binding: ActivityDetalleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val recibeID = intent.getStringExtra("Datos")

        if (recibeID != null) {
            db.collection("productos")
                .document(recibeID)
                .get()
                .addOnSuccessListener { document ->
                    if (document.exists()) {
                        val nombre = document.getString("Nombre")
                        val precio = document.getDouble("Precio") ?: 0.0
                        val cantidad = document.getLong("Cantidad") ?: 0L
                        val total = precio * cantidad

                        binding.tvProducto.text = "Producto:$nombre"
                        binding.tvCantidad.text = "Cantidad:$cantidad"
                        binding.tvPrecio.text = "Precio:${formatLempiras(precio)}"
                        binding.tvTotal.text = "Total:${formatLempiras(total)}"
                    } else {
                        Log.d("ErrorRecepcion", "El Producto no existe")
                    }
                }
                .addOnFailureListener { exception ->
                    Log.d("ErrorRecepcion", "Error al obtener el Producto: ", exception)
                }
        }

        binding.btnNuevaCompra.setOnClickListener {
            finish()
        }
    }

    private fun formatLempiras(value: Double): String {
        return "L " + String.format(Locale.US, "%,.2f", value)
    }
}