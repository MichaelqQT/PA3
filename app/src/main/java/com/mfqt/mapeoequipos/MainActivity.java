package com.mfqt.mapeoequipos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mfqt.mapeoequipos.data.RegistroRepository;
import com.mfqt.mapeoequipos.domain.CsvExporter;
import com.mfqt.mapeoequipos.domain.Registro;
import com.mfqt.mapeoequipos.domain.Validator;
import com.mfqt.mapeoequipos.ui.RegistroListActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    RegistroRepository repo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repo = RegistroRepository.getInstance(getApplicationContext());

        EditText etItem = findViewById(R.id.etItem);
        EditText etNumeroEquipo = findViewById(R.id.etNumeroEquipo);
        EditText etComponente = findViewById(R.id.etComponente);
        EditText etSustento = findViewById(R.id.etSustento);
        EditText etCantidad = findViewById(R.id.etCantidad);
        EditText etMarca = findViewById(R.id.etMarca);
        EditText etModelo = findViewById(R.id.etModelo);
        EditText etSerie = findViewById(R.id.etSerie);
        EditText etAnio = findViewById(R.id.etAnio);
        EditText etProcedencia = findViewById(R.id.etProcedencia);
        EditText etLote = findViewById(R.id.etLote);
        EditText etAmbiente = findViewById(R.id.etAmbiente);
        EditText etPrecio = findViewById(R.id.etPrecio);
        EditText etObsEquipo = findViewById(R.id.etObsEquipo);
        EditText etObsFftt = findViewById(R.id.etObsFftt);

        Button btnAgregar = findViewById(R.id.btnAgregar);
        Button btnExportar = findViewById(R.id.btnExportar);
        Button btnVerRegistros = findViewById(R.id.btnVerRegistros);

        btnAgregar.setOnClickListener(v -> {
            String item = etItem.getText().toString().trim();
            String numeroEquipo = etNumeroEquipo.getText().toString().trim();
            String componente = etComponente.getText().toString().trim();
            String sustento = etSustento.getText().toString().trim();
            String cantidadTexto = etCantidad.getText().toString().trim();

            etItem.setError(null);
            etNumeroEquipo.setError(null);
            etComponente.setError(null);
            etCantidad.setError(null);

            try {
                Validator.validarItem(item);
            } catch (IllegalArgumentException e) {
                etItem.setError(e.getMessage());
                etItem.requestFocus();
                return;
            }

            if (numeroEquipo.isEmpty()) {
                etNumeroEquipo.setError("Ingrese el número de equipo");
                etNumeroEquipo.requestFocus();
                return;
            }

            try {
                Validator.validarDescripcion(componente);
            } catch (IllegalArgumentException e) {
                etComponente.setError(e.getMessage());
                etComponente.requestFocus();
                return;
            }

            Integer cantidad = null;
            try {
                if (!cantidadTexto.isEmpty()) {
                    cantidad = Validator.parseCantidad(cantidadTexto);
                }
            } catch (IllegalArgumentException e) {
                etCantidad.setError(e.getMessage());
                etCantidad.requestFocus();
                return;
            }

            try {
                Registro r = new Registro(
                        item, numeroEquipo, componente, sustento, cantidad,
                        etMarca.getText().toString().trim(),
                        etModelo.getText().toString().trim(),
                        etSerie.getText().toString().trim(),
                        etAnio.getText().toString().trim(),
                        etProcedencia.getText().toString().trim(),
                        etLote.getText().toString().trim(),
                        etAmbiente.getText().toString().trim(),
                        etPrecio.getText().toString().trim(),
                        etObsEquipo.getText().toString().trim(),
                        etObsFftt.getText().toString().trim()
                );

                repo.add(r);

                Toast.makeText(this, "✅ Registro agregado", Toast.LENGTH_SHORT).show();

                limpiarCampos(
                        etItem, etNumeroEquipo, etComponente, etSustento, etCantidad,
                        etMarca, etModelo, etSerie, etAnio, etProcedencia,
                        etLote, etAmbiente, etPrecio, etObsEquipo, etObsFftt
                );

            } catch (Exception e) {
                Toast.makeText(this, "❌ Error inesperado: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        btnExportar.setOnClickListener(v -> {
            List<Registro> datos = repo.getAll();

            if (datos.isEmpty()) {
                Toast.makeText(this, "⚠️ No hay registros para exportar", Toast.LENGTH_SHORT).show();
                return;
            }

            String csv = CsvExporter.toCsv(datos);

            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_SUBJECT, "MapeoEquipos.csv");
            intent.putExtra(Intent.EXTRA_TEXT, csv);

            startActivity(Intent.createChooser(intent, "Compartir CSV"));
        });

        btnVerRegistros.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegistroListActivity.class);
            startActivity(intent);
        });
    }

    private void limpiarCampos(EditText... campos) {
        for (EditText campo : campos) {
            campo.setText("");
        }
    }
}
