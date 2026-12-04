package com.example.fpconnect.empresa

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fpconnect.R

class EmpresaInicio : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.empresa_inicio)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.raizEmpresa)
        ) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        findViewById<ImageView>(R.id.imgEmpresaInicio)
            .setColorFilter(getColor(R.color.fondo_botones))
        findViewById<View>(R.id.navEmpresaPublicar)
            .setOnClickListener {
                startActivity(Intent(this, EmpresaPublicar::class.java))
            }
        findViewById<View>(R.id.navEmpresaCandidaturas)
            .setOnClickListener {
                startActivity(Intent(this, EmpresaCandidaturas::class.java))
            }
    }

    override fun onResume() {
        super.onResume()
        mostrarOfertas()
    }

    private fun mostrarOfertas() {
        val lista = findViewById<LinearLayout>(R.id.listaOfertasEmpresa)
        lista.removeAllViews()
        for (oferta in ofertas) {
            val tarjeta = LinearLayout(this)
            tarjeta.orientation = LinearLayout.VERTICAL
            tarjeta.setPadding(30, 25, 30, 25)
            tarjeta.setBackgroundResource(R.drawable.fondo_tarjeta)
            val medidas = LinearLayout.LayoutParams(-1, -2)
            medidas.bottomMargin = 25
            lista.addView(tarjeta, medidas)
            val estado = TextView(this)
            estado.text = oferta.estado
            estado.setTextColor(getColor(when (oferta.estado) {
                "Activa" -> R.color.verde
                "Pendiente" -> R.color.naranja
                else -> R.color.gris_texto
            }))

            tarjeta.addView(estado)
            val titulo = TextView(this)
            titulo.text = oferta.titulo
            titulo.textSize = 18f
            titulo.setTextColor(getColor(R.color.black))
            tarjeta.addView(titulo)

            val datos = TextView(this)
            datos.text = "${oferta.ciclo} · ${oferta.ubicacion}\n${oferta.plazas} plazas"
            datos.setTextColor(getColor(R.color.gris_texto))
            tarjeta.addView(datos)

            crearBoton(tarjeta, "Ver candidaturas") {
                val intent = Intent(this, EmpresaCandidaturas::class.java)
                intent.putExtra("idOferta", oferta.id)
                startActivity(intent)
            }
            crearBoton(tarjeta, "Gestionar oferta") {
                gestionarOferta(oferta)
            }
        }
    }


    private fun gestionarOferta(oferta: Oferta) {

        val contenido = LinearLayout(this)
        contenido.orientation = LinearLayout.VERTICAL
        contenido.setPadding(45, 35, 45, 30)
        contenido.setBackgroundResource(R.drawable.fondo_tarjeta)

        val titulo = TextView(this)
        titulo.text = "Gestionar oferta"
        titulo.textSize = 23f
        titulo.gravity = android.view.Gravity.CENTER
        titulo.setTextColor(getColor(R.color.black))
        titulo.setTypeface(null, android.graphics.Typeface.BOLD)
        contenido.addView(titulo)

        val descripcion = TextView(this)
        descripcion.text = "${oferta.titulo}\nSelecciona una acción"
        descripcion.gravity = android.view.Gravity.CENTER
        descripcion.setTextColor(getColor(R.color.gris_texto))
        descripcion.setPadding(0, 15, 0, 25)
        contenido.addView(descripcion)

        val ventana = AlertDialog.Builder(this)
            .setView(contenido)
            .create()
        crearBoton(contenido, "Modificar oferta") {
            ventana.dismiss()
            val intent = Intent(this, EmpresaPublicar::class.java)
            intent.putExtra("idOferta", oferta.id)
            startActivity(intent)
        }

        if (oferta.estado == "Pendiente") {
            crearBoton(contenido, "Activar oferta") {
                oferta.estado = "Activa"
                ventana.dismiss()
                mostrarOfertas()
            }

        } else if (oferta.estado == "Activa") {
            crearBoton(contenido, "Finalizar oferta") {
                oferta.estado = "Finalizada"
                candidaturas.filter {
                    it.idOferta == oferta.id &&
                            it.estado == "Pendiente"
                }.forEach {
                    it.estado = "Finalizada"
                }
                ventana.dismiss()
                mostrarOfertas()
            }
        }

        crearBoton(contenido, "Eliminar oferta") {
            ventana.dismiss()
            AlertDialog.Builder(this)
                .setTitle("Eliminar oferta")
                .setMessage("¿Seguro que quieres eliminar esta oferta?")
                .setPositiveButton("Eliminar") { _, _ ->
                    ofertas.remove(oferta)
                    candidaturas.removeAll {
                        it.idOferta == oferta.id
                    }
                    mostrarOfertas()
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }

        val eliminar = contenido.getChildAt(
            contenido.childCount - 1
        ) as Button

        eliminar.backgroundTintList = android.content.res.ColorStateList.valueOf(
                android.graphics.Color.parseColor("#FFF0F0"))

        eliminar.setTextColor(getColor(R.color.rojo))
        val cancelar = TextView(this)
        cancelar.text = "Cancelar"
        cancelar.gravity = android.view.Gravity.CENTER
        cancelar.setTextColor(getColor(R.color.gris_texto))
        cancelar.setPadding(0, 35, 0, 15)
        cancelar.setOnClickListener { ventana.dismiss() }
        contenido.addView(cancelar)
        ventana.show()
        ventana.window?.setBackgroundDrawableResource(
            android.R.color.transparent
        )
    }


    private fun crearBoton(
        tarjeta: LinearLayout,
        texto: String,
        accion: () -> Unit
    ) {
        val boton = AppCompatButton(this)
        boton.text = texto
        boton.isAllCaps = false
        boton.setTextColor(getColor(R.color.white))
        boton.setBackgroundResource(R.drawable.fondo_boton_azul)
        val medidas = LinearLayout.LayoutParams(-1, -2)
        medidas.topMargin = 15
        tarjeta.addView(boton, medidas)
        boton.setOnClickListener { accion() }
    }

    companion object {
        data class Oferta(
            val id: Int,
            var titulo: String,
            var ciclo: String,
            var ubicacion: String,
            var plazas: Int,
            var descripcion: String,
            var requisitos: String,
            var estado: String
        )

        data class Candidatura(
            val idOferta: Int,
            val alumno: String,
            val ciclo: String,
            var estado: String
        )
        val ofertas = mutableListOf(
            Oferta(1, "Desarrollo de aplicaciones", "DAM",
                "Sevilla", 2, "Programación", "Java", "Activa"),

            Oferta(2, "Administración de sistemas", "ASIR",
                "Dos Hermanas", 3, "Sistemas", "Linux", "Pendiente"),

            Oferta(3, "Marketing digital", "Marketing",
                "Sevilla", 1, "Publicidad", "Redes sociales", "Finalizada")
        )

        val candidaturas = mutableListOf(
            Candidatura(1, "Iris García", "DAM", "Pendiente"),
            Candidatura(1, "Sara Fernández", "DAM", "Aceptada"),
            Candidatura(2, "Saul Ruiz", "ASIR", "Pendiente"),
            Candidatura(3, "Ana Martín", "Marketing", "Finalizada"),
            Candidatura(1, "Alicia López", "DAM", "Rechazada"),
            Candidatura(2, "Elias Romero", "ASIR", "Pendiente"),
            Candidatura(3, "Esteban Sánchez", "Marketing", "Finalizada"),
            Candidatura(3, "Daniel Torres", "Marketing", "Finalizada")
        )
    }
}
