package com.example.triviaprogramacion

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PuntuacionActivity : AppCompatActivity() {

    private lateinit var contenedorPuntajes: LinearLayout
    private lateinit var botonRegresar: Button

    override fun onCreate(estadoGuardado: Bundle?) {
        super.onCreate(estadoGuardado)
        setContentView(R.layout.activity_puntuacion)

        contenedorPuntajes = findViewById(R.id.contenedorPuntajes)
        botonRegresar      = findViewById(R.id.botonRegresar)

        val listaPuntajes = GestorPuntajes.obtenerMejoresPuntajes(this)

        if (listaPuntajes.isEmpty()) {
            val textoVacio = TextView(this).apply {
                text      = "Aun no hay puntuaciones registradas."
                textSize  = 16f
                setTextColor(Color.WHITE)
                setPadding(16, 16, 16, 16)
            }
            contenedorPuntajes.addView(textoVacio)
        } else {
            listaPuntajes.forEachIndexed { indice, registro ->
                val textoRegistro = TextView(this).apply {
                    text     = "${indice + 1}. ${registro.nombreJugador}  —  ${registro.puntaje} pts  (${registro.fecha})"
                    textSize = 18f
                    setTextColor(Color.WHITE)
                    setPadding(16, 20, 16, 20)
                }
                contenedorPuntajes.addView(textoRegistro)
            }
        }

        botonRegresar.setOnClickListener { finish() }
    }
}