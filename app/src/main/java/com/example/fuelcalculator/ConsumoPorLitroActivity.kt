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

class ConsumoPorLitroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_consumo_por_litro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //recuperar dados tela anterior
        //passar dado do preco da tela anterior e consumo digitado pelo usuario
        val precoCombustivel = intent.getDoubleExtra("PRECO_COMBUSTIVEL", 0.0)

        //recuperar view por id
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_consumo_litro)

        val edtConsumoLitro = findViewById<EditText>(R.id.edtConsumoLitro)
        val btnConsumoLitroProximo = findViewById<Button>(R.id.btnConsumoLitroProximo)

        //habilitar toolbar
        setSupportActionBar(toolbar)

        //mostra o botao voltar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)


        btnConsumoLitroProximo.setOnClickListener {
            val consumoLitroValor = edtConsumoLitro.text.toString().toIntOrNull()

            if(consumoLitroValor == null || consumoLitroValor <= 0) {
                edtConsumoLitro.error = "Introduza um valor valido"
                return@setOnClickListener
            }
            val intent = Intent(this, DistanciaActivity::class.java)

            intent.putExtra("CONSUMO_LITRO",consumoLitroValor)
            intent.putExtra("PRECO_LITRO", precoCombustivel)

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