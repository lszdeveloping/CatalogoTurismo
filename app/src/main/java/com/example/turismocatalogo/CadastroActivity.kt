package com.example.turismocatalogo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CadastroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        val etNome = findViewById<EditText>(R.id.etNomeDestino)
        val etPais = findViewById<EditText>(R.id.etPaisRegiao)
        val etUrl = findViewById<EditText>(R.id.etUrlReferencia)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)
        val tvVerLista = findViewById<TextView>(R.id.tvVerLista)
        val btnVoltar = findViewById<ImageButton>(R.id.btnVoltarCadastro)

        btnVoltar.setOnClickListener {
            finish()
        }

        btnSalvar.setOnClickListener {
            val nome = etNome.text.toString().trim()
            val pais = etPais.text.toString().trim()
            val url = etUrl.text.toString().trim()

            if (nome.isEmpty() || pais.isEmpty() || url.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            DestinoRepository.lista.add(Destino(nome, pais, url))
            Toast.makeText(this, "Destino '$nome' salvo!", Toast.LENGTH_SHORT).show()

            etNome.text.clear()
            etPais.text.clear()
            etUrl.text.clear()
        }

        tvVerLista.setOnClickListener {
            startActivity(Intent(this, ListaDestinosActivity::class.java))
        }
    }
}