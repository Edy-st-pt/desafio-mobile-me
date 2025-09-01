package com.example.desafiomobile

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val usernameTextView = findViewById<TextView>(R.id.textViewUsernameDisplay)
        val emailTextView = findViewById<TextView>(R.id.textViewEmailDisplay)
        val logoutButton = findViewById<Button>(R.id.buttonLogout)

        val sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

        val savedUsername = sharedPreferences.getString("key_username", "Usuário não encontrado")
        val savedEmail = sharedPreferences.getString("key_email", "E-mail não encontrado")

        usernameTextView.text = "Usuário: $savedUsername"
        emailTextView.text = "E-mail: $savedEmail"

        logoutButton.setOnClickListener {

            val editor = sharedPreferences.edit()

            editor.putBoolean("is_logged_in", false)

            editor.apply()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)

            Toast.makeText(this, "Logout realizado com sucesso!", Toast.LENGTH_SHORT).show()
        }
    }
}