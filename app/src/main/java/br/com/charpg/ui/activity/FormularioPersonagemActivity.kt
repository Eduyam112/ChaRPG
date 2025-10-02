package br.com.charpg.ui.activity

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import br.com.charpg.R
import br.com.charpg.dao.PersonagensDao
import br.com.charpg.model.ClassePersonagem
import br.com.charpg.model.NivelPersonagem
import br.com.charpg.model.Personagem

class FormularioPersonagemActivity:  AppCompatActivity(R.layout.formulario_personagem_activity) {
    private lateinit var spinnerClasse: Spinner
    private lateinit var spinnerNivel: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        spinnerClasse = findViewById(R.id.spinner_classe)
        spinnerNivel = findViewById(R.id.spinner_nivel)
        configuraBotaoSalvar()

        val adapterClasse = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            ClassePersonagem.values()
        )
        adapterClasse.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerClasse.adapter = adapterClasse

        // Adapter para NivelPersonagem
        val adapterNivel = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            NivelPersonagem.values()
        )
        adapterNivel.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerNivel.adapter = adapterNivel

    }

    private fun configuraBotaoSalvar() {
        val botaoSalvar = findViewById<Button>(R.id.botaoSalvar_activity_formulario_personagem)
        val dao = PersonagensDao()
        botaoSalvar.setOnClickListener {
            val personagemNovo = criaPersonagem()
            dao.adicionarPersonagem(personagemNovo)
            finish()
        }
    }

    private fun criaPersonagem(): Personagem {
        val campoNome = findViewById<EditText>(R.id.nome_activity_formulario_personagem)
        val nome = campoNome.text.toString()

        val classeSelecionada = spinnerClasse.selectedItem as ClassePersonagem
        val nivelSelecionado = spinnerNivel.selectedItem as NivelPersonagem

        return Personagem(
            nome, classeSelecionada, nivelSelecionado
        )
    }
}
