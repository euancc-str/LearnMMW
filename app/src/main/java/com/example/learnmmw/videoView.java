package com.example.learnmmw;

import android.os.Bundle;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class videoView extends AppCompatActivity {
    TextView tv;
    VideoView videoView;
    Button b;
    int currentPosition = 0;
    String videoFile;
    String text;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_viewing);

        videoView = findViewById(R.id.videoView);
        tv = findViewById(R.id.textView9);
        b = findViewById(R.id.topRightButton);

        b.setOnClickListener(v -> finish());

        // Get intent extras
        videoFile = getIntent().getStringExtra("videoFile");
        text = getIntent().getStringExtra("text");
        tv.setText(text);

        // Media controller
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        // Video path
        videoView.setVideoPath("android.resource://" + getPackageName() + "/raw/" + videoFile);

        if (savedInstanceState != null) {
            currentPosition = savedInstanceState.getInt("currentPosition", 0);
        }

        videoView.setOnPreparedListener(mp -> {
            mp.setOnSeekCompleteListener(m -> videoView.start());
            videoView.seekTo(currentPosition);
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("currentPosition", videoView.getCurrentPosition());
    }

    @Override
    protected void onPause() {
        super.onPause();
        currentPosition = videoView.getCurrentPosition();
        videoView.pause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        videoView.seekTo(currentPosition);
    }
}
