package com.example.game2048_nazukin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class HighScoresActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_high_scores);

        HighScoresManager scoresManager = new HighScoresManager(this);
        LinearLayout scoresList = findViewById(R.id.scores_list);
        Button btnBack = findViewById(R.id.btn_back_scores);

        List<Integer> scores = scoresManager.getAllScores();

        if (scores.isEmpty()) {
            TextView emptyText = new TextView(this);
            emptyText.setText("Рекордов ещё нет!");
            emptyText.setTextSize(18);
            emptyText.setPadding(20, 20, 20, 20);
            scoresList.addView(emptyText);
        } else {
            for (int i = 0; i < scores.size(); i++) {
                TextView scoreItem = new TextView(this);
                String medal = "";
                if (i == 0) medal = "🥇 ";
                else if (i == 1) medal = "🥈 ";
                else if (i == 2) medal = "🥉 ";

                scoreItem.setText(medal + (i + 1) + ". " + scores.get(i) + " очков");
                scoreItem.setTextSize(20);
                scoreItem.setPadding(20, 15, 20, 15);
                scoreItem.setBackgroundColor(i % 2 == 0 ? 0xFFF0F0F0 : 0xFFFFFFFF);
                scoresList.addView(scoreItem);
            }
        }

        btnBack.setOnClickListener(v -> finish());
    }
}

