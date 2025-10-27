package com.unifor.bibliotecaapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java

class PrimeiraActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_primeira)

        val btnLogin: Button = findViewById(R.id.btnLogin)
        val btnCadastro: Button = findViewById(R.id.btnCadastro)

        btnLogin.setOnClickListener {
            Toast.makeText(this, "Indo para a tela de Login...", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
        }

    }
}
