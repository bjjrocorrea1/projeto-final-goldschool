
package com.example.goldschool.activities

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.goldschool.database.DatabaseHelper
import com.example.goldschool.databinding.ActivityRegistrarFrequenciaBinding
import com.example.goldschool.adapters.AlunoPresencaAdapter
import java.util.Calendar

class RegistrarFrequenciaPorTreinoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegistrarFrequenciaBinding
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrarFrequenciaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseHelper(this)

        val treinos = db.listarTreinos()
        binding.spinnerTreino.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, treinos.map { it.descricao })

        val alunos = db.listarAlunos()
        val adapter = AlunoPresencaAdapter(alunos.toMutableList())
        binding.recyclerAlunos.layoutManager = LinearLayoutManager(this)
        binding.recyclerAlunos.adapter = adapter

        val cal = Calendar.getInstance()
        fun updateDateText() {
            val y = cal.get(Calendar.YEAR); val m = cal.get(Calendar.MONTH) + 1; val d = cal.get(Calendar.DAY_OF_MONTH)
            binding.txtData.text = String.format("%04d-%02d-%02d", y, m, d)
        }
        updateDateText()
        binding.btnData.setOnClickListener {
            DatePickerDialog(this, { _, y, m, d ->
                cal.set(Calendar.YEAR, y); cal.set(Calendar.MONTH, m); cal.set(Calendar.DAY_OF_MONTH, d); updateDateText()
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        binding.btnSalvar.setOnClickListener {
            val treinoIndex = binding.spinnerTreino.selectedItemPosition
            if (treinoIndex < 0) { Toast.makeText(this, "Escolha o treino", Toast.LENGTH_SHORT).show(); return@setOnClickListener }
            val treinoId = treinos[treinoIndex].id
            val dataIso = binding.txtData.text.toString()

            var ok = true
            adapter.getMarcacoes().forEach { (aluno, presente) ->
                if (!db.registrarFrequencia(aluno.id, treinoId, dataIso, presente)) ok = false
            }
            Toast.makeText(this, if (ok) "Frequências salvas" else "Falha ao salvar", Toast.LENGTH_SHORT).show()
            if (ok) finish()
        }
    }
}
