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
            ),

            // --- Preguntas nuevas ---
            Pregunta(
                text = "¿Qué significa 'API'?",
                options = listOf(
                    "Application Programming Interface",
                    "Automated Process Integration",
                    "Applied Protocol Interface",
                    "Advanced Programming Input"
                ),
                correctIndex = 0
            ),
            Pregunta(
                text = "¿Cuál es la estructura de datos que sigue el principio FIFO?",
                options = listOf("Pila", "Árbol", "Cola", "Grafo"),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Qué es la recursividad?",
                options = listOf(
                    "Un bucle infinito",
                    "Una función que se llama a sí misma",
                    "Un tipo de herencia",
                    "Un patrón de diseño"
                ),
                correctIndex = 1
            ),
            Pregunta(
                text = "¿Qué significa 'HTTP'?",
                options = listOf(
                    "HyperText Transfer Protocol",
                    "High Traffic Transfer Process",
                    "HyperText Transmission Port",
                    "Hosted Text Transfer Protocol"
                ),
                correctIndex = 0
            ),
            Pregunta(
                text = "¿Cuál de estos NO es un tipo de dato primitivo en Kotlin?",
                options = listOf("Int", "Boolean", "String", "Float"),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Qué operador se usa para el operador 'no igual' en Kotlin?",
                options = listOf("!=", "<>", "=/=", "not=="),
                correctIndex = 0
            ),
            Pregunta(
                text = "¿Qué es Git?",
                options = listOf(
                    "Un lenguaje de programación",
                    "Un sistema de control de versiones",
                    "Un framework de Android",
                    "Una base de datos"
                ),
                correctIndex = 1
            ),
            Pregunta(
                text = "¿Qué significa 'IDE'?",
                options = listOf(
                    "Integrated Development Environment",
                    "Internal Data Executor",
                    "Interface Design Engine",
                    "Incremental Debugging Environment"
                ),
                correctIndex = 0
            ),
            Pregunta(
                text = "En Android, ¿qué archivo define los permisos de la aplicación?",
                options = listOf(
                    "build.gradle",
                    "MainActivity.kt",
                    "AndroidManifest.xml",
                    "strings.xml"
                ),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Cuál es la palabra clave para declarar una constante en Kotlin?",
                options = listOf("var", "let", "const", "val"),
                correctIndex = 3
            ),
            Pregunta(
                text = "¿Qué es un algoritmo?",
                options = listOf(
                    "Un tipo de variable",
                    "Un lenguaje de programación",
                    "Un conjunto de pasos para resolver un problema",
                    "Una librería de funciones"
                ),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Qué patrón garantiza que una clase tenga solo una instancia?",
                options = listOf("Factory", "Observer", "Singleton", "Decorator"),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Cuál es la extensión de un archivo Kotlin?",
                options = listOf(".java", ".kt", ".kts", ".kotlin"),
                correctIndex = 1
            ),
            Pregunta(
                text = "¿Qué es la herencia en POO?",
                options = listOf(
                    "Copiar el código de otra clase",
                    "Una clase que adquiere propiedades de otra",
                    "Un método que se repite",
                    "Una variable compartida entre clases"
                ),
                correctIndex = 1
            ),
            Pregunta(
                text = "¿Qué función tiene el operador '?.' en Kotlin?",
                options = listOf(
                    "Comparar dos valores",
                    "Asignar un valor nulo",
                    "Llamar a un método solo si el objeto no es nulo",
                    "Convertir tipos de datos"
                ),
                correctIndex = 2
            ),
            Pregunta(
                text = "¿Qué significa 'RAM'?",
                options = listOf(
                    "Read Access Memory",
                    "Random Access Memory",
                    "Rapid Application Memory",
                    "Runtime Application Module"
                ),
                correctIndex = 1
            ),
            Pregunta(
                text = "¿Cuál es la complejidad temporal del ordenamiento burbuja en el peor caso?",
                options = listOf("O(n)", "O(log n)", "O(n log n)", "O(n²)"),
                correctIndex = 3
            ),
            Pregunta(
                text = "¿Qué es el polimorfismo en POO?",
                options = listOf(
                    "Una clase con múltiples constructores",
                    "La capacidad de un objeto de tomar múltiples formas",
                    "Heredar de varias clases a la vez",
                    "Ocultar los atributos de una clase"
                ),
                correctIndex = 1
            ),
            Pregunta(
                text = "¿Qué componente de Android gestiona la navegación entre pantallas?",
                options = listOf("ViewModel", "Intent", "LiveData", "Repository"),
                correctIndex = 1
            ),
            Pregunta(
                text = "¿Qué es JSON?",
                options = listOf(
                    "Un lenguaje de programación",
                    "Un sistema de base de datos",
                    "Un formato ligero de intercambio de datos",
                    "Un protocolo de red"
                ),
                correctIndex = 2
            )
        )

        // Mezcla todas las preguntas y toma 10 aleatorias para cada partida
        return allQuestions.shuffled().take(10)
    }
}