package com.example.triviaprogramacion

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java

class ResultadoActivity : AppCompatActivity() {

    private lateinit var textoTituloResultado: TextView
    private lateinit var textoPuntajeFinal: TextView
    private lateinit var textoMensaje: TextView
    private lateinit var botonVerPuntajes: Button
    private lateinit var botonJugarDeNuevo: Button

    override fun onCreate(estadoGuardado: Bundle?) {
        super.onCreate(estadoGuardado)
        setContentView(R.layout.activity_resultado)

        val nombreJugador = intent.getStringExtra("NOMBRE_JUGADOR") ?: "Jugador"
        val puntajeFinal  = intent.getIntExtra("PUNTAJE", 0)
        val totalPosible  = intent.getIntExtra("TOTAL", 100)

        textoTituloResultado = findViewById(R.id.textoTituloResultado)
        textoPuntajeFinal    = findViewById(R.id.textoPuntajeFinal)
        textoMensaje         = findViewById(R.id.textoMensaje)
        botonVerPuntajes     = findViewById(R.id.botonVerPuntajes)
        botonJugarDeNuevo    = findViewById(R.id.botonJugarDeNuevo)

        textoTituloResultado.text = "¡Fin del juego, $nombreJugador!"
        textoPuntajeFinal.text    = "Puntuacion: $puntajeFinal / $totalPosible"
        textoMensaje.text = when {
            puntajeFinal == totalPosible         -> "¡Perfecto! ¡Eres un experto en programacion!"
            puntajeFinal >= totalPosible * 0.7   -> "¡Muy bien! Tienes buen conocimiento."
            puntajeFinal >= totalPosible * 0.5   -> "Pasable, ¡sigue practicando!"
            else                                 -> "Necesitas repasar mas. ¡No te rindas!"
        }

        botonVerPuntajes.setOnClickListener {
            startActivity(Intent(this, PuntuacionActivity::class.java))
            finish()
        }

        botonJugarDeNuevo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finishAffinity()
        }
    }
}