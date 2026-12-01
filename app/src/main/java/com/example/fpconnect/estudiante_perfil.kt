package com.example.fpconnect

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class estudiante_perfil : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.estudiante_perfil)

        val btnInicio = findViewById<ImageButton>(R.id.btnInicio)
        val btnSolicitudes = findViewById<ImageButton>(R.id.btnSolicitudes)

        val perfil = PerfilEstudiante(
            "Nombre del alumno",
            "Estudios del alumno",
            "Descripción extendida de los gustos y fuertes del alumno"
        )

        val nombre = findViewById<TextView>(R.id.nombre)
        val estudios = findViewById<TextView>(R.id.estudios)
        val descripcion = findViewById<TextView>(R.id.descripcion)

        nombre.text = perfil.nombre
        estudios.text = perfil.estudios
        descripcion.text = perfil.descripcion

        btnInicio.setOnClickListener {
            val intent = Intent(this, estudiante_inicio::class.java)
            startActivity(intent)
        }

        btnSolicitudes.setOnClickListener {
            val intent = Intent(this, estudiante_solicitudes::class.java)
            startActivity(intent)
        }
    }
}

data class PerfilEstudiante(
    val nombre: String,
    val estudios: String,
    val descripcion: String
)