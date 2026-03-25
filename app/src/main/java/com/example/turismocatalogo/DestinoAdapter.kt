package com.example.turismocatalogo

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class Destino(val nome: String, val pais: String, val url: String)

object DestinoRepository {
    val lista: MutableList<Destino> = mutableListOf()
}

class DestinoAdapter(
    private val destinos: MutableList<Destino>,
    private val onExcluir: (Int) -> Unit
) : RecyclerView.Adapter<DestinoAdapter.DestinoViewHolder>() {

    inner class DestinoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNome: TextView = itemView.findViewById(R.id.tvNomeCard)
        val tvPais: TextView = itemView.findViewById(R.id.tvPaisCard)
        val btnExplorar: Button = itemView.findViewById(R.id.btnExplorar)
        val btnExcluir: Button = itemView.findViewById(R.id.btnExcluir)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestinoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_destino, parent, false)
        return DestinoViewHolder(view)
    }

    override fun onBindViewHolder(holder: DestinoViewHolder, position: Int) {
        val destino = destinos[position]
        holder.tvNome.text = destino.nome
        holder.tvPais.text = destino.pais

        holder.btnExplorar.setOnClickListener {
            val intent = Intent(holder.itemView.context, WebViewActivity::class.java)
            intent.putExtra("URL", destino.url)
            holder.itemView.context.startActivity(intent)
        }

        holder.btnExcluir.setOnClickListener {
            onExcluir(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = destinos.size
}