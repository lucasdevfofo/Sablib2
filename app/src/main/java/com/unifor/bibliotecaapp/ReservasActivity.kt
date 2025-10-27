package com.unifor.bibliotecaapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.unifor.bibliotecaapp.databinding.ActivityReservasBinding

class ReservasActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReservasBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReservasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Top bar
        binding.btnBack.setOnClickListener { finish() }
        binding.imgLogo.setOnClickListener { toast("Logo Unifor") }
        binding.btnBell.setOnClickListener { toast("Notificações em breve") }
        binding.btnMenu.setOnClickListener { toast("Menu em breve") }


        // Botões do card expandido
        binding.btnEditarReserva.setOnClickListener { toast("Editar reserva") }
        binding.btnCancelarReserva.setOnClickListener { toast("Cancelar reserva") }

        // Expandir/colapsar SALA 01
        binding.chevronSala1.setOnClickListener { toggleSala1() }
        binding.tvSala1Titulo.setOnClickListener { toggleSala1() }

        // Rodapé
        binding.navHome.setOnClickListener { finish() }           // volta para a Home
        binding.navList.setOnClickListener { toast("Reservas (atual)") }
        binding.navCalendar.setOnClickListener { toast("Calendário") }
        binding.navProfile.setOnClickListener { toast("Perfil") }
    }

    private fun toggleSala1() {
        val show = !binding.tvSala1Horario.isVisible
        binding.tvSala1Horario.isVisible = show
        binding.tvSala1Senha.isVisible = show
        binding.btnEditarReserva.isVisible = show
        binding.btnCancelarReserva.isVisible = show
        binding.chevronSala1.rotation = if (show) 0f else 180f
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
