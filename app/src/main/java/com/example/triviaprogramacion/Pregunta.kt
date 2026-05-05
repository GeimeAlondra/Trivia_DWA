package com.example.triviaprogramacion

data class Pregunta (
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)