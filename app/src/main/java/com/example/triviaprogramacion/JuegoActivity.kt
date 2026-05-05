package com.example.triviaprogramacion

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java

class JuegoActivity : AppCompatActivity() {

    private lateinit var listaPreguntas: List<Pregunta>
    private var indicePreguntaActual = 0
    private var puntajeActual        = 0
    private lateinit var nombreJugador: String

    private lateinit var textoPregunta: TextView
    private lateinit var textoProgreso: TextView
    private lateinit var textoPuntaje: TextView
    private lateinit var barraProgreso: ProgressBar
    private lateinit var botonesOpciones: List<Button>

    override fun onCreate(estadoGuardado: Bundle?) {
        super.onCreate(estadoGuardado)
        setContentView(R.layout.activity_juego)

        nombreJugador   = intent.getStringExtra("NOMBRE_JUGADOR") ?: "Jugador"
        listaPreguntas  = BancoPreguntas.obtenerPreguntas()

        textoPregunta  = findViewById(R.id.textoPregunta)
        textoProgreso  = findViewById(R.id.textoProgreso)
        textoPuntaje   = findViewById(R.id.textoPuntaje)
        barraProgreso  = findViewById(R.id.barraProgreso)

        botonesOpciones = listOf(
            findViewById(R.id.botonOpcion1),
            findViewById(R.id.botonOpcion2),
            findViewById(R.id.botonOpcion3),
            findViewById(R.id.botonOpcion4)
        )

        botonesOpciones.forEachIndexed { indice, boton ->
            boton.setOnClickListener { seleccionarRespuesta(indice) }
        }

        cargarPregunta()
    }

    private fun cargarPregunta() {
        if (indicePreguntaActual >= listaPreguntas.size) {
            terminarJuego()
            return
        }

        val preguntaActual = listaPreguntas[indicePreguntaActual]
        textoPregunta.text = preguntaActual.text
        textoProgreso.text = "Pregunta ${indicePreguntaActual + 1} / ${listaPreguntas.size}"
        textoPuntaje.text  = "Puntos: $puntajeActual"
        barraProgreso.progress = ((indicePreguntaActual.toFloat() / listaPreguntas.size) * 100).toInt()

        botonesOpciones.forEachIndexed { indice, boton ->
            boton.text = preguntaActual.options[indice]
            boton.setBackgroundColor(Color.parseColor("#3F51B5"))
            boton.isEnabled = true
        }
    }

    private fun seleccionarRespuesta(indiceSeleccionado: Int) {
        val preguntaActual = listaPreguntas[indicePreguntaActual]
        val esCorrecta     = indiceSeleccionado == preguntaActual.correctIndex

        botonesOpciones.forEach { boton -> boton.isEnabled = false }

        botonesOpciones.forEachIndexed { indice, boton ->
            when {
                indice == preguntaActual.correctIndex ->
                    boton.setBackgroundColor(Color.parseColor("#4CAF50"))
                indice == indiceSeleccionado && !esCorrecta ->
                    boton.setBackgroundColor(Color.parseColor("#F44336"))
            }
        }

        if (esCorrecta) puntajeActual += 10

        Handler(Looper.getMainLooper()).postDelayed({
            indicePreguntaActual++
            cargarPregunta()
        }, 1000)
    }

    private fun terminarJuego() {
        GestorPuntajes.guardarPuntaje(this, nombreJugador, puntajeActual)

        val intencion = Intent(this, ResultadoActivity::class.java).apply {
            putExtra("NOMBRE_JUGADOR", nombreJugador)
            putExtra("PUNTAJE", puntajeActual)
            putExtra("TOTAL", listaPreguntas.size * 10)
        }
        startActivity(intencion)
        finish()
    }
}