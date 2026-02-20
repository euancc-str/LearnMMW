package com.example.learnmmw;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class readScreen extends AppCompatActivity {
    protected Button u1_btn;
    protected Button u2_btn;
    protected Button u3_btn;
    protected Button u4_btn;
    protected Button u5_btn;
    protected Button u6_btn;
    protected Button u7_btn;
    protected Button u8_btn;
    protected Button backButton;

    private static final String TAG = "readScreen";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_read_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        backButton = findViewById(R.id.id_read_back_btn);
        backButton.setOnClickListener(view -> {
            Intent intent = new Intent(readScreen.this, MainActivity.class);
            startActivity(intent);
        });
        u1_btn=findViewById(R.id.id_read_unit1_btn);

        u1_btn.setOnClickListener(view -> {
            Intent intent=new Intent(readScreen.this,imgToPdf.class);
            startActivity(intent);
        });

        u2_btn=findViewById(R.id.id_read_unit2_btn);
        u2_btn.setOnClickListener(view -> {
            Intent intent=new Intent(readScreen.this,read_unit2.class);
            startActivity(intent);
        });
        u3_btn=findViewById(R.id.id_read_unit3_btn);
        u3_btn.setOnClickListener(view -> {
            Intent intent=new Intent(readScreen.this,read_unit3.class);
            startActivity(intent);
        });

        u4_btn=findViewById(R.id.id_read_unit4_btn);
        u4_btn.setOnClickListener(view -> {
            Intent intent = new Intent(readScreen.this, read_unit4.class);
            startActivity(intent);
        });

        u5_btn=findViewById(R.id.id_read_unit5_btn);
        u5_btn.setOnClickListener(view -> {
            Intent intent=new Intent(readScreen.this,read_unit5.class);
            startActivity(intent);
        });

        u6_btn = findViewById(R.id.id_read_unit6_btn);
        u6_btn.setOnClickListener(view -> {
            Intent intent = new Intent(readScreen.this, read_unit6.class);
            startActivity(intent);
        });

        u7_btn = findViewById(R.id.id_read_unit7_btn);
        u7_btn.setOnClickListener(view -> {
            Intent intent = new Intent(readScreen.this, read_unit7.class);
            startActivity(intent);
        });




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