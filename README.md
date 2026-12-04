# EcoGuía - Aplicación Android (PGL)

Este repositorio contiene la aplicación móvil del proyecto interdisciplinar **EcoGuía**, desarrollada en **Android Studio** con **Kotlin**. La aplicación consume la API REST del backend de EcoGuía para gestionar el reciclaje de residuos.

##  Enlace al Backend (API REST)
Esta aplicación está conectada a la base de datos a través del backend desarrollado en Spring Boot:
 **[Repositorio del Backend - EcoGuía API](https://github.com/Gville12/EcoGuia-backend)**

##  Tecnologías y Arquitectura
* **Lenguaje:** Kotlin
* **Entorno:** Android Studio
* **Patrón de Arquitectura:** MVVM (Model-View-ViewModel)
* **Peticiones HTTP:** Retrofit + Gson
* **Corrutinas:** Kotlin Coroutines para peticiones asíncronas
* **Interfaz Gráfica:** XML Views (MainActivity y FormActivity) + Jetpack Compose (DetailActivity)

## Funcionalidades (CRUD Completo)
La aplicación implementa un CRUD completo conectado al backend:
1. **Listar (Read):** Muestra la lista de residuos obtenidos desde `GET /api/residuos`.
2. **Crear (Create):** Formulario para añadir un residuo con un Spinner de colores para el contenedor. Envía `POST /api/residuos`.
3. **Editar (Update):** Permite modificar un residuo existente desde la pantalla de detalle. Envía `PUT /api/residuos/{id}`.
4. **Borrar (Delete):** Elimina un residuo desde la pantalla de detalle en Compose. Envía `DELETE /api/residuos/{id}`.

##  Configuración del Proyecto
Para que la app funcione correctamente en el emulador, debes asegurarte de que el backend está encendido y que la IP de conexión es la correcta:

1. En el archivo `data/ApiService.kt`, la URL base está configurada para conectar con el emulador:
   ```kotlin
   private const val BASE_URL = "http://10.0.2.2:8080/"
   ```
   
   (Nota: 10.0.2.2 es la IP especial que usa el emulador de Android para referirse a localhost de tu ordenador, sino, lo puedes saber con ipconfig)