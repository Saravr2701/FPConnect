package com.example.fpconnect

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class estudiante_solicitudes : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.estudiante_solicitudes)

        val btnInicio = findViewById<ImageButton>(R.id.btnInicio)
        val btnPerfil = findViewById<ImageButton>(R.id.btnPerfil)

        btnInicio.setOnClickListener {
            val intent = Intent(this, estudiante_inicio::class.java)
            startActivity(intent)
        }

        btnPerfil.setOnClickListener {
            val intent = Intent(this, estudiante_perfil::class.java)
            startActivity(intent)
        }

        val contenedor = findViewById<LinearLayout>(R.id.contenedorSolicitudes)

        val solicitudes = listOf(
            Solicitudes(
                "Empresa de ejemplo",
                "Desarrollador de aplicaciones",
                "Prácticas de programación y desarrollo de aplicaciones.",
                "EN_REVISION"
            ),Solicitudes(
                "Una empresa más de ejemplo",
                "Desarrollador web",
                "Prácticas de programación de páginas web.",
                "RESUELTA"
            ),
            Solicitudes(
                "Otra empresa de ejemplo",
                "Técnico de soporte",
                "Prácticas de mantenimiento de equipos informáticos.",
                "ENVIADA"
            )
        )

        for (solicitud in solicitudes) {
            val tarjeta = layoutInflater.inflate(R.layout.tarjeta_solicitudes, contenedor, false)
            val nombreEmpresa = tarjeta.findViewById<TextView>(R.id.nombreEmpresa)
            val nombrePuesto = tarjeta.findViewById<TextView>(R.id.nombrePuesto)
            val descripcionPuesto = tarjeta.findViewById<TextView>(R.id.descripcionPuesto)

            val estadoTexto = when (solicitud.estado) {
                "ENVIADA" -> "Enviada"
                "EN_REVISION" -> "En revisión"
                "RESUELTA" -> "Resuelta"
                else -> "Desconocido"
            }

            nombreEmpresa.text = solicitud.empresa
            nombrePuesto.text = solicitud.puesto
            descripcionPuesto.text = solicitud.descripcion

            descripcionPuesto.text = "${solicitud.descripcion}\nEstado: $estadoTexto"

            val nivel = when (solicitud.estado) {
                "ENVIADA" -> 1
                "EN_REVISION" -> 2
                "RESUELTA" -> 3
                else -> 0
            }

            val pasoEnviada = tarjeta.findViewById<TextView>(R.id.pasoEnviada)
            val pasoRevision = tarjeta.findViewById<TextView>(R.id.pasoRevision)
            val pasoResuelta = tarjeta.findViewById<TextView>(R.id.pasoResuelta)

            val circulos = listOf(pasoEnviada, pasoRevision, pasoResuelta)

            for (i in circulos.indices) {
                if (i < nivel) {
                    circulos[i].setBackgroundResource(R.drawable.estado_completado)
                    circulos[i].setTextColor(Color.WHITE)
                } else {
                    circulos[i].setBackgroundResource(R.drawable.estado_pendiente)
                    circulos[i].setTextColor(Color.DKGRAY)
                }
            }

            val verde = Color.parseColor("#009688")
            val gris = Color.parseColor("#CAD3DB")

            val linea1a = tarjeta.findViewById<View>(R.id.linea1a)
            val linea1b = tarjeta.findViewById<View>(R.id.linea1b)

            if (nivel >= 2) {
                linea1a.setBackgroundColor(verde)
                linea1b.setBackgroundColor(verde)
            } else {
                linea1a.setBackgroundColor(gris)
                linea1b.setBackgroundColor(gris)
            }

            val linea2a = tarjeta.findViewById<View>(R.id.linea2a)
            val linea2b = tarjeta.findViewById<View>(R.id.linea2b)

            if (nivel >= 3) {
                linea2a.setBackgroundColor(verde)
                linea2b.setBackgroundColor(verde)
            } else {
                linea2a.setBackgroundColor(gris)
                linea2b.setBackgroundColor(gris)
            }

            val btnVerResultado = tarjeta.findViewById<Button>(R.id.btnVerResultado)

            if (solicitud.estado == "RESUELTA") {
                btnVerResultado.visibility = View.VISIBLE
            } else {
                btnVerResultado.visibility = View.GONE
            }

            contenedor.addView(tarjeta)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.solicitudes)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

data class Solicitudes(
    val empresa: String,
    val puesto: String,
    val descripcion: String,
    val estado: String
)
