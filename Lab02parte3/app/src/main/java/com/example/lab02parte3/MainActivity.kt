package com.example.lab02parte3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.GridView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val gridView = findViewById<GridView>(R.id.gridView)

        val pizzas = arrayOf(
            "Hawaiana",
            "Pepperoni",
            "Vegetariana",
            "Suprema",
            "Americana",
            "Cuatro Quesos"
        )

        val adapter = PizzaAdapter(this, pizzas)

        gridView.adapter = adapter

        gridView.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(
                this,
                "Pizza seleccionada: ${pizzas[position]}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}