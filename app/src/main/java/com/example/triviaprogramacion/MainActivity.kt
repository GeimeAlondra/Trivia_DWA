package com.example.triviaprogramacion

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombreJugador = findViewById<EditText>(R.id.etNombreJugador)
        val btnInicio = findViewById<Button>(R.id.btnInicio)
        val btnPuntuacion = findViewById<Button>(R.id.btnPuntuacion)
        val btnDesarrolladores = findViewById<Button>(R.id.btnDesarrolladores)

        btnInicio.setOnClickListener {
            val name = etNombreJugador.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Por favor ingresa tu nombre", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, JuegoActivity::class.java)
            intent.putExtra("NOMBRE_JUGADOR", name)
            startActivity(intent)
        }

        btnPuntuacion.setOnClickListener {
            startActivity(Intent(this, PuntuacionActivity::class.java))
        }

        btnDesarrolladores.setOnClickListener {
            startActivity(Intent(this, DesarrolladorActivity::class.java))
        }
    }
}