
package com.example.goldschool.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.goldschool.databinding.ItemAlunoPresencaBinding
import com.example.goldschool.models.Aluno

class AlunoPresencaAdapter(private val alunos: MutableList<Aluno>) : RecyclerView.Adapter<AlunoPresencaAdapter.VH>() {
    private val marcacoes = mutableMapOf<Int, Boolean>()
    init { alunos.forEach { marcacoes[it.id] = false } }
    class VH(val b: ItemAlunoPresencaBinding) : RecyclerView.ViewHolder(b.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemAlunoPresencaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }
    override fun getItemCount() = alunos.size
    override fun onBindViewHolder(holder: VH, position: Int) {
        val a = alunos[position]
        holder.b.txtNome.text = a.nome
        holder.b.chkPresente.setOnCheckedChangeListener(null)
        holder.b.chkPresente.isChecked = marcacoes[a.id] == true
        holder.b.chkPresente.setOnCheckedChangeListener { _, checked -> marcacoes[a.id] = checked }
    }
    fun getMarcacoes() = alunos.associateWith { marcacoes[it.id] == true }
}
