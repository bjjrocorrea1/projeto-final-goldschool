
package com.example.goldschool.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.goldschool.database.DatabaseHelper
import com.example.goldschool.databinding.ActivityCadastroAlunoBinding
import com.example.goldschool.models.Aluno

class CadastroAlunoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCadastroAlunoBinding
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCadastroAlunoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseHelper(this)

        binding.btnSalvar.setOnClickListener {
            val nome = binding.edtNome.text.toString().trim()
            val telefone = binding.edtTelefone.text.toString().trim()
            val faixa = binding.edtFaixa.text.toString().trim()
            if (nome.isEmpty()) {
                Toast.makeText(this, "Informe o nome", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val ok = db.inserirAluno(Aluno(nome = nome, telefone = telefone, faixa = faixa))
            if (ok) { Toast.makeText(this, "Aluno salvo", Toast.LENGTH_SHORT).show(); finish() }
            else { Toast.makeText(this, "Erro ao salvar", Toast.LENGTH_SHORT).show() }
        }
    }
}
