package com.example.triviaprogramacion

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class RegistroPuntaje(
    val nombreJugador: String,
    val puntaje: Int,
    val fecha: String
)

object GestorPuntajes {

    private const val NOMBRE_PREFERENCIAS = "puntajes_trivia"
    private const val CLAVE_PUNTAJES      = "lista_puntajes"
    private const val MAXIMO_REGISTROS    = 5

    fun guardarPuntaje(contexto: Context, nombreJugador: String, puntaje: Int) {
        val preferencias  = contexto.getSharedPreferences(NOMBRE_PREFERENCIAS, Context.MODE_PRIVATE)
        val listaPuntajes = obtenerMejoresPuntajes(contexto).toMutableList()

        val fechaActual = java.text.SimpleDateFormat(
            "dd/MM/yyyy", java.util.Locale.getDefault()
        ).format(java.util.Date())

        listaPuntajes.add(RegistroPuntaje(nombreJugador, puntaje, fechaActual))
        listaPuntajes.sortByDescending { it.puntaje }

        val top5 = listaPuntajes.take(MAXIMO_REGISTROS)
        preferencias.edit()
            .putString(CLAVE_PUNTAJES, Gson().toJson(top5))
            .apply()
    }

    fun obtenerMejoresPuntajes(contexto: Context): List<RegistroPuntaje> {
        val preferencias = contexto.getSharedPreferences(NOMBRE_PREFERENCIAS, Context.MODE_PRIVATE)
        val json         = preferencias.getString(CLAVE_PUNTAJES, null) ?: return emptyList()
        val tipo         = object : TypeToken<List<RegistroPuntaje>>() {}.type
        return Gson().fromJson(json, tipo)
    }
}