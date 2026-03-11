package com.example.certificadosucc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etCodigo, etNombre;
    Spinner spPrograma;
    RadioGroup rgModalidad;
    CheckBox cbEstudio, cbNotas, cbPaz, cbPromedio;
    Switch swUrgente;
    Button btnResumen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCodigo = findViewById(R.id.etCodigo);
        etNombre = findViewById(R.id.etNombre);
        spPrograma = findViewById(R.id.spPrograma);
        rgModalidad = findViewById(R.id.rgModalidad);

        cbEstudio = findViewById(R.id.cbEstudio);
        cbNotas = findViewById(R.id.cbNotas);
        cbPaz = findViewById(R.id.cbPaz);
        cbPromedio = findViewById(R.id.cbPromedio);

        swUrgente = findViewById(R.id.swUrgente);
        btnResumen = findViewById(R.id.btnResumen);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.programas,
                android.R.layout.simple_spinner_item
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPrograma.setAdapter(adapter);

        btnResumen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String codigo = etCodigo.getText().toString();
                String nombre = etNombre.getText().toString();
                String programa = spPrograma.getSelectedItem().toString();

                int idRadio = rgModalidad.getCheckedRadioButtonId();

                if (codigo.isEmpty() || nombre.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Complete todos los datos", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (idRadio == -1) {
                    Toast.makeText(MainActivity.this, "Seleccione modalidad", Toast.LENGTH_SHORT).show();
                    return;
                }

                RadioButton rb = findViewById(idRadio);
                String modalidad = rb.getText().toString();

                ArrayList<String> certificados = new ArrayList<>();

                if (cbEstudio.isChecked())
                    certificados.add("Constancia de estudio");

                if (cbNotas.isChecked())
                    certificados.add("Certificado de notas");

                if (cbPaz.isChecked())
                    certificados.add("Paz y salvo");

                if (cbPromedio.isChecked())
                    certificados.add("Promedio acumulado");

                if (certificados.size() == 0) {
                    Toast.makeText(MainActivity.this, "Seleccione al menos un certificado", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean urgente = swUrgente.isChecked();

                Intent intent = new Intent(MainActivity.this, SummaryActivity.class);

                intent.putExtra("EXTRA_ID", codigo);
                intent.putExtra("EXTRA_NOMBRE", nombre);
                intent.putExtra("EXTRA_PROGRAMA", programa);
                intent.putExtra("EXTRA_MODALIDAD", modalidad);
                intent.putStringArrayListExtra("EXTRA_CERTIFICADOS", certificados);
                intent.putExtra("EXTRA_URGENTE", urgente);

                startActivity(intent);
            }
        });
    }
}