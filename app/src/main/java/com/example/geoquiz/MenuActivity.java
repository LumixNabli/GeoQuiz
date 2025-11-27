package com.example.geoquiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private TextView tvLastScore;
    private Button btnPlay;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        tvLastScore = findViewById(R.id.tvLastScore);
        btnPlay = findViewById(R.id.btnPlay);


        int score = GameOverActivity.LAST_SCORE;
        tvLastScore.setText("Dernier score : " + score);


        btnPlay.setOnClickListener(v -> {
            Intent i = new Intent(MenuActivity.this, QuizActivity.class);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();


        tvLastScore.setText("Dernier score : " + GameOverActivity.LAST_SCORE);
    }
}
