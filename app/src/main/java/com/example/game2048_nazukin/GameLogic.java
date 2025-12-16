package com.example.game2048_nazukin;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameLogic {
    private static final int GRID_SIZE = 4;
    private int[][] grid;
    private int score;
    private boolean gameOver;
    private boolean gameWon;
    private Random random;

    public GameLogic() {
        grid = new int[GRID_SIZE][GRID_SIZE];
        score = 0;
        gameOver = false;
        gameWon = false;
        random = new Random();
        initializeGame();
    }

    private void initializeGame() {
        addNewTile();
        addNewTile();
    }

    private void addNewTile() {
        List<Tile> emptyTiles = getEmptyTiles();
        if (emptyTiles.isEmpty()) return;

        Tile randomTile = emptyTiles.get(random.nextInt(emptyTiles.size()));
        grid[randomTile.row][randomTile.col] = (random.nextInt(10) == 0) ? 4 : 2;
    }

    private List<Tile> getEmptyTiles() {
        List<Tile> emptyTiles = new ArrayList<>();
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (grid[i][j] == 0) {
                    emptyTiles.add(new Tile(i, j));
                }
            }
        }
        return emptyTiles;
    }

    public boolean moveLeft() {
        if (gameOver || gameWon) return false;

        int[][] newGrid = deepCopy(grid);
        for (int i = 0; i < GRID_SIZE; i++) {
            mergeLeft(grid[i]);
        }

        if (!gridsEqual(newGrid, grid)) {
            addNewTile();
            checkGameState();
            return true;
        }
        return false;
    }

    public boolean moveRight() {
        if (gameOver || gameWon) return false;

        rotateRight();
        rotateRight();
        int[][] newGrid = deepCopy(grid);
        for (int i = 0; i < GRID_SIZE; i++) {
            mergeLeft(grid[i]);
        }
        rotateRight();
        rotateRight();

        if (!gridsEqual(newGrid, grid)) {
            addNewTile();
            checkGameState();
            return true;
        }
        return false;
    }

    public boolean moveDown() {
        if (gameOver || gameWon) return false;

        rotateRight();
        int[][] newGrid = deepCopy(grid);
        for (int i = 0; i < GRID_SIZE; i++) {
            mergeLeft(grid[i]);
        }
        rotateLeft();

        if (!gridsEqual(newGrid, grid)) {
            addNewTile();
            checkGameState();
            return true;
        }
        return false;
    }

    public boolean moveUp() {
        if (gameOver || gameWon) return false;

        rotateLeft();
        int[][] newGrid = deepCopy(grid);
        for (int i = 0; i < GRID_SIZE; i++) {
            mergeLeft(grid[i]);
        }
        rotateRight();

        if (!gridsEqual(newGrid, grid)) {
            addNewTile();
            checkGameState();
            return true;
        }
        return false;
    }

    private void mergeLeft(int[] row) {
        int[] temp = new int[GRID_SIZE];
        int index = 0;
        for (int i = 0; i < GRID_SIZE; i++) {
            if (row[i] != 0) {
                temp[index++] = row[i];
            }
        }

        for (int i = 0; i < GRID_SIZE - 1; i++) {
            if (temp[i] != 0 && temp[i] == temp[i + 1]) {
                temp[i] *= 2;
                score += temp[i];
                temp[i + 1] = 0;
            }
        }

        index = 0;
        int[] result = new int[GRID_SIZE];
        for (int i = 0; i < GRID_SIZE; i++) {
            if (temp[i] != 0) {
                result[index++] = temp[i];
            }
        }

        System.arraycopy(result, 0, row, 0, GRID_SIZE);
    }

    private void rotateRight() {
        int[][] newGrid = new int[GRID_SIZE][GRID_SIZE];
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                newGrid[j][GRID_SIZE - 1 - i] = grid[i][j];
            }
        }
        grid = newGrid;
    }

    private void rotateLeft() {
        int[][] newGrid = new int[GRID_SIZE][GRID_SIZE];
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                newGrid[GRID_SIZE - 1 - j][i] = grid[i][j];
            }
        }
        grid = newGrid;
    }

    private void checkGameState() {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (grid[i][j] == 2048) {
                    gameWon = true;
                    return;
                }
            }
        }

        if (getEmptyTiles().isEmpty() && !canMove()) {
            gameOver = true;
        }
    }

    private boolean canMove() {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                int current = grid[i][j];
                if (i < GRID_SIZE - 1 && current == grid[i + 1][j]) return true;
                if (j < GRID_SIZE - 1 && current == grid[i][j + 1]) return true;
            }
        }
        return false;
    }

    private int[][] deepCopy(int[][] original) {
        int[][] copy = new int[GRID_SIZE][GRID_SIZE];
        for (int i = 0; i < GRID_SIZE; i++) {
            System.arraycopy(original[i], 0, copy[i], 0, GRID_SIZE);
        }
        return copy;
    }

    private boolean gridsEqual(int[][] grid1, int[][] grid2) {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (grid1[i][j] != grid2[i][j]) return false;
            }
        }
        return true;
    }

    public int[][] getGrid() {
        return grid;
    }

    public int getScore() {
        return score;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isGameWon() {
        return gameWon;
    }

    public void resetGame() {
        grid = new int[GRID_SIZE][GRID_SIZE];
        score = 0;
        gameOver = false;
        gameWon = false;
        initializeGame();
    }

    private static class Tile {
        int row, col;

        Tile(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
}