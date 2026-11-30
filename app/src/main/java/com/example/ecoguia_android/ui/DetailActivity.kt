package com.example.ecoguia_android

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import com.example.ecoguia_android.data.RetrofitClient
import kotlinx.coroutines.launch

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Recogemos los datos que vienen desde MainActivity
        val id = intent.getLongExtra("ID", -1L)
        val nombre = intent.getStringExtra("NOMBRE") ?: ""
        val contenedor = intent.getStringExtra("CONTENEDOR") ?: ""
        val instrucciones = intent.getStringExtra("INSTRUCCIONES") ?: ""

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = nombre, fontSize = 28.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(text = "Contenedor: $contenedor", fontSize = 18.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(text = instrucciones, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(32.dp))

                        // Botón de Editar
                        Button(
                            onClick = {
                                val intentEditar = Intent(this@DetailActivity, FormActivity::class.java)
                                intentEditar.putExtra("ID_EDITAR", id)
                                intentEditar.putExtra("NOMBRE", nombre)
                                intentEditar.putExtra("CONTENEDOR", contenedor)
                                intentEditar.putExtra("INSTRUCCIONES", instrucciones)
                                startActivity(intentEditar)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Editar Residuo")
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Botón de Eliminar
                        Button(
                            onClick = {
                                lifecycleScope.launch {
                                    try {
                                        RetrofitClient.apiService.deleteResiduo(id)
                                        Toast.makeText(this@DetailActivity, "Residuo eliminado", Toast.LENGTH_SHORT).show()
                                        finish() // Vuelve a la lista
                                    } catch (e: Exception) {
                                        Toast.makeText(this@DetailActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                        ) {
                            Text("Eliminar Residuo")
                        }
                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { finish() }, // Esto cierra la pantalla y vuelve a la lista
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                        ) {
                            Text("Volver a la lista")
                        }
                    }
                }
            }
        }
    }
}