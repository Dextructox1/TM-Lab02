package com.example.lab02parte3

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class PizzaAdapter(
    private val context: Context,
    private val nombres: Array<String>
) : BaseAdapter() {

    override fun getCount(): Int = nombres.size

    override fun getItem(position: Int): Any = nombres[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_pizza, parent, false)

        val imagen = view.findViewById<ImageView>(R.id.imgPizza)
        val texto = view.findViewById<TextView>(R.id.txtPizza)

        // Imagen por defecto del sistema Android
        imagen.setImageResource(android.R.drawable.ic_menu_gallery)

        texto.text = nombres[position]

        return view
    }
}