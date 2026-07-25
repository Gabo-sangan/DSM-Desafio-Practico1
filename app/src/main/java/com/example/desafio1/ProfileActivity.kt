package com.example.desafio1

import android.Manifest
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvEstadoCamara: TextView

    // Launcher para pedir el permiso de cámara en tiempo de ejecución
    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            tvEstadoCamara.text = "Permiso de cámara concedido"
        } else {
            tvEstadoCamara.text = "No se puede acceder a la cámara"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Referencias a las vistas
        val etNombres = findViewById<EditText>(R.id.etNombres)
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etTelefono = findViewById<EditText>(R.id.etTelefono)
        val etFecha = findViewById<EditText>(R.id.etFechaNacimiento)
        val etDireccion = findViewById<EditText>(R.id.etDireccion)
        val btnTomarFoto = findViewById<Button>(R.id.btnTomarFoto)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        tvEstadoCamara = findViewById(R.id.tvEstadoCamara)

        // Botón Tomar Foto -> pide permiso de cámara
        btnTomarFoto.setOnClickListener {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }

        // Botón Guardar -> valida y envía datos
        btnGuardar.setOnClickListener {
            val nombres = etNombres.text.toString().trim()
            val correo = etCorreo.text.toString().trim()
            val telefono = etTelefono.text.toString().trim()
            val fecha = etFecha.text.toString().trim()
            val direccion = etDireccion.text.toString().trim()

            // Validar campos vacíos
            if (nombres.isEmpty() || correo.isEmpty() || telefono.isEmpty() ||
                fecha.isEmpty() || direccion.isEmpty()
            ) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar formato de correo
            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                Toast.makeText(this, "Correo electrónico inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar teléfono (8 dígitos numéricos)
            if (!telefono.matches(Regex("^[0-9]{8}$"))) {
                Toast.makeText(this, "Teléfono inválido, debe tener 8 dígitos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar formato de fecha dd/mm/aaaa
            if (!fecha.matches(Regex("^\\d{2}/\\d{2}/\\d{4}$"))) {
                Toast.makeText(this, "Formato de fecha inválido (dd/mm/aaaa)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Todo válido -> enviar datos a SummaryActivity
            val intent = Intent(this, SummaryActivity::class.java).apply {
                putExtra("nombres", nombres)
                putExtra("correo", correo)
                putExtra("telefono", telefono)
                putExtra("fecha", fecha)
                putExtra("direccion", direccion)
            }
            startActivity(intent)
        }
    }
}