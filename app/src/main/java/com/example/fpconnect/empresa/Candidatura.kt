package com.example.fpconnect.empresa

data class Candidatura(
    val idOferta: Int,
    val alumno: String,
    val ciclo: String,
    var estado: String
)