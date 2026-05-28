package com.yixin.sudoku.service;

import org.springframework.stereotype.Service;

/**
 * 数独求解器，基于回溯算法（Backtracking）。
 * <p>
 * 核心思路：将数独看作一个约束满足问题，DFS 遍历所有可能的数字组合。
 * 每步选择一个空格，尝试填入 1~9，满足行/列/宫约束后递归下一格；
 * 若遇到死路则回退（回溯），直到填满整个棋盘或判定无解。
 * <p>
 * 优化：由于 9×9 数独的搜索空间有上界 9^81，实际会因约束剪枝大幅缩小。
 * 现代 CPU 在 9×9 规模上毫秒级即可完成求解，无需更复杂的 Dancing Links。
 */
@Service
public class SudokuSolver {

    /** 数独标准尺寸 */
    private static final int SIZE = 9;
    /** 空单元格标记 */
    private static final int EMPTY = 0;

    /**
     * 求解数独，返回填满的棋盘。
     *
     * @param board 9×9 原始棋盘，0 表示空格
     * @return 求解后的棋盘，无解返回 null
     */
    public int[][] solve(int[][] board) {
        if (board == null || board.length != SIZE) {
            return null;
        }
        // 在副本上求解，避免污染原始数据
        int[][] copy = deepCopy(board);
        if (backtrack(copy)) {
            return copy;
        }
        return null;
    }

    /**
     * 校验初始盘面的有效性：同一行、列、宫内不得出现重复数字。
     * <p>
     * 通过临时移除再放回来判断每个已填格是否违反规则，
     * 而不是维护三个 boolean 数组——代码更直观但稍慢。
     * 对 9×9 规模来说这个开销可忽略。
     */
    public boolean isValidInitial(int[][] board) {
        if (board == null || board.length != SIZE) {
            return false;
        }
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (board[r][c] != EMPTY) {
                    int val = board[r][c];
                    // 暂时将该格置空，检查该数字是否能合法放置
                    board[r][c] = EMPTY;
                    if (!isValidPlacement(board, r, c, val)) {
                        board[r][c] = val; // 恢复后返回
                        return false;
                    }
                    board[r][c] = val; // 恢复
                }
            }
        }
        return true;
    }

    /**
     * DFS 回溯搜索核心。
     * <p>
     * 按行优先顺序寻找第一个空格，尝试 1~9 每个合法数字，
     * 放入后递归求解剩余棋盘。若递归返回 true 则找到解，
     * 若所有数字均失败则回退（置空），返回 false 触发上层回溯。
     *
     * @return true 表示找到完整解
     */
    private boolean backtrack(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == EMPTY) {
                    // 找到第一个空格，尝试填入 1~9
                    for (int num = 1; num <= 9; num++) {
                        if (isValidPlacement(board, row, col, num)) {
                            board[row][col] = num;     // 放入候选数字
                            if (backtrack(board)) {
                                return true;            // 后续递归找到解，向上传递
                            }
                            board[row][col] = EMPTY;    // 回溯：恢复空格
                        }
                    }
                    return false; // 1~9 全失败，触发回溯
                }
            }
        }
        return true; // 无空格，棋盘已完整
    }

    /**
     * 检查在 (row, col) 放入 num 是否合法。
     * 需同时满足三个约束：行不重复、列不重复、3×3 宫内不重复。
     */
    private boolean isValidPlacement(int[][] board, int row, int col, int num) {
        // 同行检查
        for (int c = 0; c < SIZE; c++) {
            if (board[row][c] == num) {
                return false;
            }
        }
        // 同列检查
        for (int r = 0; r < SIZE; r++) {
            if (board[r][col] == num) {
                return false;
            }
        }
        // 同宫检查 — 将行/列坐标映射到 3×3 宫的起始位置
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

    /** 深拷贝棋盘，避免修改原始数据 */
    private int[][] deepCopy(int[][] board) {
        int[][] copy = new int[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) {
            System.arraycopy(board[r], 0, copy[r], 0, SIZE);
        }
        return copy;
    }
}
