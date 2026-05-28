package com.yixin.sudoku.service;

import org.springframework.stereotype.Service;

@Service
public class SudokuSolver {

    private static final int SIZE = 9;
    private static final int EMPTY = 0;

    /**
     * Solve the given Sudoku board.
     * @param board 9x9 grid, 0 means empty
     * @return solved board, or null if no solution
     */
    public int[][] solve(int[][] board) {
        if (board == null || board.length != SIZE) {
            return null;
        }
        int[][] copy = deepCopy(board);
        if (backtrack(copy)) {
            return copy;
        }
        return null;
    }

    /**
     * Validate whether the initial board itself is valid (no duplicate digits).
     */
    public boolean isValidInitial(int[][] board) {
        if (board == null || board.length != SIZE) {
            return false;
        }
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (board[r][c] != EMPTY) {
                    int val = board[r][c];
                    board[r][c] = EMPTY;
                    if (!isValidPlacement(board, r, c, val)) {
                        board[r][c] = val;
                        return false;
                    }
                    board[r][c] = val;
                }
            }
        }
        return true;
    }

    private boolean backtrack(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == EMPTY) {
                    for (int num = 1; num <= 9; num++) {
                        if (isValidPlacement(board, row, col, num)) {
                            board[row][col] = num;
                            if (backtrack(board)) {
                                return true;
                            }
                            board[row][col] = EMPTY;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValidPlacement(int[][] board, int row, int col, int num) {
        // check row
        for (int c = 0; c < SIZE; c++) {
            if (board[row][c] == num) {
                return false;
            }
        }
        // check column
        for (int r = 0; r < SIZE; r++) {
            if (board[r][col] == num) {
                return false;
            }
        }
        // check 3x3 box
        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;
        for (int r = boxRow; r < boxRow + 3; r++) {
            for (int c = boxCol; c < boxCol + 3; c++) {
                if (board[r][c] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    private int[][] deepCopy(int[][] board) {
        int[][] copy = new int[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) {
            System.arraycopy(board[r], 0, copy[r], 0, SIZE);
        }
        return copy;
    }
}
