package com.example.desafiomobile

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class CadastroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        val usernameEditText = findViewById<EditText>(R.id.editTextUsuarioCadastro)
        val emailEditText = findViewById<EditText>(R.id.editTextEmailCadastro)
        val passwordEditText = findViewById<EditText>(R.id.editTextSenhaCadastro)
        val saveButton = findViewById<Button>(R.id.buttonSalvarCadastro)
        val loginTextView = findViewById<TextView>(R.id.tvLoginLink)

        saveButton.setOnClickListener {

            val usuario = usernameEditText.text.toString().trim()
            val email = emailEditText.text.toString().trim()
            val senha = passwordEditText.text.toString()

            if (validateInput(usuario, email, senha)) {
                val sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

                val existingEmail = sharedPreferences.getString("key_email", null)
                val existingUsername = sharedPreferences.getString("key_username", null)

                if (email == existingEmail || usuario == existingUsername) {
                    Toast.makeText(this, "Usuário ou e-mail já cadastrado.", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val editor = sharedPreferences.edit()
                editor.putString("key_username", usuario)
                editor.putString("key_email", email)
                editor.putString("key_password", senha)
                editor.apply()

                Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        loginTextView.setOnClickListener {

            finish()
        }
    }
    private fun validateInput(usuario: String, email: String, senha: String): Boolean {

        if (usuario.isBlank() || email.isBlank() || senha.isBlank()) {
            Toast.makeText(this, "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Por favor, insira um e-mail válido.", Toast.LENGTH_SHORT).show()
            return false
        }
        if (senha.length < 6) {
            Toast.makeText(this, "A senha deve ter no mínimo 6 caracteres.", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }
}
