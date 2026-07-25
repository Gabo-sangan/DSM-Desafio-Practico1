package com.example.desafio1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SummaryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_summary)

        // Recuperar los datos enviados desde ProfileActivity
        val nombres = intent.getStringExtra("nombres")
        val correo = intent.getStringExtra("correo")
        val telefono = intent.getStringExtra("telefono")
        val fecha = intent.getStringExtra("fecha")
        val direccion = intent.getStringExtra("direccion")

        // Mostrar los datos en los TextView
        findViewById<TextView>(R.id.tvResumenNombres).text = "Nombres: $nombres"
        findViewById<TextView>(R.id.tvResumenCorreo).text = "Correo: $correo"
        findViewById<TextView>(R.id.tvResumenTelefono).text = "Teléfono: $telefono"
        findViewById<TextView>(R.id.tvResumenFecha).text = "Fecha de nacimiento: $fecha"
        findViewById<TextView>(R.id.tvResumenDireccion).text = "Dirección: $direccion"

        // Botón Regresar al inicio
        findViewById<Button>(R.id.btnRegresarInicio).setOnClickListener {
            val intent = Intent(this, WelcomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        // Botón Nuevo perfil
        findViewById<Button>(R.id.btnNuevoPerfil).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }
}