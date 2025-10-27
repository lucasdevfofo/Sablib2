package com.unifor.bibliotecaapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.unifor.bibliotecaapp.databinding.ActivityAdminProfileBinding

class AdminProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Top bar
        binding.btnBack.setOnClickListener { finish() }
        binding.imgLogo.setOnClickListener { toast("Logo Unifor") }
        binding.btnBell.setOnClickListener { toast("Notificações em breve") }
        binding.btnMenu.setOnClickListener { toast("Menu em breve") }

        // Botão "Editar Perfil"
        binding.btnEditarPerfilAdmin.setOnClickListener { toast("Editar perfil (admin)") }

        // Rodapé (navegação futura; por enquanto só toasts)
        binding.navHome.setOnClickListener { toast("Home") }
        binding.navList.setOnClickListener { toast("Lista de reservas") }
        binding.navCalendar.setOnClickListener { toast("Calendário") }
        binding.navProfile.setOnClickListener { toast("Perfil (admin)") }
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
