package com.example.learnmmw;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    protected ImageButton readBtn;
    protected ImageButton quizBtn;
    protected ImageButton settingsBtn;

    protected ImageButton videosBtn;
    protected Button formulabtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        readBtn=findViewById(R.id.id_read_imgbtn);
        quizBtn=findViewById(R.id.id_quiz_imgbtn);
        settingsBtn=findViewById(R.id.id_settings_imgbtn);

        readBtn.setOnClickListener(view -> {
            Toast.makeText(MainActivity.this, "Read silently!", Toast.LENGTH_SHORT).show();
            Intent intent=new Intent(MainActivity.this,readScreen.class);
            startActivity(intent);
        });

        quizBtn.setOnClickListener(view -> {
            Toast.makeText(MainActivity.this, "Goodluck!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, testQuiz.class);
            startActivity(intent);
        });

        settingsBtn.setOnClickListener(view -> Toast.makeText(MainActivity.this, "Adjust!", Toast.LENGTH_SHORT).show());


        videosBtn = findViewById(R.id.id_videos_imgbtn);
        videosBtn.setOnClickListener(view -> {
            Toast.makeText(MainActivity.this, "Watch!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, videoInterface.class);
            startActivity(intent);
        });

        ImageView iv1 = findViewById(R.id.imageView);
        iv1.setOnClickListener(view -> {
            Animation animFadein = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
            iv1.startAnimation(animFadein);

            Intent intent = new Intent(MainActivity.this, click_image1.class);
            intent.putExtra("imageRes", R.drawable.natureofmath);
            intent.putExtra("title", "Lesson 1: The Nature of Mathematics");
            intent.putExtra("description", "This lesson explores what mathematics really is, and how it connects to the world around us.");
            intent.putExtra("pdfFile","GEC3Lesson1.pdf");
            startActivity(intent);
        });

        ImageView iv2 = findViewById(R.id.imageView2);
        iv2.setOnClickListener(view -> {
            Animation animFadein = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
            iv2.startAnimation(animFadein);

            Intent intent = new Intent(MainActivity.this, click_image1.class);
            intent.putExtra("imageRes", R.drawable.patterns);
            intent.putExtra("pdfFile","GEC3Lesson3.pdf");
            intent.putExtra("title", "Lesson 4: The Nature of Mathematics");
            intent.putExtra("description", "This lesson explores about problem solvings and reasoning");
            startActivity(intent);
        });

        ImageView iv3 = findViewById(R.id.imageView3);
        iv3.setOnClickListener(view -> {
            Animation animFadein = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
            iv3.startAnimation(animFadein);
            Intent intent = new Intent(MainActivity.this, click_image1.class);
            intent.putExtra("imageRes", R.drawable.mathsymbols);
            intent.putExtra("pdfFile","GEC3Lesson2.pdf");
            intent.putExtra("title", "Lesson 2: Mathematical Language and Symbols");
            intent.putExtra("description", "Learn about the symbols used in mathematics.");
            startActivity(intent);
        });

        ImageView functions = findViewById(R.id.functions);
        functions.setOnClickListener(v -> {
            Animation animFadein = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
            functions.startAnimation(animFadein);
            Intent intent = new Intent(MainActivity.this, click_image1.class);
            intent.putExtra("imageRes", R.drawable.functions);
            intent.putExtra("pdfFile","GEC3Lesson2B.pdf");
            intent.putExtra("title", "Lesson 3: The Language of Relations and Functions");
            intent.putExtra("description", "Learn about relations and functions!");
            startActivity(intent);
        });

        ImageView iv4 = findViewById(R.id.math1);
        iv4.setOnClickListener(view -> {
            Animation animFadein = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
            iv4.setAnimation(animFadein);
            Intent intent = new Intent(MainActivity.this, click_image1.class);
            intent.putExtra("imageRes", R.drawable.mathtools);
            intent.putExtra("pdfFile","GEC3Lesson4A.pdf");
            intent.putExtra("title", "Lesson 5: Mathematics as a tool");
            intent.putExtra("description", "Learn about the nature of mathematics.");
            startActivity(intent);
        });

        ImageView iv5 = findViewById(R.id.math2);
        iv5.setOnClickListener(view -> {
            Animation animFadein = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
            iv5.setAnimation(animFadein);
            Intent intent = new Intent(MainActivity.this, click_image1.class);
            intent.putExtra("imageRes", R.drawable.mathtools2);
            intent.putExtra("pdfFile","GEC3Lesson4B.pdf");
            intent.putExtra("title", "Lesson 6: Mathematics as a tool(1)");
            intent.putExtra("description", "Learn about the nature of mathematics.");
            startActivity(intent);
        });

        ImageView iv6 = findViewById(R.id.math3);
        iv6.setOnClickListener(view -> {
            Animation animFadein = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
            iv6.setAnimation(animFadein);
            Intent intent = new Intent(MainActivity.this, click_image1.class);
            intent.putExtra("imageRes", R.drawable.mathtools3);
            intent.putExtra("pdfFile","GEC3Lesson4C.pdf");
            intent.putExtra("title", "Lesson 7: Mathematics as a tool(2)");
            intent.putExtra("description", "Learn about the nature of mathematics");
            startActivity(intent);
        });

        formulabtn = findViewById(R.id.button5);
        formulabtn.setOnClickListener(v-> {
            Intent intent = new Intent(MainActivity.this, dropDown.class);
            startActivity(intent);
        });

    }
    private static final String TAG = MainActivity.class.getSimpleName();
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