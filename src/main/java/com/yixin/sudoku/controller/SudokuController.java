package com.yixin.sudoku.controller;

import com.yixin.sudoku.model.SolveResult;
import com.yixin.sudoku.service.SudokuSolver;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/sudoku")
public class SudokuController {

    @Resource
    private SudokuSolver solver;

    /**
     * 数独求解 API。
     * 接收 9×9 JSON 二维数组（0 表示空格），先校验合法性，再调用回溯求解器。
     */
    @PostMapping("/solve")
    public SolveResult solve(@RequestBody int[][] board) {
        if (!solver.isValidInitial(board)) {
            return new SolveResult(false, board, "输入数据不合法：同一行、列或宫内有重复数字");
        }
        int[][] result = solver.solve(board);
        if (result == null) {
            return new SolveResult(false, board, "该数独无解");
        }
        return new SolveResult(true, result, "求解成功");
    }
}
