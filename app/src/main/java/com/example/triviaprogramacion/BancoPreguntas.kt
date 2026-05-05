package com.example.triviaprogramacion

object BancoPreguntas {

    fun obtenerPreguntas(): List<Pregunta> {
        val allQuestions = listOf(
            Pregunta(
                text = "¿Qué significa 'OOP' en programación?",
                options = listOf(
                    "Object Oriented Programming",
                    "Open Output Process",
                    "Ordered Object Protocol",
                    "Output Oriented Parsing"
                ),
                correctIndex = 0
            ),
            Pregunta(
                text = "¿Cuál de estos lenguajes es de tipado estático?",
                options = listOf("Python", "JavaScript", "Kotlin", "PHP"),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Qué estructura de datos sigue el principio LIFO?",
                options = listOf("Cola", "Lista", "Pila", "Árbol"),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Qué significa 'SQL'?",
                options = listOf(
                    "Structured Query Language",
                    "Simple Queue Logic",
                    "Sequential Query List",
                    "System Query Language"
                ),
                correctIndex = 0
            ),
            Pregunta(
                text = "¿Cuál es el valor de 2^8?",
                options = listOf("128", "256", "512", "64"),
                correctIndex = 1
            ),
            Pregunta(
                text = "¿Qué patrón de diseño separa la lógica de negocio de la interfaz?",
                options = listOf("Singleton", "Factory", "MVC", "Observer"),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Qué símbolo se usa para comentar una línea en Kotlin?",
                options = listOf("<!-- -->", "#", "//", "/* */"),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Qué es un 'bug' en programación?",
                options = listOf(
                    "Una función especial",
                    "Un error en el código",
                    "Un tipo de variable",
                    "Un framework de testing"
                ),
                correctIndex = 1
            ),
            Pregunta(
                text = "¿Cuál es la complejidad de búsqueda en un HashMap en caso promedio?",
                options = listOf("O(n)", "O(log n)", "O(1)", "O(n²)"),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Qué palabra clave se usa para heredar una clase en Kotlin?",
                options = listOf("extends", "implements", "inherits", ":"),
                correctIndex = 3
            )
        )
        return allQuestions.shuffled()
    }
}