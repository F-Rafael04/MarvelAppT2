package edu.iesam.marvelapp.core.domain

sealed class ErrorApp(message: String) : Exception(message) {
    object Internet : ErrorApp("Error de conexión a Internet")
    object Unknown : ErrorApp("Error desconocido")
}
