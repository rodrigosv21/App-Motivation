package com.example.motivation.repository

import com.example.motivation.helper.MotivationConstants

data class Phrase(val description: String, val category: Int)

class PhraseRepository {

    private val happy = MotivationConstants.PHARASE.HAPPY
    private val sunny = MotivationConstants.PHARASE.SUNNY

    private val mListPhrase = listOf<Phrase>(
        Phrase("Não sabendo que era impossível, foi lá e fez.", happy),
        Phrase("Você não é derrotado quando perde",happy),
        Phrase("A melhor maneira de prever o futuro é inventá-lo.", sunny),
        Phrase("Você perde todas as chances que você não aproveita.", happy),
        Phrase("Fracasso é o condimento que dá sabor ao sucesso.", happy),
        Phrase("Enquanto não estivermos comprometidos, haverá hesitação!", sunny))


    fun getPhrase(): String {
        return ""

    }

}

private fun Int.random() {
    TODO("Not yet implemented")
}
