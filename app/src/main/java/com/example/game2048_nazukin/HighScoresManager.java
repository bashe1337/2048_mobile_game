package com.example.game2048_nazukin;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HighScoresManager {
    private static final String PREFS_NAME = "game2048_scores";
    private static final String SCORES_KEY = "scores_";
    private static final int MAX_SCORES = 10;
    private SharedPreferences prefs;

    public HighScoresManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void saveScore(int score) {
        List<Integer> scores = getAllScores();
        scores.add(score);
        Collections.sort(scores, Collections.reverseOrder());

        while (scores.size() > MAX_SCORES) {
            scores.remove(scores.size() - 1);
        }

        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        for (int i = 0; i < scores.size(); i++) {
            editor.putInt(SCORES_KEY + i, scores.get(i));
        }
        editor.apply();
    }

    public List<Integer> getAllScores() {
        List<Integer> scores = new ArrayList<>();
        for (int i = 0; i < MAX_SCORES; i++) {
            int score = prefs.getInt(SCORES_KEY + i, -1);
            if (score != -1) {
                scores.add(score);
            }
        }
        Collections.sort(scores, Collections.reverseOrder());
        return scores;
    }

    public int getBestScore() {
        List<Integer> scores = getAllScores();
        return scores.isEmpty() ? 0 : scores.get(0);
    }
}

