package com.example.ecoguia_android.data

import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*

interface ApiService {
    @GET("api/residuos")
    suspend fun getResiduos(): List<Residuo>

    @POST("api/residuos")
    suspend fun createResiduo(@Body residuo: Residuo): Response<Residuo>

    @DELETE("api/residuos/{id}")
    suspend fun deleteResiduo(@Path("id") id: Long): Response<Unit>

    @PUT("api/residuos/{id}")
    suspend fun updateResiduo(@Path("id") id: Long, @Body residuo: Residuo): Response<Residuo>
}

object RetrofitClient {
    private const val BASE_URL = "http://192.168.103.131:8080/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}