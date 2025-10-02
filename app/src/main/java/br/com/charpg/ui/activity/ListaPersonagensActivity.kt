package br.com.charpg.ui.activity

import android.R.id
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import br.com.charpg.R
import br.com.charpg.dao.PersonagensDao
import br.com.charpg.ui.recyclerview.adapter.ListaPersonagensAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaPersonagensActivity : AppCompatActivity(R.layout.lista_personagens_activity) {

    private val dao = PersonagensDao()
    private val adapter = ListaPersonagensAdapter(context = this, personagens = dao.buscaTodos())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configuraRecyclerView()
    }

    override fun onResume() {
        super.onResume()
        adapter.atualiza(dao.buscaTodos())
        configuraFab()
    }

    private fun configuraFab() {
        val fab = findViewById<FloatingActionButton>(R.id.fab_activity_lista_personagens)
        fab.setOnClickListener {
            vaiParaFormularioPersonagem()
        }
    }

    private fun vaiParaFormularioPersonagem() {
        val intent = Intent(this, FormularioPersonagemActivity::class.java)
        startActivity(intent)
    }

    private fun configuraRecyclerView() {
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview_activity_lista_personagens)
        recyclerView.adapter = adapter
    }
}