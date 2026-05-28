package com.yixin.sudoku.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolveResult {
    private boolean success;
    private int[][] board;
    private String message;
}
