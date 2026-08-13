package com.example.fragmento_app

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.fragmento_app.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var idRegistro: String
    val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEnviar.setOnClickListener {
            val cantidad = binding.edtCantidad.text.toString().toInt()
            val precio = binding.edtPrecio.text.toString().toDouble()
            val producto = binding.edtNombre.text.toString().trim()

            val map = hashMapOf(
                "Nombre" to producto,
                "Cantidad" to cantidad,
                "Precio" to precio)

            db.collection("productos")
                .add(map)
                .addOnSuccessListener { documentReference ->
                    Log.d("Guardado Exitoso", "DocumentSnapshot added with ID: ${documentReference.id}")
                    idRegistro = documentReference.id

                    val paquete = Intent(this, DetalleActivity::class.java)
                    paquete.putExtra("Datos", idRegistro)
                    startActivity(paquete)
                    //Log.d("Guardado Exitoso", "DocumentSnapshot added with ID: ${documentReference.id}")
                }
                .addOnFailureListener { e ->
                    Log.w("Guarado Fallido", "Error adding document", e)
                }
        }
    }
}