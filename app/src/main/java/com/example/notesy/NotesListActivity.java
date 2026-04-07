package com.example.notesy;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NotesListActivity extends AppCompatActivity {

    private RecyclerView rvNotes;
    private NotesAdapter adapter;
    private DatabaseHelper db;
    private TextView tvNoNotes;

    private SensorManager mSensorManager;
    private Sensor mAccelerometer;
    private ShakeDetector mShakeDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes_list);

        rvNotes = findViewById(R.id.rvNotes);
        tvNoNotes = findViewById(R.id.tvNoNotes);
        db = new DatabaseHelper(this);

        rvNotes.setLayoutManager(new LinearLayoutManager(this));
        loadNotes();

        setupSensors();
    }

    private void setupSensors() {
        mSensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        mAccelerometer = mSensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        mShakeDetector = new ShakeDetector();
        mShakeDetector.setOnShakeListener(count -> {
            Toast.makeText(this, "Device motion detected - Refreshing List", Toast.LENGTH_SHORT).show();
            loadNotes();
        });
    }

    private void loadNotes() {
        List<Note> notes = db.getAllNotes();
        if (notes.isEmpty()) {
            tvNoNotes.setVisibility(View.VISIBLE);
            rvNotes.setVisibility(View.GONE);
        } else {
            tvNoNotes.setVisibility(View.GONE);
            rvNotes.setVisibility(View.VISIBLE);
            adapter = new NotesAdapter(notes);
            rvNotes.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        mSensorManager.registerListener(mShakeDetector, mAccelerometer, SensorManager.SENSOR_DELAY_UI);
    }

    @Override
    protected void onPause() {
        mSensorManager.unregisterListener(mShakeDetector);
        super.onPause();
    }
}
