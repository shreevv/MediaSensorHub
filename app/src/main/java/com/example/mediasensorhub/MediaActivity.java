package com.example.mediasensorhub;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

public class MediaActivity extends AppCompatActivity {

    private SurfaceView surfaceView;
    private MediaPlayer mediaPlayer;
    private EditText urlEditText;
    private Button openFileButton, openUrlButton;
    private ImageView play, pause, stop, restart;

    private Uri currentMediaUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media);

        surfaceView = findViewById(R.id.surfaceView);
        urlEditText = findViewById(R.id.urlEditText);
        openFileButton = findViewById(R.id.openFileButton);
        openUrlButton = findViewById(R.id.openUrlButton);
        play = findViewById(R.id.play);
        pause = findViewById(R.id.pause);
        stop = findViewById(R.id.stop);
        restart = findViewById(R.id.restart);

        mediaPlayer = new MediaPlayer();

        // Setting up the SurfaceView (Exact concept from your App15)
        surfaceView.setKeepScreenOn(true);
        SurfaceHolder surfaceHolder = surfaceView.getHolder();
        surfaceHolder.addCallback(new SurfaceHolder.Callback() {
            @Override
            public void surfaceCreated(@NonNull SurfaceHolder holder) {
                mediaPlayer.setDisplay(surfaceHolder);
            }

            @Override
            public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) { }

            @Override
            public void surfaceDestroyed(@NonNull SurfaceHolder holder) { }
        });

        // Open File Button Listener (Pick audio from disk)
        openFileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
                intent.setType("audio/*"); 
                startActivityForResult(intent, 1);
            }
        });

        // Open URL Button Listener (Stream video from URL)
        openUrlButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = urlEditText.getText().toString();
                if (url.isEmpty()) {
                    Toast.makeText(MediaActivity.this, "Enter a URL first", Toast.LENGTH_SHORT).show();
                } else {
                    currentMediaUri = Uri.parse(url);
                    loadMedia(currentMediaUri);
                }
            }
        });

        // Play Button Listener
        play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                    mediaPlayer.start();
                    Toast.makeText(MediaActivity.this, "Playing", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Pause Button Listener
        pause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                    Toast.makeText(MediaActivity.this, "Paused", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Stop Button Listener
        stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                    mediaPlayer.reset(); // Reset allows us to load a new file later
                    Toast.makeText(MediaActivity.this, "Stopped", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Restart Button Listener (Concept from App14 SeekBar seeking)
        restart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null) {
                    mediaPlayer.seekTo(0);
                    mediaPlayer.start();
                    Toast.makeText(MediaActivity.this, "Restarted", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // This catches the file we selected from "Open File"
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            currentMediaUri = data.getData();
            loadMedia(currentMediaUri);
        }
    }

    // Helper method to prepare and load media (Exact concept from App14)
    private void loadMedia(Uri uri) {
        try {
            mediaPlayer.reset();
            mediaPlayer.setDataSource(this, uri);
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    Toast.makeText(MediaActivity.this, "Ready to Play", Toast.LENGTH_SHORT).show();
                    mp.start();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error loading media", Toast.LENGTH_SHORT).show();
        }
    }

    // Free up resources when the activity closes (Concept from App18)
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }
}