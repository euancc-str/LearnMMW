package com.example.learnmmw;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class testQuiz extends AppCompatActivity {
    private static final String TAG = "testQuiz";
    protected Button button;
    protected Button button2;
    protected Button button3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.quiz_selection);

        button = findViewById(R.id.button9);
        button.setOnClickListener(v -> finish());
        button2 = findViewById(R.id.button6);
        button2.setOnClickListener(v -> {//random
            Intent intent = new Intent(testQuiz.this, randomQuiz.class);
            startActivity(intent);

        });
        button3 = findViewById(R.id.button8);
        button3.setOnClickListener(v -> {
            Intent intent = new Intent(testQuiz.this, testQuizInterface.class);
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