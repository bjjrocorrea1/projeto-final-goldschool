
package com.example.goldschool.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.goldschool.database.DatabaseHelper
import com.example.goldschool.databinding.ActivityListarAlunosBinding
import com.example.goldschool.adapters.AlunoAdapter

class ListarAlunosActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListarAlunosBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListarAlunosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = DatabaseHelper(this)
        val alunos = db.listarAlunos()
        binding.recyclerAlunos.layoutManager = LinearLayoutManager(this)
        binding.recyclerAlunos.adapter = AlunoAdapter(alunos)
        binding.txtQuantidade.text = "Alunos: ${alunos.size}"
    }
}
