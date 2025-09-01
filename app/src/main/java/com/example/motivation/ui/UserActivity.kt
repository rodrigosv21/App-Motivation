package com.example.motivation.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.motivation.R
import com.example.motivation.databinding.ActivityUserBinding
import com.example.motivation.helper.MotivationConstants
import com.example.motivation.repository.SecurityPreferences

class UserActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityUserBinding
    private lateinit var securityPreferences: SecurityPreferences


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityUserBinding.inflate(layoutInflater)

        setContentView(binding.root)
        securityPreferences = SecurityPreferences(context = this)

        listarAcoes()
        cheNome()
        salvarNome()
    }

    private fun listarAcoes() {
        binding.buttonSave.setOnClickListener(this)
    }

    override fun onClick(v: View?) {

            if (v?.id == R.id.button_save) {
                salvarNome()
            }

        }

    private fun cheNome() {
        val nome = securityPreferences.getString(MotivationConstants.KEY.PERSON_NOME)
        if (nome.isNotEmpty()) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }

    private fun salvarNome() {
        val name = binding.editName.text.toString()

        if (name.isEmpty()) {
            Toast.makeText(this, "Informe Seu nome", Toast.LENGTH_SHORT).show()
        } else {
            securityPreferences.storeString(MotivationConstants.KEY.PERSON_NOME, name)
            startActivity(Intent(this, UserActivity::class.java))
            finish()
        }

    }

}