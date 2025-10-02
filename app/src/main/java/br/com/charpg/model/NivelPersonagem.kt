package br.com.charpg.model

enum class NivelPersonagem(val nivelExibicao: String) {
    UM("Nivel 1"),
    DOIS("Nivel 2"),
    TRÊS("Nivel 3"),
    QUATRO("Nivel 4"),
    CINCO("Nivel 5"),
    SEIS("Nivel 6"),
    SETE("Nivel 7"),
    OITO("Nivel 8"),
    NOVE("Nivel 9"),
    DEZ("Nivel 10"),
    ONZE("Nivel 11"),
    DOZE("Nivel 12");

    override fun toString(): String = nivelExibicao
}