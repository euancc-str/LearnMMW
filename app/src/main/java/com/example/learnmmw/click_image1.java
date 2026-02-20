package com.example.learnmmw;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class click_image1 extends AppCompatActivity {
    private static final String TAG = click_image1.class.getSimpleName();
    protected Button backButton;
    protected Button proceedButton;
    TextView title;
    TextView description;
    ImageView iv;
    String pdfFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.click_image1);

        // Bind UI elements
        backButton = findViewById(R.id.back_button);
        proceedButton = findViewById(R.id.proceedButton);
        iv = findViewById(R.id.topicImg);
        title = findViewById(R.id.title);
        description = findViewById(R.id.description);

        int imageRes = getIntent().getIntExtra("imageRes", 0);
        String titleText = getIntent().getStringExtra("title");
        String descText = getIntent().getStringExtra("description");
        pdfFile = getIntent().getStringExtra("pdfFile");

        if (imageRes != 0) {
            iv.setImageResource(imageRes);
        }
        title.setText(titleText);
        description.setText(descText);

        backButton.setOnClickListener(v -> finish());
        proceedButton.setOnClickListener(view -> {
            Intent intent = new Intent(click_image1.this, read_unit1.class);
            intent.putExtra("pdfFile", pdfFile);
            startActivity(intent);
        });

        Log.d(TAG, "onCreate called");
        Log.d(TAG, "ImageRes: " + imageRes);
        Log.d(TAG, "PDF File: " + pdfFile);
    }
}
