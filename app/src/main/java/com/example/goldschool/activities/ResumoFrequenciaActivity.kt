
package com.example.goldschool.activities

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.goldschool.database.DatabaseHelper
import com.example.goldschool.databinding.ActivityResumoFrequenciaBinding
import java.util.Calendar

class ResumoFrequenciaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResumoFrequenciaBinding
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResumoFrequenciaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseHelper(this)

        val alunos = db.listarAlunos()
        binding.spinnerAluno.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, alunos.map { it.nome })
        val meses = (1..12).map { String.format("%02d", it) }
        binding.spinnerMes.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, meses)

        val anoAtual = Calendar.getInstance().get(Calendar.YEAR)
        val anos = (anoAtual-2..anoAtual+1).map { it.toString() }
        binding.spinnerAno.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, anos)

        fun atualizar() {
            if (alunos.isEmpty()) { binding.txtResumoMes.text = "Cadastre alunos"; binding.txtResumoAno.text = ""; return }
            val alunoIndex = binding.spinnerAluno.selectedItemPosition
            val alunoId = alunos[alunoIndex].id
            val mes = binding.spinnerMes.selectedItem.toString().toInt()
            val ano = binding.spinnerAno.selectedItem.toString().toInt()

            val semanas = db.calcularSemanasNoMes(mes, ano)
            val esperadoMes = semanas * 7
            val esperadoAno = 52 * 7

            val presentesMes = db.obterPresencasAlunoPorMes(alunoId, mes, ano)
            val presentesAno = db.obterPresencasAlunoPorAno(alunoId, ano)

            val faltasMes = (esperadoMes - presentesMes).coerceAtLeast(0)
            val faltasAno = (esperadoAno - presentesAno).coerceAtLeast(0)

            val percMes = if (esperadoMes > 0) (presentesMes * 100) / esperadoMes else 0
            val percAno = if (esperadoAno > 0) (presentesAno * 100) / esperadoAno else 0

            binding.txtResumoMes.text = "Mês: %02d/%d\nPresenças: %d\nFaltas: %d\n%% Presença: %d%%".format(mes, ano, presentesMes, faltasMes, percMes)
            binding.txtResumoAno.text = "Ano: %d\nPresenças: %d\nFaltas: %d\n%% Presença: %d%%".format(ano, presentesAno, faltasAno, percAno)
        }

        val listener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: android.view.View?, position: Int, id: Long) { atualizar() }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        }
        binding.spinnerAluno.onItemSelectedListener = listener
        binding.spinnerMes.onItemSelectedListener = listener
        binding.spinnerAno.onItemSelectedListener = listener

        if (alunos.isNotEmpty()) {
            val cal = Calendar.getInstance()
            binding.spinnerMes.setSelection(cal.get(Calendar.MONTH))
            val anosAdapter = (binding.spinnerAno.adapter as ArrayAdapter<String>)
            val idx = anosAdapter.getPosition(Calendar.getInstance().get(Calendar.YEAR).toString())
            if (idx >= 0) binding.spinnerAno.setSelection(idx)
            atualizar()
        }
    }
}
