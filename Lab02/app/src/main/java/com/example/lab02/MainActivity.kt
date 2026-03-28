package com.example.lab02

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextCantidad: EditText
    private lateinit var radioDolares: RadioButton
    private lateinit var radioSoles: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextCantidad = findViewById(R.id.editTextText)
        radioDolares = findViewById(R.id.radio0)
        radioSoles = findViewById(R.id.radio1)
    }

    private fun convertirMoneda() {
        val cantidadTexto = editTextCantidad.text.toString().trim()

        if (cantidadTexto.isEmpty()) {
            mostrarError("Ingresa una cantidad")
            return
        }

        val cantidad = cantidadTexto.toFloatOrNull()
        if (cantidad == null || cantidad <= 0) {
            mostrarError("Ingresa un número válido mayor a 0")
            return
        }

        when {
            radioDolares.isChecked -> {
                val soles = convierteDolaresASoles(cantidad)
                mostrarResultado("${"%.2f".format(cantidad)} dólares = ${"%.2f".format(soles)} soles")

                radioDolares.isChecked = true
                radioSoles.isChecked = false
            }

            radioSoles.isChecked -> {
                val dolares = convierteSolesADolares(cantidad)
                mostrarResultado("${"%.2f".format(cantidad)} soles = ${"%.2f".format(dolares)} dólares")

                radioSoles.isChecked = true
                radioDolares.isChecked = false
            }

            else -> {
                mostrarError("Selecciona una moneda")
            }
        }
    }

    fun miClicManejador(view: View) {
        when (view.id) {
            R.id.bntConvertir -> convertirMoneda()
        }
    }

    private fun convierteDolaresASoles(dolares: Float): Float {
        val tipoCambio = 3.65f
        return dolares * tipoCambio
    }

    private fun convierteSolesADolares(soles: Float): Float {
        val tipoCambio = 3.65f
        return soles / tipoCambio
    }

    private fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
        editTextCantidad.requestFocus()
    }

    private fun mostrarResultado(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
    }
}