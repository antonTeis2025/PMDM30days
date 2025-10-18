package com.example.a30days.data

import androidx.annotation.DrawableRes
import com.example.a30days.R

data class Dia(
    val dia: Int,
    val titulo: String,
    @DrawableRes val imagen: Int,
    val descripcion: String
)

val dias = listOf(
    Dia(1, "Tirar piedras y enseñar la mano", R.drawable.imagen, "He tirado bastantes piedras hoy pero en vez de esconder la mano la enseñe por ser valiente"),
    Dia(2, "Mirar el dentado al caballo regalado", R.drawable.imagen, "Me han regalado pila caballos hoy y les he mirado a todos el diente"),
    Dia(3, "El que no arriesga gana", R.drawable.imagen, "Eso de que quien no arriesga no gana es una tonteria, no me gustan las emociones fuertes")
)