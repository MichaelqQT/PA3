package com.mfqt.mapeoequipos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.mfqt.mapeoequipos.data.RegistroRepository;
import com.mfqt.mapeoequipos.domain.CsvExporter;
import com.mfqt.mapeoequipos.domain.Registro;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    RegistroRepository repo = new RegistroRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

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

        btnAgregar.setOnClickListener(v -> {
            try {
                Registro r = new Registro(
                        etItem.getText().toString(),
                        etNumeroEquipo.getText().toString(),
                        etComponente.getText().toString(),
                        etSustento.getText().toString(),
                        parseIntSafe(etCantidad.getText().toString()),
                        etMarca.getText().toString(),
                        etModelo.getText().toString(),
                        etSerie.getText().toString(),
                        etAnio.getText().toString(),
                        etProcedencia.getText().toString(),
                        etLote.getText().toString(),
                        etAmbiente.getText().toString(),
                        etPrecio.getText().toString(),
                        etObsEquipo.getText().toString(),
                        etObsFftt.getText().toString()
                );

                repo.add(r);

                Toast.makeText(this, "Registro agregado", Toast.LENGTH_SHORT).show();

                limpiarCampos(
                        etItem, etNumeroEquipo, etComponente, etSustento, etCantidad,
                        etMarca, etModelo, etSerie, etAnio, etProcedencia,
                        etLote, etAmbiente, etPrecio, etObsEquipo, etObsFftt
                );

            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        btnExportar.setOnClickListener(v -> {
            List<Registro> data = repo.getAll();

            if (data.isEmpty()) {
                Toast.makeText(this, "No hay registros", Toast.LENGTH_SHORT).show();
                return;
            }

            String csv = CsvExporter.toCsv(data);

            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_SUBJECT, "MapeoEquipos.csv");
            intent.putExtra(Intent.EXTRA_TEXT, csv);

            startActivity(Intent.createChooser(intent, "Compartir CSV"));
        });
    }

    private Integer parseIntSafe(String s) {
        try {
            return s.trim().isEmpty() ? null : Integer.parseInt(s);
        } catch (Exception e) {
            return null;
        }
    }

    private void limpiarCampos(EditText... campos) {
        for (EditText c : campos) {
            c.setText("");
        }
    }
}
