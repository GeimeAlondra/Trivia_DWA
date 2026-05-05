package com.example.triviaprogramacion

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DesarrolladorActivity : AppCompatActivity() {

    private lateinit var botonRegresar: Button

    override fun onCreate(estadoGuardado: Bundle?) {
        super.onCreate(estadoGuardado)
        setContentView(R.layout.activity_desarrollador)

        botonRegresar = findViewById(R.id.botonRegresar)
        botonRegresar.setOnClickListener { finish() }
    }
}