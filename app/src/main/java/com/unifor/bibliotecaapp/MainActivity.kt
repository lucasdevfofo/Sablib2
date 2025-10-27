package com.unifor.bibliotecaapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.unifor.bibliotecaapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // TOP BAR
        binding.btnBack?.setOnClickListener { toast("Voltar") }         // se tiver o id no XML
        binding.imgLogo?.setOnClickListener { toast("Logo Unifor") }
        binding.btnBell.setOnClickListener { toast("Notificações em breve") }
        binding.btnMenu.setOnClickListener { toast("Menu em breve") }


        // BOTÃO "EDITAR PERFIL"
        binding.btnEditarPerfil.setOnClickListener { toast("Editar perfil") }

        // LISTA DE RESERVAS (mock) -> ABRE A TELA DE RESERVAS
        binding.listReservas.setOnClickListener {
            startActivity(Intent(this, ReservasActivity::class.java))
        }

        // RODAPÉ
        binding.navHome.setOnClickListener { toast("Home (atual)") }
        binding.navList.setOnClickListener {
            // ABRE A TELA DE RESERVAS
            startActivity(Intent(this, ReservasActivity::class.java))
        }
        binding.navCalendar.setOnClickListener { toast("Calendário") }
        binding.navProfile.setOnClickListener { toast("Perfil") }

        binding.navProfile.setOnClickListener {
            startActivity(Intent(this, AdminProfileActivity::class.java))
        }

        startActivity(Intent(this, AdminUsersActivity::class.java))


    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
