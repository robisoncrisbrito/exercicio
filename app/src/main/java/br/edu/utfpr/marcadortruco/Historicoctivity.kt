package br.edu.utfpr.marcadortruco

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Historicoctivity : AppCompatActivity() {

    private lateinit var tvPartidasGanhasNos: TextView
    private lateinit var tvPartidasGanhasEles: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_historicoctivity)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvPartidasGanhasNos = findViewById(R.id.tvPartidasGanhasNos)
        tvPartidasGanhasEles = findViewById(R.id.tvPartidasGanhasEles)

        val partidasGanhasNos = intent.getIntExtra("partidasGanhasNos", 0)
        val partidasGanhasEles = intent.getIntExtra("partidasGanhasEles", 0)

        tvPartidasGanhasNos.text = partidasGanhasNos.toString()
        tvPartidasGanhasEles.text = partidasGanhasEles.toString()

    }
}