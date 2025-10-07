package com.example.missensores;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.SensorVH> {

    private final List<Sensor> data;

    public SensorAdapter(List<Sensor> data) {
        this.data = data;
    }

    static class SensorVH extends RecyclerView.ViewHolder {
        TextView tvName, tvType, tvVendor, tvVersion, tvPower, tvResolution, tvRange, tvMinDelay;

        SensorVH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvType = itemView.findViewById(R.id.tvType);
            tvVendor = itemView.findViewById(R.id.tvVendor);
            tvVersion = itemView.findViewById(R.id.tvVersion);
            tvPower = itemView.findViewById(R.id.tvPower);
            tvResolution = itemView.findViewById(R.id.tvResolution);
            tvRange = itemView.findViewById(R.id.tvRange);
            tvMinDelay = itemView.findViewById(R.id.tvMinDelay);
        }
    }

    @NonNull
    @Override
    public SensorVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sensor, parent, false);
        return new SensorVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull SensorVH h, int position) {
        Sensor s = data.get(position);

        String typeStr = s.getStringType() != null ? s.getStringType() : typeToString(s.getType());

        h.tvName.setText(s.getName()); // nombre del sensor
        h.tvType.setText("Tipo: " + typeStr);
        h.tvVendor.setText("Vendor: " + s.getVendor());
        h.tvVersion.setText("Versión: " + s.getVersion());
        h.tvPower.setText("Power: " + s.getPower() + " mA");
        h.tvResolution.setText("Resolución: " + s.getResolution());
        h.tvRange.setText("Rango máx.: " + s.getMaximumRange());
        h.tvMinDelay.setText("Min delay: " + (s.getMinDelay() == 0 ? "on-change" : s.getMinDelay() + " μs"));
    }

    @Override
    public int getItemCount() { return data.size(); }

    // Fallback simple si getStringType() no está disponible en algún dispositivo
    private String typeToString(int type) {
        switch (type) {
            case Sensor.TYPE_ACCELEROMETER: return "ACCELEROMETER";
            case Sensor.TYPE_GYROSCOPE: return "GYROSCOPE";
            case Sensor.TYPE_MAGNETIC_FIELD: return "MAGNETIC_FIELD";
            case Sensor.TYPE_GRAVITY: return "GRAVITY";
            case Sensor.TYPE_LINEAR_ACCELERATION: return "LINEAR_ACCELERATION";
            case Sensor.TYPE_PRESSURE: return "PRESSURE";
            case Sensor.TYPE_PROXIMITY: return "PROXIMITY";
            case Sensor.TYPE_AMBIENT_TEMPERATURE: return "AMBIENT_TEMPERATURE";
            case Sensor.TYPE_LIGHT: return "LIGHT";
            case Sensor.TYPE_RELATIVE_HUMIDITY: return "RELATIVE_HUMIDITY";
            default: return "TYPE_" + type;
        }
    }
}
