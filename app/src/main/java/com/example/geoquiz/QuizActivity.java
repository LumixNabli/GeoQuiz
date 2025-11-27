package com.example.geoquiz;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView question, tvScore, tvTimer;
    private Button btnOpt1, btnOpt2, btnOpt3, btnNext;

    private QuestionDbHelper dbHelper;
    private List<Question> listQuestions;

    private int currentIndex = 0;
    private int score = 0;
    private int selectedAnswer = 0;

    private CountDownTimer timer;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // INIT VIEWS
        tvScore = findViewById(R.id.tvScore);
        tvTimer = findViewById(R.id.tvTimer);
        question = findViewById(R.id.tvQuestion);

        btnOpt1 = findViewById(R.id.btnOption1);
        btnOpt2 = findViewById(R.id.btnOption2);
        btnOpt3 = findViewById(R.id.btnOption3);
        btnNext = findViewById(R.id.btnNext);


        dbHelper = new QuestionDbHelper(this);
        listQuestions = dbHelper.getAllQuestions(dbHelper.getReadableDatabase());


        loadQuestion();

        btnOpt1.setOnClickListener(v -> onOptionSelected(1));
        btnOpt2.setOnClickListener(v -> onOptionSelected(2));
        btnOpt3.setOnClickListener(v -> onOptionSelected(3));

        btnNext.setOnClickListener(v -> nextQuestion());
    }


    private void loadQuestion() {


        selectedAnswer = 0;
        resetButtonsColor();


        startTimer();

        Question q = listQuestions.get(currentIndex);

        question.setText(q.getQuestion());
        btnOpt1.setText(q.getOpt1());
        btnOpt2.setText(q.getOpt2());
        btnOpt3.setText(q.getOpt3());

        tvScore.setText("Score: " + score);
    }


    private void onOptionSelected(int option) {
        selectedAnswer = option;

        resetButtonsColor();

        switch (option) {
            case 1:
                btnOpt1.setBackgroundColor(0xFF03A9F4); // bleu
                break;
            case 2:
                btnOpt2.setBackgroundColor(0xFF03A9F4);
                break;
            case 3:
                btnOpt3.setBackgroundColor(0xFF03A9F4);
                break;
        }
    }

    private void resetButtonsColor() {
        btnOpt1.setBackgroundResource(R.drawable.button_style);
        btnOpt2.setBackgroundResource(R.drawable.button_style);
        btnOpt3.setBackgroundResource(R.drawable.button_style);
    }


    private void nextQuestion() {

        timer.cancel();


        if (selectedAnswer == listQuestions.get(currentIndex).getAnswerIndex()) {
            score++;
        }


        currentIndex++;

        if (currentIndex >= listQuestions.size()) {
            endGame();
        } else {
            loadQuestion();
        }
    }

    private void endGame() {

        Intent i = new Intent(QuizActivity.this, GameOverActivity.class);
        i.putExtra("SCORE_FINAL", score);
        startActivity(i);
        finish();

    }

    private void startTimer() {

        if (timer != null)
            timer.cancel();

        timer = new CountDownTimer(30000, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {
                tvTimer.setText("00:" + (millisUntilFinished / 1000));
            }

            @Override
            public void onFinish() {
                nextQuestion();
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        if (timer != null) timer.cancel();
        super.onDestroy();
    }
}
