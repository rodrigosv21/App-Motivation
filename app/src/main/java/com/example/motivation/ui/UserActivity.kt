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

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setListeners()

    }

        override fun onClick(v: View?) {
            if (v?.id == R.id.button_save) {
                handleSave()
            }

        }

    private fun checkNome() {
        val nome = securityPreferences.getString("nome")
        if (nome.isNotEmpty()) {
            startActivity(Intent(this, UserActivity::class.java))
            finish()
        }
    }

        private fun handleSave() {
            val name = binding.editName.text.toString()

            if (name.isEmpty()) {
                Toast.makeText(this, "Informe Seu nome", Toast.LENGTH_SHORT).show()
            } else {
                securityPreferences.storeString("nome", name)
                startActivity(Intent(this, UserActivity::class.java))
                finish()
            }

        }

        private fun setListeners() {
            binding.buttonSave.setOnClickListener(this)
        }

    }