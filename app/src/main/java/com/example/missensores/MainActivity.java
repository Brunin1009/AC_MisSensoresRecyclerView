package com.example.missensores;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvSensores;
    private Button btnSensores;

    private SensorManager gestorSensores;
    private final List<Sensor> sensores = new ArrayList<>();
    private SensorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvSensores = findViewById(R.id.rvSensores);
        btnSensores = findViewById(R.id.btnSensores);

        // Manager para hacer 2 columnas en vertical
        rvSensores.setLayoutManager(new GridLayoutManager(this, 2));
        rvSensores.setHasFixedSize(true);

        adapter = new SensorAdapter(sensores);
        rvSensores.setAdapter(adapter);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        btnSensores.setOnClickListener(v -> {
            cargarSensores();
            Toast.makeText(this, "Lista actualizada", Toast.LENGTH_SHORT).show();
        });

        // Metodo de carga inicial
        cargarSensores();
    }

    private void cargarSensores() {
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        sensores.clear();
        sensores.addAll(lista);
        adapter.notifyDataSetChanged();
    }
}
