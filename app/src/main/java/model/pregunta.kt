package com.example.kahoot12.model

data class pregunta(
    val texto: String,
    val opciones: List<String>,
    val respuestaCorrecta: Int
)