package com.yixin.sudoku.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 求解结果 DTO，同时作为 API 响应体返回给前端。
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolveResult {
    /** 是否求解成功 */
    private boolean success;
    /** 9×9 棋盘：成功时为完整解，失败时原样返回输入 */
    private int[][] board;
    /** 提示信息（成功/失败原因/错误提示） */
    private String message;
}
