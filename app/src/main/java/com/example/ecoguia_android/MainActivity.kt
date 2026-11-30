package com.example.ecoguia_android

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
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
            val adapter = object : BaseAdapter() {
                override fun getCount() = lista.size
                override fun getItem(position: Int) = lista[position]
                override fun getItemId(position: Int) = lista[position].id ?: 0L

                override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
                    val view = layoutInflater.inflate(R.layout.item_residuo, parent, false)
                    val residuo = lista[position]

                    view.findViewById<TextView>(R.id.tvNombre).text = residuo.nombre
                    view.findViewById<TextView>(R.id.tvContenedor).text = residuo.contenedorColor


                    val colorView = view.findViewById<View>(R.id.colorIndicator)
                    val color = when {
                        residuo.contenedorColor.contains("amarillo", true) -> R.color.eco_yellow
                        residuo.contenedorColor.contains("azul", true) -> R.color.eco_blue
                        residuo.contenedorColor.contains("verde", true) -> R.color.eco_green_light
                        residuo.contenedorColor.contains("marrón", true) -> R.color.eco_brown
                        else -> R.color.eco_danger
                    }
                    colorView.setBackgroundColor(getColor(color))

                    return view
                }
            }

            listaView.adapter = adapter


            listaView.setOnItemClickListener { _, _, position, _ ->
                val residuoSeleccionado = lista[position]
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("ID", residuoSeleccionado.id ?: -1L)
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