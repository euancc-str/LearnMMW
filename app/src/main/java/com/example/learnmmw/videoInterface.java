package com.example.learnmmw;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class videoInterface extends AppCompatActivity {
    ImageView vid1;
    ImageView vid2;
    ImageView vid3;
    ImageView url1;
    ImageView url2;
    ImageView url3;
    ImageView url2B;
    ImageView url4;
    ImageView url5;
    ImageView url6;
    ImageView url7;
    Button back_button;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.video_interface);
        clickSound = MediaPlayer.create(this, R.raw.click2);

        vid1 = findViewById(R.id.unit1vid);
        vid2 = findViewById(R.id.unit2vid);
        vid3 = findViewById(R.id.unit3vid);
        url1 = findViewById(R.id.unit1url);
        url2 = findViewById(R.id.unit2url);
        url2B  = findViewById(R.id.unit2url2);
        url3 = findViewById(R.id.unit3url);
        url4 = findViewById(R.id.unit4url);
        url5 = findViewById(R.id.unit5url);
        url6 = findViewById(R.id.unit6url);
        url7 = findViewById(R.id.unit7url);



        url1.setOnClickListener(view -> {
            playClickSound();
            showConfirmationDialog("https://youtu.be/NVRF_9tb__o?si=Sf_XU7TTQtjaI62N");
        });

        url2.setOnClickListener(view -> {
            playClickSound();
            showConfirmationDialog("https://youtu.be/F2oNGxAKutg?si=sL2AQz_z4T4OmDOf");
        });
        url2B.setOnClickListener(view -> {
            playClickSound();
            showConfirmationDialog("https://youtu.be/F2oNGxAKutg?si=sL2AQz_z4T4OmDOf");
        });
        url3.setOnClickListener(view -> {
            playClickSound();
            showConfirmationDialog("https://youtu.be/qbyBlZhC8Ds?si=Dz9pwlUC7VdrDOkI");
        });
        url4.setOnClickListener(v-> {
            playClickSound();
            showConfirmationDialog("https://youtu.be/U2nU1TRjdTs?si=YpPw8cSFtx2-pRP1");
        });
        url5.setOnClickListener(v-> {
            playClickSound();
            showConfirmationDialog("https://youtu.be/5rUVYWfZOb8?si=lryTD46gKTNdWhjk");
        });
        url6.setOnClickListener(v-> {
            playClickSound();
            showConfirmationDialog("https://youtu.be/kn83BA7cRNM?si=5OTB-s3onOjb3Xj2");

        });
        url7.setOnClickListener(v-> {
            playClickSound();
            showConfirmationDialog("https://youtu.be/JgvjMYLR_Ns?si=Q8-RQOVtLWp_BTjr");
        });

        back_button = findViewById(R.id.button);
        back_button.setOnClickListener(view -> {
            Intent intent = new Intent(videoInterface.this, MainActivity.class);
            startActivity(intent);
        });

        vid1.setOnClickListener(view -> {
            playClickSound();
            Intent intent = new Intent(videoInterface.this, videoView.class);
            intent.putExtra("videoFile", "videoplayback");
            intent.putExtra("text", "Unit 1");
            startActivity(intent);
        });
        vid2.setOnClickListener( v -> {
            playClickSound();
            Intent intent = new Intent(videoInterface.this, videoView.class);
            intent.putExtra("videoFile", "unittwo");
            intent.putExtra("text", "Unit 2");
            startActivity(intent);
        });
        vid3.setOnClickListener(v -> {
            playClickSound();
            Intent intent = new Intent(videoInterface.this, videoView.class);
            intent.putExtra("videoFile", "relation");
            intent.putExtra("text", "Unit 3");
            startActivity(intent);
        });

    }
    private void showConfirmationDialog(String url) {
        new AlertDialog.Builder(this)
                .setTitle("Open Link")
                .setMessage("Are you sure you want to open this link?\n" + url)
                .setPositiveButton("Yes", (dialog, which) -> {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    startActivity(i);
                })
                .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                .show();
    }


    private MediaPlayer clickSound;
    private void playClickSound() {
        if (clickSound != null) {
            clickSound.start();
        }
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (clickSound != null) {
            clickSound.release();
            clickSound = null;
        }
    }




}
