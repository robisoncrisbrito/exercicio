package br.edu.utfpr.marcadortruco

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tvPontosNos: TextView
    private lateinit var tvPontosEles: TextView

    private var pontosNos = 0
    private var pontosEles = 0

    private var partidasGanhasNos = 0
    private var partidasGanhasEles = 0



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvPontosNos = findViewById(R.id.tvPontosNos)
        tvPontosEles = findViewById(R.id.tvPontosEles)

    }

    fun btMais1Nos(view: View) {
        somaPontosNos(1)
    }

    fun btMais3Nos(view: View) {
        somaPontosNos(3)
    }
    fun btMais6Nos(view: View) {
        somaPontosNos(6)
    }
    fun btMais9Nos(view: View) {
        somaPontosNos(9)
    }
    fun btMais12Nos(view: View) {
        somaPontosNos(12)
    }
    fun btMais1Eles(view: View) {
        somaPontosEles(1)
    }

    fun btMais3Eles(view: View) {
        somaPontosEles(3)
    }
    fun btMais6Eles(view: View) {
        somaPontosEles(6)
    }
    fun btMais9Eles(view: View) {
        somaPontosEles(9)
    }
    fun btMais12Eles(view: View) {
        somaPontosEles(12)
    }

    fun btHistoricoJogadas(view: View) {
        val intent = Intent(this, Historicoctivity::class.java)

        intent.putExtra("partidasGanhasNos", partidasGanhasNos)
        intent.putExtra("partidasGanhasEles", partidasGanhasEles)

        startActivity(intent)

    }
    fun btZerarHistorico(view: View) {
        pontosNos = 0
        pontosEles = 0

        partidasGanhasNos = 0
        partidasGanhasEles = 0

        tvPontosNos.text = "0"
        tvPontosEles.text = "0"

        Toast.makeText( this, "Histórico zerado", Toast.LENGTH_LONG ).show()
    }


    private fun somaPontosNos(pontos: Int) {
        pontosNos = pontosNos + pontos

        if ( pontosNos >= 12 ) {
            partidasGanhasNos++
            pontosNos = 0
            pontosEles = 0
            Toast.makeText( this, "Nós Ganhamos esta partida", Toast.LENGTH_LONG ).show()
        }

        tvPontosNos.text = pontosNos.toString()
        tvPontosEles.text = pontosEles.toString()
    }

    private fun somaPontosEles(pontos: Int) {
        pontosEles = pontosEles + pontos

        if ( pontosEles >= 12 ) {
            partidasGanhasEles++
            pontosNos = 0
            pontosEles = 0
            Toast.makeText( this, "Eles Ganharam esta partida", Toast.LENGTH_LONG ).show()
        }

        tvPontosNos.text = pontosNos.toString()
        tvPontosEles.text = pontosEles.toString()
    }

}