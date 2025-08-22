
package com.example.goldschool.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.goldschool.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAlunos.setOnClickListener {
            startActivity(Intent(this, ListarAlunosActivity::class.java))
        }
        binding.btnCadastroAluno.setOnClickListener {
            startActivity(Intent(this, CadastroAlunoActivity::class.java))
        }
        binding.btnRegistrarFrequencia.setOnClickListener {
            startActivity(Intent(this, RegistrarFrequenciaPorTreinoActivity::class.java))
        }
        binding.btnListarFrequencias.setOnClickListener {
            startActivity(Intent(this, FrequenciaListActivity::class.java))
        }
        binding.btnResumo.setOnClickListener {
            startActivity(Intent(this, ResumoFrequenciaActivity::class.java))
        }
    }
}
