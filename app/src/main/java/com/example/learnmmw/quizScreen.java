package com.example.learnmmw;

import android.content.Intent;
import android.graphics.Color; // Import for Color
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast; // For showing messages

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList; // Using ArrayList for flexibility
import java.util.List;
import java.util.Random;

public class quizScreen extends AppCompatActivity implements View.OnClickListener { // Implement OnClickListener
    private static final String TAG = "quizScreen";

    protected Button button1, button2, button3, button4, submit_button;
    protected TextView textViewQuestion, textViewScore, textViewQuestionNumber; // Renamed for clarity
    protected TextView textViewBackToMain; // For the "Back to Main Menu"

    private List<Questions> questionsList;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private String selectedAnswer = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.d(TAG, "onCreate called");


        textViewQuestion = findViewById(R.id.textView3);
        textViewScore = findViewById(R.id.textView5);
        textViewQuestionNumber = findViewById(R.id.textViewQuestionCount);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        submit_button = findViewById(R.id.submit_button);
        textViewBackToMain = findViewById(R.id.textView6);

        button1.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        submit_button.setOnClickListener(this);


        textViewBackToMain.setOnClickListener(v -> finish());

        loadQuestions();
        displayQuestion();
    }


    private void loadQuestions() {
        int selectedUnit = getIntent().getIntExtra("UNIT_NUMBER", 1); // Default Unit 1
        switch (selectedUnit) {
            case 1:
                questionsList = quizPerUnit.getUnit1Questions();
                break;
            case 2:
                questionsList = quizPerUnit.getUnit2Questions();
                break;
            case 3:
                questionsList = quizPerUnit.getUnit3Questions();
                break;
            case 4:
                questionsList = quizPerUnit.getUnit4Questions();
                break;
            case 5:
                questionsList = quizPerUnit.getUnit5Questions();
                break;
            case 6:
                questionsList = quizPerUnit.getUnit6Questions();
                break;
            case 7:
                questionsList = quizPerUnit.getUnit7Questions();
                break;
            default:
                questionsList = quizPerUnit.getUnit1Questions();
                break;
        }
    }


    private void displayQuestion() {
        if (currentQuestionIndex < questionsList.size()) {
            Questions currentQuestion = questionsList.get(currentQuestionIndex);
            textViewQuestion.setText(currentQuestion.getQuestionText());
            String[] options = currentQuestion.getOptions();
            button1.setText(options[0]);
            button2.setText(options[1]);
            button3.setText(options[2]);
            button4.setText(options[3]);

            textViewScore.setText("Score: " + score);
            // Example: "Question: 1/3"
            textViewQuestionNumber.setText("Question: " + (currentQuestionIndex + 1) + "/" + questionsList.size());
            resetButtonBackgrounds();
            selectedAnswer = ""; // Reset selected answer for the new question
            submit_button.setText("Submit");
        } else {
            // Quiz finished
            showFinalScore();
        }
    }

    private void resetButtonBackgrounds() {
        // Reset to default background or a specific color
        // You might need to define a default button background in your XML or use a drawable
        button1.setBackgroundColor(Color.LTGRAY); // Example default color
        button2.setBackgroundColor(Color.LTGRAY);
        button3.setBackgroundColor(Color.LTGRAY);
        button4.setBackgroundColor(Color.LTGRAY);
    }

    private void highlightSelectedButton(Button selectedButton) {
        resetButtonBackgrounds();
        selectedButton.setBackgroundColor(Color.CYAN); // Example highlight color
    }

    @Override
    public void onClick(View v) {
        // Check which button was clicked for answer options
        if (v.getId() == R.id.button1) {
            selectedAnswer = button1.getText().toString();
            highlightSelectedButton(button1);
        } else if (v.getId() == R.id.button2) {
            selectedAnswer = button2.getText().toString();
            highlightSelectedButton(button2);
        } else if (v.getId() == R.id.button3) {
            selectedAnswer = button3.getText().toString();
            highlightSelectedButton(button3);
        } else if (v.getId() == R.id.button4) {
            selectedAnswer = button4.getText().toString();
            highlightSelectedButton(button4);
        } else if (v.getId() == R.id.submit_button) {
            handleSubmit();
        }
    }

    private void handleSubmit() {
        if (selectedAnswer.isEmpty()) {
            Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
            return;
        }

        Questions currentQuestion = questionsList.get(currentQuestionIndex);
        if (currentQuestion.getCorrectAnswer().equals(selectedAnswer)) {
            score += currentQuestion.getPoints();
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Wrong! Correct answer: " + currentQuestion.getCorrectAnswer(), Toast.LENGTH_LONG).show();
        }

        currentQuestionIndex++;
        if (currentQuestionIndex < questionsList.size()) {
            displayQuestion();
        } else {
            showFinalScore();
        }
    }

    private void showFinalScore() {
        textViewQuestion.setText("Quiz Finished!");
        button1.setVisibility(View.GONE);
        button2.setVisibility(View.GONE);
        button3.setVisibility(View.GONE);
        button4.setVisibility(View.GONE);
        submit_button.setText(View.GONE);
        textViewQuestionNumber.setText(""); // Clear question number
        textViewScore.setText("Final Score: " + score + "/" + (questionsList.size() * 10)); // Assuming 10 points per question

        submit_button.setOnClickListener(v -> {
            // Restart quiz or go to main menu
            currentQuestionIndex = 0;
            score = 0;
            selectedAnswer = "";
            button1.setVisibility(View.VISIBLE);
            button2.setVisibility(View.VISIBLE);
            button3.setVisibility(View.VISIBLE);
            button4.setVisibility(View.VISIBLE);
            loadQuestions(); // In case you want to reload/shuffle
            displayQuestion();
        });
    }


    // Lifecycle methods (you can keep your logging if needed)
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


class Questions {
    private final String questionText;
    private final String[] options;
    private final String correctAnswer;
    private final int points;


    public Questions(String questionText, String[] options, String correctAnswer, int points) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.points = points;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public int getPoints() {
        return points;
    }
}
