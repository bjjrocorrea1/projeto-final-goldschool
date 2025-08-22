
package com.example.goldschool.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.goldschool.databinding.ItemAlunoBinding
import com.example.goldschool.models.Aluno

class AlunoAdapter(private val alunos: List<Aluno>) : RecyclerView.Adapter<AlunoAdapter.VH>() {
    class VH(val b: ItemAlunoBinding) : RecyclerView.ViewHolder(b.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemAlunoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }
    override fun getItemCount() = alunos.size
    override fun onBindViewHolder(holder: VH, position: Int) {
        val a = alunos[position]
        holder.b.txtNome.text = a.nome
        holder.b.txtTelefone.text = a.telefone ?: ""
        holder.b.txtFaixa.text = a.faixa ?: ""
    }
}
