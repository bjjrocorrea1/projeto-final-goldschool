
package com.example.goldschool.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.goldschool.databinding.ItemFrequenciaBinding
import com.example.goldschool.models.FrequenciaComAluno

class FrequenciaComAlunoAdapter(private val lista: List<FrequenciaComAluno>) : RecyclerView.Adapter<FrequenciaComAlunoAdapter.VH>() {
    class VH(val b: ItemFrequenciaBinding) : RecyclerView.ViewHolder(b.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemFrequenciaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }
    override fun getItemCount() = lista.size
    override fun onBindViewHolder(holder: VH, position: Int) {
        val f = lista[position]
        holder.b.txtAluno.text = f.nomeAluno
        holder.b.txtTreino.text = f.nomeTreino
        holder.b.txtData.text = f.data
        holder.b.txtStatus.text = if (f.presenca == 1) "Presente" else "Falta"
    }
}
