package com.example.motivation.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.motivation.repository.PhraseRepository
import com.example.motivation.R
import com.example.motivation.databinding.ActivityMainBinding
import com.example.motivation.helper.MotivationConstants
import com.example.motivation.repository.SecurityPreferences

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var securityPreferences: SecurityPreferences

    private val phaseRepository = PhraseRepository()
    private var filter: Int = MotivationConstants.PHARASE.INCLUSIVE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        securityPreferences = SecurityPreferences(context = this)


        listaAcoes()
        buscarNome()
        novoFiltro(R.id.inclusive)
        atualizarFrase()
    }

    private fun listaAcoes() {
        binding.buttonNovaFrase.setOnClickListener(this)
        binding.inclusive.setOnClickListener(this)
        binding.feliz.setOnClickListener(this)
        binding.sol.setOnClickListener(this)
    }

    override fun onClick(v: View?) {

        val listId = listOf(
            R.id.inclusive,
            R.id.feliz,
            R.id.sol
        )
        if (v?.id == R.id.button_nova_frase) {
            atualizarFrase()
        }else if (v?.id in listId) {
            if (v != null) {
                novoFiltro(v.id)
            }
        }
    }

    private fun novoFiltro(id: Int) {

        binding.inclusive.setColorFilter(ContextCompat.getColor(this, R.color.white))
        binding.feliz.setColorFilter(ContextCompat.getColor(this, R.color.white))
        binding.sol.setColorFilter(ContextCompat.getColor(this, R.color.white))

        when(id){
            R.id.inclusive -> {
                filter = MotivationConstants.PHARASE.INCLUSIVE
                binding.inclusive.setColorFilter(ContextCompat.getColor(this, R.color.black))
            }
            R.id.feliz -> {
                filter = MotivationConstants.PHARASE.FELIZ
                binding.feliz.setColorFilter(ContextCompat.getColor(this, R.color.black))
            }
            R.id.sol -> {
                filter = MotivationConstants.PHARASE.SOL
                binding.sol.setColorFilter(ContextCompat.getColor(this, R.color.black))
            }
        }
    }


    private fun atualizarFrase() {
        binding.frases.text = phaseRepository.getPhrase(filter)
    }

    private fun buscarNome() {
        val nome = securityPreferences.getString("nome")
        binding.olaNome.text = nome
    }





}