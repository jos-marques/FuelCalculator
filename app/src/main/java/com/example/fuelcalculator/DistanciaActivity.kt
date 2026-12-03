package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class DistanciaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_distancia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //recuperar views por id
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_distancia)
        val edtDistancia = findViewById<EditText>(R.id.edtDistancia)
        val btnDistanciaCalcular = findViewById<Button>(R.id.btnDistanciaCalcular)

        //habilitar toolbar
        setSupportActionBar(toolbar)

        //mostra o botao voltar da toolbar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)


        //recuperar dados tela anterior
        val precoCombustivel = intent.getDoubleExtra("PRECO_LITRO", 0.0)
        val consumoLitro = intent.getIntExtra("CONSUMO_LITRO", 0)

        btnDistanciaCalcular.setOnClickListener {

            val distancia = edtDistancia.text.toString().toIntOrNull()
            if(distancia == null || distancia <= 0.0) {
                edtDistancia.error = "Introduza um valor válido"
                return@setOnClickListener
            }

            val consumo = consumoLitro
            val precoLitro = precoCombustivel

            val litrosNecessarios = (distancia.toDouble() / consumo.toDouble())
            println("----------------------------------------------")
            println("IMPRIME $litrosNecessarios")
            println("----------------------------------------------")

            val custoTotal = litrosNecessarios * precoLitro

            //enviar dados para a tela seguinte
            val intent = Intent(this, ResultadoActivity::class.java)

            intent.putExtra("DISTANCIA_PRECO_LITRO", precoLitro)
            intent.putExtra("DISTANCIA_CONSUMO_LITRO", consumo)
            intent.putExtra("DISTANCIA_VALOR", distancia)
            intent.putExtra("DISTANCIA_CUSTO_TOTAL", custoTotal)
            startActivity(intent)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}