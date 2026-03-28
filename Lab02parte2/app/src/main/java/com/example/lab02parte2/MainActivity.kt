package com.example.lab02parte2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    private lateinit var etMonto: EditText
    private lateinit var spOrigen: Spinner
    private lateinit var spDestino: Spinner
    private lateinit var btnConvertir: Button
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etMonto = findViewById(R.id.etMonto)
        spOrigen = findViewById(R.id.spOrigen)
        spDestino = findViewById(R.id.spDestino)
        btnConvertir = findViewById(R.id.btnConvertir)
        tvResultado = findViewById(R.id.tvResultado)

        // Lista de monedas
        val monedas = arrayOf(
            "Dólar",
            "Nuevo Sol",
            "Euro",
            "Libra",
            "Rupia",
            "Real",
            "Peso Mexicano",
            "Yuan",
            "Yen"
        )

        // Adaptador para Spinners
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            monedas
        )

        spOrigen.adapter = adapter
        spDestino.adapter = adapter

        // Evento botón
        btnConvertir.setOnClickListener {

            val montoTexto = etMonto.text.toString()

            if (montoTexto.isEmpty()) {
                Toast.makeText(this,"Ingrese un monto",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val monto = montoTexto.toDouble()

            val origen = spOrigen.selectedItem.toString()
            val destino = spDestino.selectedItem.toString()

            val resultado = convertirMoneda(monto, origen, destino)

            tvResultado.text = "Resultado: %.2f".format(resultado)
        }
    }

    // Función de conversión
    private fun convertirMoneda(
        monto: Double,
        origen: String,
        destino: String
    ): Double {

        // Tasas referenciales respecto al dólar
        val tasas = mapOf(
            "Dólar" to 1.0,
            "Nuevo Sol" to 3.70,
            "Euro" to 0.92,
            "Libra" to 0.79,
            "Rupia" to 83.0,
            "Real" to 5.00,
            "Peso Mexicano" to 17.0,
            "Yuan" to 7.20,
            "Yen" to 150.0
        )

        // Convertir a dólares primero
        val montoEnDolar = monto / tasas[origen]!!

        // Convertir a moneda destino
        return montoEnDolar * tasas[destino]!!
    }
}