package com.example.motivation.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.motivation.repository.PhraseRepository
import com.example.motivation.R
import com.example.motivation.databinding.ActivityMainBinding
import com.example.motivation.repository.SecurityPreferences

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding

    private lateinit var securityPreferences: SecurityPreferences

    private val phaseRepository = PhraseRepository()

    private val filter: Int = 0



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        securityPreferences = SecurityPreferences(context = this)


        setListeners()
        getUserName()
        refreshPhrase()
    }
    private fun setListeners() {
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
            novaFrase()
        }else if (v?.id in listId) {
            if (v != null) {
                handleFilter(v.id)
            }
        }
    }

    private fun handleFilter(id: Int) {}


    private fun refreshPhrase() {
        binding.frases.text = phaseRepository.getPhrase(filter)
    }

    private fun getUserName() {
        val nome = securityPreferences.getString("nome")
        binding.olaNome.text = nome
    }

    private fun novaFrase() {
    }




}