package com.example.game2048_nazukin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Button btnPlay = findViewById(R.id.btn_play);
        Button btnScores = findViewById(R.id.btn_scores);
        Button btnExit = findViewById(R.id.btn_exit);

        btnPlay.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, GameActivity.class);
            startActivity(intent);
        });

        btnScores.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, HighScoresActivity.class);
            startActivity(intent);
        });

        btnExit.setOnClickListener(v -> {
            finish();
        });
    }
}

