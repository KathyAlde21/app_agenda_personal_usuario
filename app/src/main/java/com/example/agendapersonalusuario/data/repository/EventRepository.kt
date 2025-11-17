package com.example.agendapersonalusuario.data.repository

import com.example.agendapersonalusuario.domain.model.Event
import java.time.LocalDate

interface EventRepository {
    fun add(event: Event)
    fun getAllSorted(): List<Event>
    fun searchByText(query: String): List<Event>
    fun filterByDateRange(from: LocalDate?, to: LocalDate?): List<Event>
    fun getById(id: String): Event?
}