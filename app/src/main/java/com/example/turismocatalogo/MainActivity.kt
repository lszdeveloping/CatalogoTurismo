package com.example.turismocatalogo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val usuarios = mapOf(
        "unisanta" to "1234",
        "leo"      to "1234",
        "vitor"    to "1234"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUsuario = findViewById<EditText>(R.id.etUsuario)
        val etSenha = findViewById<EditText>(R.id.etSenha)
        val btnEntrar = findViewById<Button>(R.id.btnEntrar)
        val tvCadastrese = findViewById<TextView>(R.id.tvCadastrese)

        btnEntrar.setOnClickListener {
            val usuario = etUsuario.text.toString().trim()
            val senha = etSenha.text.toString().trim()

            if (usuarios[usuario] == senha) {
                startActivity(Intent(this, ListaDestinosActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Usuário ou senha incorretos!", Toast.LENGTH_SHORT).show()
            }
        }

        tvCadastrese.setOnClickListener {
            startActivity(Intent(this, CadastroActivity::class.java))
        }
    }
}