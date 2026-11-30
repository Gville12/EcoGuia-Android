package com.example.ecoguia_android

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.ecoguia_android.data.Residuo
import com.example.ecoguia_android.data.RetrofitClient
import kotlinx.coroutines.launch

class FormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val spinnerContenedor = findViewById<Spinner>(R.id.spinnerContenedor)
        val etInstrucciones = findViewById<EditText>(R.id.etInstrucciones)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnVolver = findViewById<Button>(R.id.btnVolver) // <-- NUEVO

        // 1. Configurar el Spinner con los colores de los contenedores
        val coloresContenedores = arrayOf(
            "Contenedor amarillo (Envases)",
            "Contenedor azul (Papel/Cartón)",
            "Contenedor verde (Vidrio)",
            "Contenedor marrón (Orgánico)",
            "Contenedor gris (Resto)",
            "Punto de recogida (Especiales)"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, coloresContenedores)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerContenedor.adapter = adapter

        // 2. Recogemos si venimos a editar
        val idEditar = intent.getLongExtra("ID_EDITAR", -1L)

        if (idEditar != -1L) {
            etNombre.setText(intent.getStringExtra("NOMBRE"))
            etInstrucciones.setText(intent.getStringExtra("INSTRUCCIONES"))
            val contenedorActual = intent.getStringExtra("CONTENEDOR")
            val posicion = coloresContenedores.indexOf(contenedorActual)
            if (posicion >= 0) {
                spinnerContenedor.setSelection(posicion)
            }
        }

        // 3. Lógica del botón Guardar
        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val contenedor = spinnerContenedor.selectedItem.toString()
            val instrucciones = etInstrucciones.text.toString()

            if (nombre.isEmpty()) {
                Toast.makeText(this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val residuo = Residuo(
                nombre = nombre,
                contenedorColor = contenedor,
                instrucciones = instrucciones
            )

            lifecycleScope.launch {
                try {
                    if (idEditar == -1L) {
                        RetrofitClient.apiService.createResiduo(residuo)
                        Toast.makeText(this@FormActivity, "¡Creado con éxito!", Toast.LENGTH_SHORT).show()
                    } else {
                        RetrofitClient.apiService.updateResiduo(idEditar, residuo)
                        Toast.makeText(this@FormActivity, "¡Actualizado!", Toast.LENGTH_SHORT).show()
                    }
                    finish() // Vuelve a la lista
                } catch (e: Exception) {
                    Toast.makeText(this@FormActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 4. Lógica del botón Volver (Cancelar)
        btnVolver.setOnClickListener {
            finish() // Cierra esta pantalla y vuelve a MainActivity
        }
    }
}