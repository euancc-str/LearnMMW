package com.example.learnmmw;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class testQuizInterface extends AppCompatActivity {

    private static final String TAG = "readScreen";

    // Declare your buttons
    Button btnUnit1, btnUnit2, btnUnit3, btnUnit4, btnUnit5, btnUnit6, btnUnit7;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_read_screen);

        // Fix window insets (optional)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Log.d(TAG, "onCreate called");

        // Initialize buttons
        btnUnit1 = findViewById(R.id.id_read_unit1_btn);
        btnUnit2 = findViewById(R.id.id_read_unit2_btn);
        btnUnit3 = findViewById(R.id.id_read_unit3_btn);
        btnUnit4 = findViewById(R.id.id_read_unit4_btn);
        btnUnit5 = findViewById(R.id.id_read_unit5_btn);
        btnUnit6 = findViewById(R.id.id_read_unit6_btn);
        btnUnit7 = findViewById(R.id.id_read_unit7_btn);
        btnBack  = findViewById(R.id.id_read_back_btn);

        // Set listeners for each unit button
        btnUnit1.setOnClickListener(v -> openQuiz(1));
        btnUnit2.setOnClickListener(v -> openQuiz(2));
        btnUnit3.setOnClickListener(v -> openQuiz(3));
        btnUnit4.setOnClickListener(v -> openQuiz(4));
        btnUnit5.setOnClickListener(v -> openQuiz(5));
        btnUnit6.setOnClickListener(v -> openQuiz(6));
        btnUnit7.setOnClickListener(v -> openQuiz(7));

        // Back button — just finish current activity
        btnBack.setOnClickListener(v -> finish());
    }

    private void openQuiz(int unitNumber) {
        Intent intent = new Intent(testQuizInterface.this, quizScreen.class);
        intent.putExtra("UNIT_NUMBER", unitNumber);
        startActivity(intent);
    }

    // Optional: logs for debugging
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
