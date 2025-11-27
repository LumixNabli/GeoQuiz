package com.example.geoquiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class GameOverActivity extends AppCompatActivity {

    public static int LAST_SCORE = 0;

    private TextView tvFinalScore;
    private Button btnReplay, btnQuit;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_over);

        tvFinalScore = findViewById(R.id.tvFinalScore);
        btnReplay = findViewById(R.id.btnReplay);
        btnQuit = findViewById(R.id.btnQuit);


        int score = getIntent().getIntExtra("SCORE_FINAL", 0);

        LAST_SCORE = score;


        tvFinalScore.setText("Score : " + score);


        btnReplay.setOnClickListener(v -> {
            Intent i = new Intent(GameOverActivity.this, QuizActivity.class);
            startActivity(i);
            finish();
        });


        btnQuit.setOnClickListener(v -> {
            Intent i = new Intent(GameOverActivity.this, MenuActivity.class);
            startActivity(i);
            finish();
        });
    }
}
