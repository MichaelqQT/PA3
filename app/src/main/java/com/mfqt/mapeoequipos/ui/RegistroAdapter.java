package com.mfqt.mapeoequipos.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mfqt.mapeoequipos.R;
import com.mfqt.mapeoequipos.domain.Registro;

import java.util.ArrayList;
import java.util.List;

public class RegistroAdapter extends RecyclerView.Adapter<RegistroAdapter.ViewHolder> {

    private final List<Registro> lista = new ArrayList<>();

    // Permite actualizar la lista desde la actividad
    public void actualizarLista(List<Registro> nuevaLista) {
        lista.clear();
        lista.addAll(nuevaLista);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registro, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Registro r = lista.get(position);

        int cantidad = (r.cantidad == null) ? 1 : r.cantidad;

        holder.txtLinea1.setText(r.item + " | " + r.componente + " | x" + cantidad);
        holder.txtLinea2.setText("Marca: " + r.marca + " | Modelo: " + r.modelo);
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    // ViewHolder
    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtLinea1, txtLinea2;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtLinea1 = itemView.findViewById(R.id.tvLinea1);
            txtLinea2 = itemView.findViewById(R.id.tvLinea2);
        }
    }
}
