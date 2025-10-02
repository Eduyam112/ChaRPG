package br.com.charpg.model

enum class ClassePersonagem(val nomeExibicao: String) {
    BARBARO("Bárbaro"),
    BARDO("Bardo"),
    BRUXO("Bruxo"),
    CLERIGO("Clérigo"),
    DRUIDA("Druida"),
    FEITICEIRO("Feiticeiro"),
    GUERREIRO("Guerreiro"),
    LADINO("Ladino"),
    MAGO("Mago"),
    MONGE("Monge"),
    PALADINO("Paladino"),
    PATRULHEIRO("Patrulheiro");

    override fun toString(): String = nomeExibicao
}