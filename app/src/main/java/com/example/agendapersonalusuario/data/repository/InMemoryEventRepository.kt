package com.example.agendapersonalusuario.data.repository

import com.example.agendapersonalusuario.domain.model.Event
import java.time.LocalDate
import java.util.concurrent.ConcurrentHashMap

class InMemoryEventRepository : EventRepository {

    private val list = mutableListOf<Event>()
    private val map = ConcurrentHashMap<String, Event>()

    override fun add(event: Event) {
        map[event.id] = event
        list.add(event)
    }

    override fun getAllSorted(): List<Event> =
        list.sortedWith(
            compareBy<Event> { it.date == null }   // los nulos al final
                .thenBy { it.date }                // fecha asc
                .thenBy { it.title.lowercase() }
        )

    override fun searchByText(query: String): List<Event> =
        list.asSequence()
            .filter { e ->
                val q = query.trim().lowercase()
                e.title.lowercase().contains(q) ||
                        (e.description?.lowercase()?.contains(q) == true)
            }
            .sortedBy { it.date ?: LocalDate.MAX }
            .toList()

    override fun filterByDateRange(from: LocalDate?, to: LocalDate?): List<Event> =
        list.filter { e ->
            val d = e.date
            when {
                d == null -> false
                from != null && d.isBefore(from) -> false
                to != null && d.isAfter(to) -> false
                else -> true
            }
        }.sortedBy { it.date }

    override fun getById(id: String): Event? = map[id]
}