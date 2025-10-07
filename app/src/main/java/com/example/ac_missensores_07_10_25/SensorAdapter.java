package com.example.ac_missensores_07_10_25;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.SensorViewHolder> {

    private List<Sensor> listaSensores;

    public SensorAdapter(List<Sensor> listaSensores) {
        this.listaSensores = listaSensores;
    }

    @NonNull
    @Override
    public SensorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sensor, parent, false);
        return new SensorViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull SensorViewHolder holder, int position) {
        Sensor sensor = listaSensores.get(position);

        holder.tvNombre.setText(sensor.getName());
        holder.tvTipo.setText("Tipo: " + sensor.getStringType());
        holder.tvFabricante.setText("Fabricante: " + sensor.getVendor());
        holder.tvResolucion.setText("Resolución: " + sensor.getResolution());
        holder.tvRango.setText("Rango máximo: " + sensor.getMaximumRange());
    }

    @Override
    public int getItemCount() {
        return listaSensores.size();
    }

    static class SensorViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvTipo, tvFabricante, tvResolucion, tvRango;

        public SensorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvTipo = itemView.findViewById(R.id.tvTipo);
            tvFabricante = itemView.findViewById(R.id.tvFabricante);
            tvResolucion = itemView.findViewById(R.id.tvResolucion);
            tvRango = itemView.findViewById(R.id.tvRango);
        }
    }
}
