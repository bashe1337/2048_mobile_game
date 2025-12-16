package com.example.game2048_nazukin;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GestureDetectorCompat;

public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;
    private HighScoresManager scoresManager;
    private GridLayout gridLayout;
    private TextView scoreText;
    private TextView bestScoreText;
    private GestureDetectorCompat gestureDetector;
    private static final int GRID_SIZE = 4;
    private static final int SWIPE_THRESHOLD = 100;
    private static final int VELOCITY_THRESHOLD = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        gameLogic = new GameLogic();
        scoresManager = new HighScoresManager(this);
        gridLayout = findViewById(R.id.grid_layout);
        scoreText = findViewById(R.id.score_text);
        bestScoreText = findViewById(R.id.best_score_text);
        Button btnBack = findViewById(R.id.btn_back);
        Button btnReset = findViewById(R.id.btn_reset);

        gestureDetector = new GestureDetectorCompat(this, new SwipeGestureListener());

        btnBack.setOnClickListener(v -> finish());

        btnReset.setOnClickListener(v -> {
            gameLogic.resetGame();
            updateUI();
        });

        initializeGrid();
        updateUI();
    }

    private void initializeGrid() {
        gridLayout.removeAllViews();
        gridLayout.setRowCount(GRID_SIZE);
        gridLayout.setColumnCount(GRID_SIZE);

        for (int i = 0; i < GRID_SIZE * GRID_SIZE; i++) {
            TextView tileView = new TextView(this);
            tileView.setLayoutParams(new GridLayout.LayoutParams(
                    GridLayout.spec(i / GRID_SIZE, 1f),
                    GridLayout.spec(i % GRID_SIZE, 1f)
            ));
            tileView.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            tileView.setTextSize(28);
            tileView.setMinHeight(200);
            tileView.setMinWidth(200);
            gridLayout.addView(tileView);
        }
    }

    private void updateUI() {
        int[][] grid = gameLogic.getGrid();

        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                int value = grid[i][j];
                TextView tileView = (TextView) gridLayout.getChildAt(i * GRID_SIZE + j);

                if (value == 0) {
                    tileView.setText("");
                    tileView.setBackgroundColor(0xFFBBADA0);
                } else {
                    tileView.setText(String.valueOf(value));
                    tileView.setBackgroundColor(getTileColor(value));
                    tileView.setTextColor(value < 16 ? 0xFF776E65 : 0xFFF9F6F2);
                }
            }
        }

        scoreText.setText("Очки: " + gameLogic.getScore());
        bestScoreText.setText("Рекорд: " + scoresManager.getBestScore());

        if (gameLogic.isGameWon()) {
            showGameWonDialog();
        } else if (gameLogic.isGameOver()) {
            showGameOverDialog();
        }
    }

    private int getTileColor(int value) {
        switch (value) {
            case 2: return 0xFFEEE4DA;
            case 4: return 0xFFEDE0C8;
            case 8: return 0xFFF2B179;
            case 16: return 0xFFF59563;
            case 32: return 0xFFF67C5F;
            case 64: return 0xFFF65E3B;
            case 128: return 0xFFEDCF72;
            case 256: return 0xFFEDCC61;
            case 512: return 0xFFEDC850;
            case 1024: return 0xFFEDC53F;
            case 2048: return 0xFFEDC22E;
            default: return 0xFF3C3C2F;
        }
    }

    private void showGameWonDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Ты выиграл! 🎉")
                .setMessage("Ты достиг 2048!")
                .setPositiveButton("Продолжить", (dialog, which) -> {
                })
                .setNegativeButton("Новая игра", (dialog, which) -> {
                    gameLogic.resetGame();
                    updateUI();
                })
                .setCancelable(false)
                .show();
    }

    private void showGameOverDialog() {
        int currentScore = gameLogic.getScore();
        scoresManager.saveScore(currentScore);

        new AlertDialog.Builder(this)
                .setTitle("Игра окончена")
                .setMessage("Твой результат: " + currentScore + " очков")
                .setPositiveButton("Новая игра", (dialog, which) -> {
                    gameLogic.resetGame();
                    updateUI();
                })
                .setNegativeButton("Выход", (dialog, which) -> {
                    finish();
                })
                .setCancelable(false)
                .show();
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (gestureDetector.onTouchEvent(event)) {
            return true;
        }
        return super.onTouchEvent(event);
    }

    private class SwipeGestureListener extends GestureDetector.SimpleOnGestureListener {
        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            float diffX = e2.getX() - e1.getX();
            float diffY = e2.getY() - e1.getY();
            float absDiffX = Math.abs(diffX);
            float absDiffY = Math.abs(diffY);

            if (absDiffX > absDiffY) {
                if (absDiffX > SWIPE_THRESHOLD && Math.abs(velocityX) > VELOCITY_THRESHOLD) {
                    if (diffX > 0) {
                        gameLogic.moveRight();
                    } else {
                        gameLogic.moveLeft();
                    }
                    updateUI();
                    return true;
                }
            } else {
                if (absDiffY > SWIPE_THRESHOLD && Math.abs(velocityY) > VELOCITY_THRESHOLD) {
                    if (diffY > 0) {
                        gameLogic.moveDown();
                    } else {
                        gameLogic.moveUp();
                    }
                    updateUI();
                    return true;
                }
            }
            return false;
        }
    }
}
