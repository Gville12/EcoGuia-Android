package com.example.ecoguia_android

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.ecoguia_android.FormActivity
import com.example.ecoguia_android.ui.ResiduoViewModel

class MainActivity : AppCompatActivity() {
    private val viewModel: ResiduoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listaView = findViewById<ListView>(R.id.listaResiduos)
        val btnAnadir = findViewById<Button>(R.id.btnAnadir)

        viewModel.listaResiduos.observe(this) { lista ->
            Log.d("EcoGuiaDebug", "Lista recibida: ${lista.size} elementos")
            val textos = lista.map { "${it.nombre} - Contenedor: ${it.contenedorColor}" }
            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, textos)
            listaView.adapter = adapter

            listaView.setOnItemClickListener { _, _, position, _ ->
                val residuoSeleccionado = lista[position]
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("ID", residuoSeleccionado.id)
                intent.putExtra("NOMBRE", residuoSeleccionado.nombre)
                intent.putExtra("CONTENEDOR", residuoSeleccionado.contenedorColor)
                intent.putExtra("INSTRUCCIONES", residuoSeleccionado.instrucciones)
                startActivity(intent)
            }
        }


        viewModel.error.observe(this) { mensajeError ->
            Log.e("EcoGuiaError", "ERROR: $mensajeError") //
            Toast.makeText(this, mensajeError, Toast.LENGTH_LONG).show()
        }

        viewModel.cargarResiduos()

        btnAnadir.setOnClickListener {

            Toast.makeText(this, "Botón Añadir", Toast.LENGTH_SHORT).show()
        }

        btnAnadir.setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.cargarResiduos()
    }


}