package com.example.missensores;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listaSensores;
    private Button btnActuaizar;

    //admin de sensores
    private SensorManager gestorSensores;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listaSensores=findViewById(R.id.ListaSensores);
        btnActuaizar=findViewById(R.id.btnSensores);

        //lamar al servicio de sensores
        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        //METODO QUE CARGA L LISTA DE SENSORES DEL DISPOSITIVO

        //cargarSensores();

        btnActuaizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cargarSensores();
                Toast.makeText(MainActivity.this,"Lista actuakizada!!!",Toast.LENGTH_LONG).show();
            }
        });





    }

    private void cargarSensores() {
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        List<String> nombreSensores = new ArrayList<>();

        for (Sensor sensor:lista) {
            nombreSensores.add(sensor.getName());

        }

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                nombreSensores
        );

        listaSensores.setAdapter(adaptador);


    }
}