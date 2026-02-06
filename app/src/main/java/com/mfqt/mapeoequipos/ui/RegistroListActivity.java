package com.mfqt.mapeoequipos.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mfqt.mapeoequipos.R;
import com.mfqt.mapeoequipos.adapter.RegistroAdapter;
import com.mfqt.mapeoequipos.data.RegistroRepository;
import com.mfqt.mapeoequipos.domain.Registro;

import java.util.List;

public class RegistroListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RegistroAdapter adapter;
    private TextView tvCantidad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_list);

        recyclerView = findViewById(R.id.recyclerView);
        tvCantidad = findViewById(R.id.tvCantidad);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new RegistroAdapter();

        // OJO: usamos tu repository real (NO singleton)
        RegistroRepository repo = RegistroRepository.getInstance(getApplicationContext());
        List<Registro> registros = repo.getAll();

        adapter.setRegistros(registros);
        recyclerView.setAdapter(adapter);

        tvCantidad.setText("Registros: " + registros.size());
    }
}
