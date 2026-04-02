package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvQuestion, tvScore;
    private Button btnOption1, btnOption2, btnOption3, btnReset;

    private String[] questions = {
            "What is the capital of France?",
            "Which planet is known as the Red Planet?",
            "2 + 2 = ?"
    };

    private String[][] options = {
            {"Paris", "London", "Berlin"},
            {"Mars", "Venus", "Jupiter"},
            {"3", "4", "5"}
    };

    private int[] answers = {0, 0, 1}; // index of correct answer in options array

    private int currentQuestion = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvScore = findViewById(R.id.tvScore);
        btnOption1 = findViewById(R.id.btnOption1);
        btnOption2 = findViewById(R.id.btnOption2);
        btnOption3 = findViewById(R.id.btnOption3);
        btnReset = findViewById(R.id.btnReset);

        loadQuestion();

        btnOption1.setOnClickListener(v -> checkAnswer(0));
        btnOption2.setOnClickListener(v -> checkAnswer(1));
        btnOption3.setOnClickListener(v -> checkAnswer(2));

        btnReset.setOnClickListener(v -> resetQuiz());
    }

    private void loadQuestion() {
        if (currentQuestion < questions.length) {
            tvQuestion.setText(questions[currentQuestion]);
            btnOption1.setText(options[currentQuestion][0]);
            btnOption2.setText(options[currentQuestion][1]);
            btnOption3.setText(options[currentQuestion][2]);
        } else {
            Toast.makeText(this, "Quiz Finished! Score: " + score, Toast.LENGTH_LONG).show();
            disableButtons();
        }
    }

    private void checkAnswer(int selectedOption) {
        if (selectedOption == answers[currentQuestion]) {
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
            score++;
            tvScore.setText("Score: " + score);
        } else {
            Toast.makeText(this, "Wrong!", Toast.LENGTH_SHORT).show();
        }
        currentQuestion++;
        loadQuestion();
    }

    private void disableButtons() {
        btnOption1.setEnabled(false);
        btnOption2.setEnabled(false);
        btnOption3.setEnabled(false);
    }

    private void resetQuiz() {
        currentQuestion = 0;
        score = 0;
        tvScore.setText("Score: 0");
        btnOption1.setEnabled(true);
        btnOption2.setEnabled(true);
        btnOption3.setEnabled(true);
        loadQuestion();
    }
}