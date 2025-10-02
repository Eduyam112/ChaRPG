package br.com.charpg.dao

import br.com.charpg.model.Personagem

class PersonagensDao {

    fun adicionarPersonagem(personagem: Personagem){
        personagens.add(personagem)
    }
    fun buscaTodos() : List<Personagem>{
        return personagens.toList()
    }
    companion object {
        private val personagens = mutableListOf<Personagem>()
    }
}