package com.example.ecoguia_android

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import com.example.ecoguia_android.data.RetrofitClient
import kotlinx.coroutines.launch

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val id = intent.getLongExtra("ID", -1L)
        val nombre = intent.getStringExtra("NOMBRE") ?: ""
        val contenedor = intent.getStringExtra("CONTENEDOR") ?: ""
        val instrucciones = intent.getStringExtra("INSTRUCCIONES") ?: ""

        val verdeOscuro = Color(0xFF153E2E)
        val verdePrincipal = Color(0xFF2F7052)
        val verdeSuave = Color(0xFFE5F5E9)
        val crema = Color(0xFFFBFCF8)

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = crema) {
                    Column(modifier = Modifier.fillMaxSize()) {


                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(verdeOscuro)
                                .padding(24.dp)
                        ) {
                            Column {
                                Text("Detalle del Residuo", color = Color.White, fontSize = 14.sp)
                                Text(nombre, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {


                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(2.dp)
                            ) {
                                Column(modifier = Modifier.padding(20.dp)) {
                                    Text("Contenedor", color = verdePrincipal, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    Text(contenedor, color = verdeOscuro, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))


                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(2.dp)
                            ) {
                                Column(modifier = Modifier.padding(20.dp)) {
                                    Text("Instrucciones", color = verdePrincipal, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    Text(instrucciones.ifEmpty { "Sin instrucciones" }, color = verdeOscuro, fontSize = 14.sp)
                                }
                            }

                            Spacer(modifier = Modifier.weight(1f))


                            Button(
                                onClick = {
                                    val intentEditar = Intent(this@DetailActivity, FormActivity::class.java)
                                    intentEditar.putExtra("ID_EDITAR", id)
                                    intentEditar.putExtra("NOMBRE", nombre)
                                    intentEditar.putExtra("CONTENEDOR", contenedor)
                                    intentEditar.putExtra("INSTRUCCIONES", instrucciones)
                                    startActivity(intentEditar)
                                },
                                modifier = Modifier.fillMaxWidth().height(52.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = verdePrincipal),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Editar Residuo", fontSize = 15.sp)
                            }

                            Spacer(modifier = Modifier.height(12.dp))


                            Button(
                                onClick = {
                                    lifecycleScope.launch {
                                        try {
                                            RetrofitClient.apiService.deleteResiduo(id)
                                            Toast.makeText(this@DetailActivity, "Residuo eliminado", Toast.LENGTH_SHORT).show()
                                            finish()
                                        } catch (e: Exception) {
                                            Toast.makeText(this@DetailActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                },
                                modifier = Modifier.fillMaxWidth().height(52.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB94942)),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Eliminar Residuo", fontSize = 15.sp)
                            }

                            Spacer(modifier = Modifier.height(12.dp))


                            TextButton(
                                onClick = { finish() },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Volver a la lista", color = verdePrincipal, fontSize = 14.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}