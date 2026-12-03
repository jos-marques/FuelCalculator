package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class PrecoCombustivelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_preco_combustivel)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        //FindViewById
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_preco_combustivel)
        val edtPrecoCombustivel = findViewById<EditText>(R.id.edtPrecoCombustivel)
        val btnPrecoCombustivelProximo = findViewById<Button>(R.id.btnPrecoCombustivelProximo)

        //habilitar o toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)


        //passar dado do preco digitado pelo usuario
        btnPrecoCombustivelProximo.setOnClickListener {
            val edtPrecoCombustivelValor = edtPrecoCombustivel.text.toString().toDoubleOrNull()

            if(edtPrecoCombustivelValor == null || edtPrecoCombustivelValor <= 0.0) {
                edtPrecoCombustivel.error = "Introduza um valor válido"
                return@setOnClickListener

            }

            val intent  = Intent(this, ConsumoPorLitroActivity::class.java)

            intent.putExtra("PRECO_COMBUSTIVEL", edtPrecoCombustivelValor)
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