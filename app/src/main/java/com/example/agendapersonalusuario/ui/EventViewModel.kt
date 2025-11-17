package com.example.agendapersonalusuario.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.agendapersonalusuario.data.repository.EventRepositoryProvider
import com.example.agendapersonalusuario.domain.model.Event
import java.time.LocalDate

class EventViewModel : ViewModel() {

    private val repo = EventRepositoryProvider.repo

    private val _events = MutableLiveData<List<Event>>(emptyList())
    val events: LiveData<List<Event>> = _events

    init {
        // carga inicial ordenada
        _events.value = repo.getAllSorted()
    }

    fun add(title: String, date: LocalDate?, description: String?) {
        val e = Event.create(title, date, description)
        repo.add(e)
        _events.value = repo.getAllSorted()
    }

    fun search(query: String) {
        _events.value = if (query.isBlank()) repo.getAllSorted()
        else repo.searchByText(query)
    }
}