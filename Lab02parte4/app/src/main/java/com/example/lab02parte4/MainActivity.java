package com.example.lab02parte4;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText editTextCantidad;
    private RadioButton radioDolares;
    private RadioButton radioSoles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCantidad = findViewById(R.id.editTextText);
        radioDolares = findViewById(R.id.radio0);
        radioSoles = findViewById(R.id.radio1);
    }

    public void miClicManejador(View view) {
        if (view.getId() == R.id.bntConvertir) {
            convertirMoneda();
        }
    }

    private void convertirMoneda() {

        String cantidadTexto = editTextCantidad.getText().toString().trim();

        if (cantidadTexto.isEmpty()) {
            mostrarError("Ingresa una cantidad");
            return;
        }

        float cantidad;

        try {
            cantidad = Float.parseFloat(cantidadTexto);
        } catch (Exception e) {
            mostrarError("Número inválido");
            return;
        }

        if (cantidad <= 0) {
            mostrarError("Ingrese valor mayor a 0");
            return;
        }

        if (radioDolares.isChecked()) {

            float soles = convierteDolaresASoles(cantidad);

            mostrarResultado(
                    String.format("%.2f dólares = %.2f soles", cantidad, soles)
            );

        } else if (radioSoles.isChecked()) {

            float dolares = convierteSolesADolares(cantidad);

            mostrarResultado(
                    String.format("%.2f soles = %.2f dólares", cantidad, dolares)
            );

        } else {
            mostrarError("Seleccione moneda");
        }
    }

    private float convierteDolaresASoles(float dolares) {
        float tipoCambio = 3.65f;
        return dolares * tipoCambio;
    }

    private float convierteSolesADolares(float soles) {
        float tipoCambio = 3.65f;
        return soles / tipoCambio;
    }

    private void mostrarError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        editTextCantidad.requestFocus();
    }

    private void mostrarResultado(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }
}