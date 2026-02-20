package com.example.learnmmw;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class click_image_from_dropdowninput extends AppCompatActivity {
    protected Button back_button;
    TextView tv1;
    TextView tv2;
    TextView title;
    Button back;
    ImageView mainContent;
    ImageView additional;
    Button proceed;

    private static final String TAG = "click_image_from_dropdown";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.click_img_from_dropdown);
        tv1=findViewById(R.id.textView7);
        tv2=findViewById(R.id.textView9);
        title=findViewById(R.id.textView8);
        back_button=findViewById(R.id.back_button);
        mainContent=findViewById(R.id.formula);
        additional=findViewById(R.id.additional);
        back=findViewById(R.id.back_button);
        proceed=findViewById(R.id.proceedButton);

        back.setOnClickListener(v -> finish());
        String pdfFile = getIntent().getStringExtra("pdfFile");
        this.proceed.setOnClickListener(v -> {
            Intent intent = new Intent(this, read_unit1.class);
            intent.putExtra("pdfFile", pdfFile);
            startActivity(intent);
        });
        String title = getIntent().getStringExtra("title");
        this.title.setText(title);
        String description = getIntent().getStringExtra("description");
        String description2 = getIntent().getStringExtra("description2");
        tv1.setText(description);
        tv2.setText(description2);

        int imageRes = getIntent().getIntExtra("imageRes", 0);
        if(imageRes!=0){
            mainContent.setImageResource(imageRes);
        }
        int imageRes2 = getIntent().getIntExtra("imageRes2", 0);
        if(imageRes2!=0){
            additional.setImageResource(imageRes2);
        }

    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop called");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy called");
    }
}