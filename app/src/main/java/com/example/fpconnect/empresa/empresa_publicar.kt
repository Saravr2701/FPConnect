package com.example.fpconnect.empresa

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fpconnect.R

class EmpresaPublicar : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.empresa_publicar)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.raizEmpresa)
        ) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        val titulo = findViewById<EditText>(R.id.tituloOferta)
        val ciclo = findViewById<EditText>(R.id.cicloFormativo)
        val ubicacion = findViewById<EditText>(R.id.ubicacionOferta)
        val plazas = findViewById<EditText>(R.id.numeroPlazas)
        val descripcion = findViewById<EditText>(R.id.descripcionOferta)
        val requisitos = findViewById<EditText>(R.id.requisitosOferta)
        val boton = findViewById<Button>(R.id.btnPublicarOferta)
        val id = intent.getIntExtra("idOferta", -1)
        val oferta = EmpresaInicio.ofertas.find { it.id == id }

        // Si estamos editando una oferta
        if (oferta != null) {
            findViewById<TextView>(R.id.tituloFormulario).text = "Editar oferta"
            titulo.setText(oferta.titulo)
            ciclo.setText(oferta.ciclo)
            ubicacion.setText(oferta.ubicacion)
            plazas.setText(oferta.plazas.toString())
            descripcion.setText(oferta.descripcion)
            requisitos.setText(oferta.requisitos)
            boton.text = "Guardar cambios"
        }

        // Guardar oferta
        boton.setOnClickListener {
            val numero = plazas.text.toString().toIntOrNull()
            if (titulo.text.isBlank() ||
                ciclo.text.isBlank() ||
                ubicacion.text.isBlank() ||
                descripcion.text.isBlank() ||
                requisitos.text.isBlank() ||
                numero == null || numero <= 0
            ) {
                Toast.makeText(
                    this,
                    "Completa correctamente todos los campos",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                if (oferta == null) {
                    val nuevoId =
                        (EmpresaInicio.ofertas.maxOfOrNull { it.id } ?: 0) + 1
                    EmpresaInicio.ofertas.add(
                        EmpresaInicio.Companion.Oferta(
                            nuevoId,
                            titulo.text.toString(),
                            ciclo.text.toString(),
                            ubicacion.text.toString(),
                            numero,
                            descripcion.text.toString(),
                            requisitos.text.toString(),
                            "Activa"
                        )
                    )

                } else {
                    oferta.titulo = titulo.text.toString()
                    oferta.ciclo = ciclo.text.toString()
                    oferta.ubicacion = ubicacion.text.toString()
                    oferta.plazas = numero
                    oferta.descripcion = descripcion.text.toString()
                    oferta.requisitos = requisitos.text.toString()
                }

                Toast.makeText(
                    this,
                    "Oferta guardada correctamente",
                    Toast.LENGTH_SHORT
                ).show()
                volverInicio()
            }
        }

        // Barra inferior
        findViewById<ImageView>(R.id.imgEmpresaPublicar)
            .setColorFilter(getColor(R.color.fondo_botones))
        findViewById<View>(R.id.navEmpresaInicio)
            .setOnClickListener {
                volverInicio()
            }
        findViewById<View>(R.id.navEmpresaCandidaturas)
            .setOnClickListener {
                startActivity(
                    Intent(this, EmpresaCandidaturas::class.java)
                )
                finish()
            }
    }

    private fun volverInicio() {
        val intent = Intent(this, EmpresaInicio::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)
        finish()
    }
}