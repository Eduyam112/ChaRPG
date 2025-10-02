package br.com.charpg.ui.recyclerview.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.com.charpg.R
import br.com.charpg.model.Personagem

class ListaPersonagensAdapter(
    private val context: Context,
    personagens: List<Personagem>
) : RecyclerView.Adapter<ListaPersonagensAdapter.ViewHolder>() {

    private val personagens = personagens.toMutableList()

    class ViewHolder(view: View): RecyclerView.ViewHolder(view) {

        fun vincula(personagem: Personagem) {
            val nome = itemView.findViewById<TextView>(R.id.nome_personagem_item)
            nome.text = personagem.nome

            val classe = itemView.findViewById<TextView>(R.id.classe_personagem_item)
            classe.text = personagem.classe.toString() // usa toString() do enum que retorna nomeExibicao

            val nivel = itemView.findViewById<TextView>(R.id.nivel_personagem_item)
            nivel.text = personagem.nivel.toString()
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(context)
        val view = inflater.inflate(R.layout.personagem_item, parent, false) // corrigido nome do layout
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val personagem = personagens[position]
        holder.vincula(personagem)

    }

    override fun getItemCount(): Int = personagens.size
    fun atualiza(personagens: List<Personagem>) {
        this.personagens.clear()
        this.personagens.addAll(personagens)
        notifyDataSetChanged()
    }
}