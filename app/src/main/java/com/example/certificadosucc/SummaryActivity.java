package com.example.certificadosucc;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class SummaryActivity extends AppCompatActivity {

    TextView tvResumen;
    Button btnEditar, btnConfirmar;
    ImageView imgIcono;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        tvResumen = findViewById(R.id.tvResumen);
        btnEditar = findViewById(R.id.btnEditar);
        btnConfirmar = findViewById(R.id.btnConfirmar);
        imgIcono = findViewById(R.id.imgIcono);

        Intent intent = getIntent();

        String id = intent.getStringExtra("EXTRA_ID");
        String nombre = intent.getStringExtra("EXTRA_NOMBRE");
        String programa = intent.getStringExtra("EXTRA_PROGRAMA");
        String modalidad = intent.getStringExtra("EXTRA_MODALIDAD");
        boolean urgente = intent.getBooleanExtra("EXTRA_URGENTE", false);

        ArrayList<String> certificados =
                intent.getStringArrayListExtra("EXTRA_CERTIFICADOS");

        if (certificados == null) {
            certificados = new ArrayList<>();
        }

        // ICONO SEGÚN MODALIDAD
        if ("Presencial".equals(modalidad)) {
            imgIcono.setImageResource(R.drawable.presencial);
        } else {
            imgIcono.setImageResource(R.drawable.virtual);
        }

        // CALCULAR COSTO
        int costo = certificados.size() * 5000;

        if (urgente) {
            costo += 10000;
        }

        // FORMATEAR COSTO
        NumberFormat formato = NumberFormat.getNumberInstance(Locale.US);
        String costoFormateado = formato.format(costo);

        // LISTA DE CERTIFICADOS
        String listaCertificados = "";

        for (String c : certificados) {
            listaCertificados += "- " + c + "\n";
        }

        // RESUMEN
        String resumen =
                "Código: " + id +
                        "\nNombre: " + nombre +
                        "\nPrograma: " + programa +
                        "\nModalidad: " + modalidad +
                        "\nUrgente: " + (urgente ? "Sí" : "No") +
                        "\n\nCertificados:\n" + listaCertificados +
                        "\nCosto total: $" + costoFormateado;

        tvResumen.setText(resumen);

        // COLOR ROJO SI ES URGENTE
        if (urgente) {
            tvResumen.setTextColor(Color.RED);
        }

        // BOTÓN EDITAR
        btnEditar.setOnClickListener(v -> finish());

        // BOTÓN CONFIRMAR CON ALERTA
        btnConfirmar.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Confirmar solicitud")
                    .setMessage("¿Desea enviar la solicitud?")
                    .setPositiveButton("Confirmar", (dialog, which) -> {

                        Intent i = new Intent(this, SubmitActivity.class);
                        startActivity(i);

                    })
                    .setNegativeButton("Cancelar", null)
                    .show();

        });
    }
}