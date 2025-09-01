package com.example.desafiomobile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val goToCadastrarButton = findViewById<Button>(R.id.buttonCadastrar)
        goToCadastrarButton.setOnClickListener {
            val intent = Intent(this, CadastroActivity::class.java)
            startActivity(intent)
        }

        val userInputEditText = findViewById<EditText>(R.id.editTextUsuarioOuEmail)
        val passwordEditText = findViewById<EditText>(R.id.editTextSenha)
        val loginButton = findViewById<Button>(R.id.buttonEntrar)

        loginButton.setOnClickListener {
            val usuarioInput = userInputEditText.text.toString().trim()
            val senhaInput = passwordEditText.text.toString()

            if (usuarioInput.isBlank() || senhaInput.isBlank()) {
                Toast.makeText(this, "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

            val savedUsuario = sharedPreferences.getString("key_username", null)
            val savedEmail = sharedPreferences.getString("key_email", null)
            val savedSenha = sharedPreferences.getString("key_password", null)

            if (senhaInput == savedSenha && (usuarioInput == savedUsuario || usuarioInput == savedEmail)) {
                Toast.makeText(this, "Login efetuado com sucesso!", Toast.LENGTH_SHORT).show()

                val editor = sharedPreferences.edit()
                editor.putBoolean("is_logged_in", true)
                editor.apply()

                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Usuário/e-mail ou senha inválidos.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}