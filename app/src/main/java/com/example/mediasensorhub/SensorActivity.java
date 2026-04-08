package com.example.mediasensorhub;

import androidx.appcompat.app.AppCompatActivity;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

// We implement SensorEventListener to listen for hardware data changes
public class SensorActivity extends AppCompatActivity implements SensorEventListener {

    // UI Variables
    private TextView accelXTextView, accelYTextView, accelZTextView;
    private TextView lightTextView;
    private TextView proximityTextView;

    // Hardware Sensor Variables
    private SensorManager sensorManager;
    private Sensor accelSensor;
    private Sensor lightSensor;
    private Sensor proximitySensor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sensor);

        // 1. Initialize UI Elements
        accelXTextView = findViewById(R.id.accelXTextView);
        accelYTextView = findViewById(R.id.accelYTextView);
        accelZTextView = findViewById(R.id.accelZTextView);
        lightTextView = findViewById(R.id.lightTextView);
        proximityTextView = findViewById(R.id.proximityTextView);

        // 2. Initialize the Sensor Manager (The boss of all hardware sensors)
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        if (sensorManager != null) {
            // 3. Assign the specific hardware sensors
            accelSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
            proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);
        }

        // Checking if the phone actually has these sensors to prevent crashes
        if (accelSensor == null) {
            Toast.makeText(this, "Accelerometer not found on this device", Toast.LENGTH_SHORT).show();
            accelXTextView.setText("Accelerometer not available");
        }
        if (lightSensor == null) {
            Toast.makeText(this, "Light sensor not found on this device", Toast.LENGTH_SHORT).show();
            lightTextView.setText("Light sensor not available");
        }
        if (proximitySensor == null) {
            Toast.makeText(this, "Proximity sensor not found on this device", Toast.LENGTH_SHORT).show();
            proximityTextView.setText("Proximity sensor not available");
        }
    }

    // This method fires automatically every time the sensor data changes
    @Override
    public void onSensorChanged(SensorEvent event) {
        // Check which sensor triggered the change, then update the UI
        
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            // Accelerometer returns 3 values (X, Y, Z axes)
            accelXTextView.setText("X: " + event.values[0] + " m/s²");
            accelYTextView.setText("Y: " + event.values[1] + " m/s²");
            accelZTextView.setText("Z: " + event.values[2] + " m/s²");
        } 
        else if (event.sensor.getType() == Sensor.TYPE_LIGHT) {
            // Light sensor returns 1 value (Lux)
            lightTextView.setText("Level: " + event.values[0] + " Lux");
        } 
        else if (event.sensor.getType() == Sensor.TYPE_PROXIMITY) {
            // Proximity sensor returns 1 value (Centimeters)
            proximityTextView.setText("Distance: " + event.values[0] + " cm");
        }
    }

    // Required method for SensorEventListener, but we don't need to use it for this app
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Do nothing here
    }

    // When the app is open and on the screen, start listening to the sensors
    @Override
    protected void onResume() {
        super.onResume();
        if (accelSensor != null) {
            sensorManager.registerListener(this, accelSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
        if (lightSensor != null) {
            sensorManager.registerListener(this, lightSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
        if (proximitySensor != null) {
            sensorManager.registerListener(this, proximitySensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    // When the user leaves the app, STOP listening to save battery!
    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }
}