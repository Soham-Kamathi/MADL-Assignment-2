package com.example.notesy;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    private EditText etTitle, etDesc, etPriority;
    private ImageView ivSelected;
    private Button btnSelectImg, btnSave, btnView;
    private String currentImagePath = "";

    private SensorManager mSensorManager;
    private Sensor mAccelerometer;
    private ShakeDetector mShakeDetector;

    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private static final int REQUEST_IMAGE_PICK = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupSensors();
        setupWorkManager();

        btnSelectImg.setOnClickListener(v -> showImagePickerDialog());
        btnSave.setOnClickListener(v -> saveNote());
        btnView.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, NotesListActivity.class)));
    }

    private void initViews() {
        etTitle = findViewById(R.id.etNoteTitle);
        etDesc = findViewById(R.id.etNoteDescription);
        etPriority = findViewById(R.id.etNotePriority);
        ivSelected = findViewById(R.id.ivSelectedImage);
        btnSelectImg = findViewById(R.id.btnSelectImage);
        btnSave = findViewById(R.id.btnSaveNote);
        btnView = findViewById(R.id.btnViewNotes);
    }

    private void setupSensors() {
        mSensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        mAccelerometer = mSensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        mShakeDetector = new ShakeDetector();
        mShakeDetector.setOnShakeListener(count -> {
            Toast.makeText(this, "Device motion detected", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupWorkManager() {
        PeriodicWorkRequest reminderRequest = new PeriodicWorkRequest.Builder(NoteReminderWorker.class, 15, TimeUnit.MINUTES)
                .build();
        WorkManager.getInstance(this).enqueue(reminderRequest);
    }

    private void showImagePickerDialog() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        Intent pickPhotoIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        
        Intent chooser = Intent.createChooser(pickPhotoIntent, "Choose Image Source");
        chooser.putExtra(Intent.EXTRA_INITIAL_INTENTS, new Intent[]{takePictureIntent});
        startActivityForResult(chooser, REQUEST_IMAGE_PICK);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (data != null && data.getData() != null) {
                // Gallery pick
                Uri selectedImage = data.getData();
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedImage);
                    saveImageToLocal(bitmap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if (data != null && data.getExtras() != null) {
                // Camera capture
                Bitmap bitmap = (Bitmap) data.getExtras().get("data");
                saveImageToLocal(bitmap);
            }
        }
    }

    private void saveImageToLocal(Bitmap bitmap) {
        File folder = new File(getExternalFilesDir(null), "notes_images");
        if (!folder.exists()) folder.mkdirs();

        String fileName = "IMG_" + System.currentTimeMillis() + ".jpg";
        File file = new File(folder, fileName);
        try (FileOutputStream out = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out);
            currentImagePath = file.getAbsolutePath();
            ivSelected.setImageBitmap(bitmap);
            ivSelected.setVisibility(View.VISIBLE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveNote() {
        String title = etTitle.getText().toString().trim();
        String desc = etDesc.getText().toString().trim();
        String priority = etPriority.getText().toString().trim();
        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());

        if (title.isEmpty() || desc.isEmpty()) {
            Toast.makeText(this, "Title and description required", Toast.LENGTH_SHORT).show();
            return;
        }

        Note note = new Note(title, desc, currentImagePath, date, priority);
        DatabaseHelper db = new DatabaseHelper(this);
        long id = db.addNote(note);

        if (id != -1) {
            Toast.makeText(this, "Note Saved!", Toast.LENGTH_SHORT).show();
            clearForm();
        } else {
            Toast.makeText(this, "Error Saving Note", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearForm() {
        etTitle.setText("");
        etDesc.setText("");
        etPriority.setText("");
        ivSelected.setVisibility(View.GONE);
        currentImagePath = "";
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
