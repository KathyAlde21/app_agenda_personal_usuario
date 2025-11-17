package com.example.agendapersonalusuario.common

import java.time.LocalDate
import java.time.format.DateTimeFormatter

// Null Safety + let
fun String?.isMeaningful(): Boolean = this?.isNotBlank() == true

fun LocalDate?.formatOrDash(): String =
    this?.let { it.format(DateTimeFormatter.ISO_LOCAL_DATE) } ?: "—"