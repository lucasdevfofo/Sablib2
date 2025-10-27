package com.unifor.bibliotecaapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.unifor.bibliotecaapp.databinding.ActivityLoginBinding
import kotlin.jvm.java
import kotlin.text.isEmpty
import kotlin.text.orEmpty
import kotlin.text.trim

class LoginActivity : AppCompatActivity() {
    private lateinit var b: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnEntrar.setOnClickListener {
            val matricula = b.etMatricula.text?.toString()?.trim().orEmpty()
            val senha = b.etSenha.text?.toString().orEmpty()

            var ok = true
            if (matricula.isEmpty()) { b.tilMatricula.error = "Informe a matrícula"; ok = false }
            else b.tilMatricula.error = null

            if (senha.isEmpty()) { b.tilSenha.error = "Informe a senha"; ok = false }
            else b.tilSenha.error = null

            if (ok) {
                if (matricula.length >= 5 && senha.length >= 4) {
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Credenciais inválidas", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
