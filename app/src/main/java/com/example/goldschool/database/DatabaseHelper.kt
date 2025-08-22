
package com.example.goldschool.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.goldschool.models.Aluno
import com.example.goldschool.models.Treino
import com.example.goldschool.models.FrequenciaComAluno
import java.util.Calendar

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE Aluno (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                telefone TEXT,
                faixa TEXT
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE Treino (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                descricao TEXT NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE Frequencia (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                alunoId INTEGER NOT NULL,
                treinoId INTEGER NOT NULL,
                data TEXT NOT NULL,
                presenca INTEGER NOT NULL,
                FOREIGN KEY (alunoId) REFERENCES Aluno(id),
                FOREIGN KEY (treinoId) REFERENCES Treino(id)
            )
        """.trimIndent())

        inserirTreinosFixos(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS Frequencia")
        db.execSQL("DROP TABLE IF EXISTS Treino")
        db.execSQL("DROP TABLE IF EXISTS Aluno")
        onCreate(db)
    }

    private fun inserirTreinosFixos(db: SQLiteDatabase) {
        val treinos = listOf("Jiu-Jitsu Kids", "Jiu-Jitsu Adulto", "Personal Jiu-Jitsu", "Musculação")
        val stmt = db.compileStatement("INSERT INTO Treino(descricao) VALUES(?)")
        treinos.forEach {
            stmt.bindString(1, it)
            stmt.executeInsert()
            stmt.clearBindings()
        }
    }

    fun inserirAluno(aluno: Aluno): Boolean {
        val db = writableDatabase
        val cv = ContentValues().apply {
            put("nome", aluno.nome)
            put("telefone", aluno.telefone)
            put("faixa", aluno.faixa)
        }
        val r = db.insert("Aluno", null, cv)
        return r != -1L
    }

    fun listarAlunos(): List<Aluno> {
        val list = mutableListOf<Aluno>()
        val c = readableDatabase.rawQuery("SELECT id, nome, telefone, faixa FROM Aluno ORDER BY nome", null)
        c.use {
            while (it.moveToNext()) {
                list.add(Aluno(it.getInt(0), it.getString(1), it.getString(2), it.getString(3)))
            }
        }
        return list
    }

    fun listarTreinos(): List<Treino> {
        val list = mutableListOf<Treino>()
        val c = readableDatabase.rawQuery("SELECT id, descricao FROM Treino ORDER BY descricao", null)
        c.use { while (it.moveToNext()) { list.add(Treino(it.getInt(0), it.getString(1))) } }
        return list
    }

    fun registrarFrequencia(alunoId: Int, treinoId: Int, dataIso: String, presenca: Boolean): Boolean {
        val db = writableDatabase
        val cv = ContentValues().apply {
            put("alunoId", alunoId)
            put("treinoId", treinoId)
            put("data", dataIso)
            put("presenca", if (presenca) 1 else 0)
        }
        return db.insert("Frequencia", null, cv) != -1L
    }

    fun listarFrequenciasComAluno(): List<FrequenciaComAluno> {
        val sql = """
            SELECT f.id, f.alunoId, a.nome, f.treinoId, t.descricao, f.data, f.presenca
            FROM Frequencia f
            JOIN Aluno a ON a.id = f.alunoId
            JOIN Treino t ON t.id = f.treinoId
            ORDER BY f.data DESC, a.nome
        """.trimIndent()
        val list = mutableListOf<FrequenciaComAluno>()
        val c = readableDatabase.rawQuery(sql, null)
        c.use {
            while (it.moveToNext()) {
                list.add(FrequenciaComAluno(
                    it.getInt(0), it.getInt(1), it.getString(2),
                    it.getInt(3), it.getString(4), it.getString(5), it.getInt(6)
                ))
            }
        }
        return list
    }

    fun obterPresencasAlunoPorMes(alunoId: Int, mes: Int, ano: Int): Int {
        val sql = """
            SELECT COUNT(*) FROM Frequencia
            WHERE alunoId = ?
            AND strftime('%m', data) = ?
            AND strftime('%Y', data) = ?
            AND presenca = 1
        """.trimIndent()
        val args = arrayOf(alunoId.toString(), String.format("%02d", mes), ano.toString())
        val c = readableDatabase.rawQuery(sql, args)
        c.use { if (it.moveToFirst()) return it.getInt(0) }
        return 0
    }

    fun obterPresencasAlunoPorAno(alunoId: Int, ano: Int): Int {
        val sql = """
            SELECT COUNT(*) FROM Frequencia
            WHERE alunoId = ?
            AND strftime('%Y', data) = ?
            AND presenca = 1
        """.trimIndent()
        val args = arrayOf(alunoId.toString(), ano.toString())
        val c = readableDatabase.rawQuery(sql, args)
        c.use { if (it.moveToFirst()) return it.getInt(0) }
        return 0
    }

    fun calcularSemanasNoMes(mes: Int, ano: Int): Int {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, ano)
            set(Calendar.MONTH, mes - 1)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        val firstDay = cal.get(Calendar.DAY_OF_WEEK)
        val days = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        var mondays = 0
        var dow = firstDay
        for (d in 1..days) {
            if (dow == Calendar.MONDAY) mondays++
            dow = (dow % 7) + 1
        }
        return if (mondays == 0) 1 else mondays
    }

    companion object {
        private const val DATABASE_NAME = "GoldSchool.db"
        private const val DATABASE_VERSION = 1
    }
}
