package com.unifor.bibliotecaapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.unifor.bibliotecaapp.databinding.ActivityAdminUsersBinding

class AdminUsersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminUsersBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminUsersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ============= Top bar =============
        binding.btnBack.setOnClickListener { finish() }
        binding.imgLogo.setOnClickListener { toast("Logo Unifor") }
        binding.btnBell.setOnClickListener { toast("Notificações em breve") }
        binding.btnMenu.setOnClickListener { toast("Menu em breve") }

        // ============= Banner (sem ações) =============
        // se quiser algo aqui, é só adicionar um setOnClickListener no imgBanner/bannerText

        // ============= Busca =============
        binding.btnBuscar.setOnClickListener {
            val q = binding.edtBusca.text?.toString()?.trim().orEmpty()
            if (q.isEmpty()) toast("Digite algo para buscar")
            else toast("Buscando por: $q")
        }

        // ============= Lista - ações dos ícones ============
        // Item 1
        binding.btnDelete1.setOnClickListener { toast("Excluir: Isabelle Feitosa") }
        binding.btnEdit1.setOnClickListener { toast("Editar: Isabelle Feitosa") }

        // Item 2
        binding.btnDelete2.setOnClickListener { toast("Excluir: Maria Clara Marques") }
        binding.btnEdit2.setOnClickListener { toast("Editar: Maria Clara Marques") }

        // (Se criar mais itens, siga o mesmo padrão: btnDeleteX / btnEditX)

        // ============= Botão primário ============
        binding.btnNovoUsuario.setOnClickListener { toast("Cadastrar novo usuário") }

        // ============= Bottom bar =============
        binding.navHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
        binding.navList.setOnClickListener {
            toast("Usuários (atual)")
        }
        binding.navCalendar.setOnClickListener {
            // Se quiser abrir a tela de reservas do admin depois, troque a Activity aqui
            startActivity(Intent(this, ReservasActivity::class.java))
        }
        binding.navProfile.setOnClickListener {
            startActivity(Intent(this, AdminProfileActivity::class.java))
        }
    }

    private fun toast(msg: String) =
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}
