package com.example.turismocatalogo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaDestinosActivity : AppCompatActivity() {

    private lateinit var adapter: DestinoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_destinos)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerDestinos)
        val btnIrCadastro = findViewById<Button>(R.id.btnIrCadastro)
        val btnVoltarLista = findViewById<Button>(R.id.btnVoltarLista)

        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = DestinoAdapter(DestinoRepository.lista) { position ->
            DestinoRepository.lista.removeAt(position)
            adapter.notifyItemRemoved(position)
            adapter.notifyItemRangeChanged(position, DestinoRepository.lista.size)
        }

        recyclerView.adapter = adapter

        btnIrCadastro.setOnClickListener {
            startActivity(Intent(this, CadastroActivity::class.java))
        }

        btnVoltarLista.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }
}