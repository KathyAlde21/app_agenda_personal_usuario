package com.example.agendapersonalusuario.domain.model

import com.example.agendapersonalusuario.data.javainterop.JavaIdGenerator
import java.time.Instant
import java.time.LocalDate

data class Event(
    val id: String,
    val title: String,
    val date: LocalDate?,          // puede ser nula
    val description: String?,      // puede ser nula
    val createdAt: Instant         // para orden temporal estable
) {
    companion object {
        // Fábrica central: valida, crea ID (Java) y fecha de creación
        fun create(
            title: String,
            date: LocalDate?,
            description: String?
        ): Event {
            require(title.isNotBlank()) { "El título no puede estar vacío" }
            val id = JavaIdGenerator.newId() // interop Java->Kotlin
            return Event(
                id = id,
                title = title.trim(),
                date = date,
                description = description?.takeIf { it.isNotBlank() },
                createdAt = Instant.now()
            )
        }
    }
}