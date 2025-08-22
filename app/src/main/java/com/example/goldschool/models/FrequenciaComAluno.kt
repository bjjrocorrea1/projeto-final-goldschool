
package com.example.goldschool.models
data class FrequenciaComAluno(
    val id: Int,
    val alunoId: Int,
    val nomeAluno: String,
    val treinoId: Int,
    val nomeTreino: String,
    val data: String,
    val presenca: Int
)
