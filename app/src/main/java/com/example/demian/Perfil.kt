package com.example.demian

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PerfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        val nombreUsuario = intent.getStringExtra("nombre_usuario")
        val txtSaludo = findViewById<TextView>(R.id.txtSaludo)

        txtSaludo.text = "Hola $nombreUsuario"
    }
}