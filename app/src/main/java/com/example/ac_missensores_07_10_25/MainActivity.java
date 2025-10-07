package com.example.ac_missensores_07_10_25;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerSensores;
    private Button btnActualizar;
    private SensorManager gestorSensores;
    private SensorAdapter adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerSensores = findViewById(R.id.recyclerSensores);
        btnActualizar = findViewById(R.id.btnActualizar);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        recyclerSensores.setLayoutManager(new GridLayoutManager(this, 2));

        cargarSensores();

        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cargarSensores();
                Toast.makeText(MainActivity.this, "Lista actualizada", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cargarSensores() {
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        adaptador = new SensorAdapter(lista);
        recyclerSensores.setAdapter(adaptador);
    }
}
