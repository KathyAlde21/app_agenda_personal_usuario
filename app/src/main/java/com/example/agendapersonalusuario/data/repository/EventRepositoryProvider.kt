package com.example.agendapersonalusuario.data.repository

object EventRepositoryProvider {
    val repo: InMemoryEventRepository by lazy { InMemoryEventRepository() }
}