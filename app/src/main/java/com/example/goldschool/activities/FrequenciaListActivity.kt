
package com.example.goldschool.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.goldschool.database.DatabaseHelper
import com.example.goldschool.databinding.ActivityFrequenciaListBinding
import com.example.goldschool.adapters.FrequenciaComAlunoAdapter

class FrequenciaListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFrequenciaListBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFrequenciaListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = DatabaseHelper(this)
        val lista = db.listarFrequenciasComAluno()
        binding.recyclerFrequencias.layoutManager = LinearLayoutManager(this)
        binding.recyclerFrequencias.adapter = FrequenciaComAlunoAdapter(lista)
    }
}
