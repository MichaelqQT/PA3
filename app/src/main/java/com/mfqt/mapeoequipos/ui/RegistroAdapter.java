package com.mfqt.mapeoequipos.adapter;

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

    private List<Registro> registros = new ArrayList<>();

    public void setRegistros(List<Registro> registros) {
        this.registros = registros;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registro, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Registro r = registros.get(position);

        holder.tvLinea1.setText(
                r.item + " - " + r.numeroEquipo
        );

        holder.tvLinea2.setText(
                r.componente + " | " + r.ambiente
        );
    }

    @Override
    public int getItemCount() {
        return registros.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvLinea1;
        TextView tvLinea2;

        ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvLinea1 = itemView.findViewById(R.id.tvLinea1);
            tvLinea2 = itemView.findViewById(R.id.tvLinea2);
        }
    }
}
