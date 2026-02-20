package com.example.learnmmw;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import com.github.barteksc.pdfviewer.PDFView;

public class read_unit1 extends AppCompatActivity {
    PDFView pdfView;
    protected Button backButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_read_unit1);

        pdfView = findViewById(R.id.pdfView);

        String pdfFile = getIntent().getStringExtra("pdfFile");
        backButton = findViewById(R.id.back_button);
        if (pdfFile != null) {
            pdfView.fromAsset(pdfFile)
                    .enableSwipe(true)
                    .swipeHorizontal(false)
                    .load();
        }
        backButton.setOnClickListener(v -> finish());
    }
}
