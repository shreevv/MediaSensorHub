package com.example.mediasensorhub;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private ImageView mediaIcon;
    private ImageView sensorIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initializing the views
        mediaIcon = findViewById(R.id.mediaIcon);
        sensorIcon = findViewById(R.id.sensorIcon);

        // Click listener for the Media Player section
        mediaIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Opening Media Player", Toast.LENGTH_SHORT).show();
                
                // Explicit Intent to open MediaActivity (Concept from App9)
                Intent intent = new Intent(MainActivity.this, MediaActivity.class);
                startActivity(intent);
            }
        });

        // Click listener for the Sensor Monitor section
        sensorIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Opening Sensor Monitor", Toast.LENGTH_SHORT).show();
                
                // Explicit Intent to open SensorActivity (Concept from App9)
                Intent intent = new Intent(MainActivity.this, SensorActivity.class);
                startActivity(intent);
            }
        });
    }
}