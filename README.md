# 数独求解器 (Sudoku Solver)

基于 **Spring Boot + Thymeleaf + Bootstrap** 的 9×9 数独在线求解工具，使用回溯算法实现毫秒级破解。

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 1.8 | 运行环境 |
| Spring Boot | 2.7.18 | Web 框架 |
| Thymeleaf | — | 模板引擎（SSR） |
| Bootstrap | 5.1.3 | 前端样式（CDN） |
| Maven | 3.x | 项目构建 |

## 快速开始

```bash
# 克隆项目
git clone https://github.com/luoyi063098/sudoku-solver.git
cd sudoku-solver

# 启动（默认端口 8080）
mvn spring-boot:run
```

浏览器打开 `http://localhost:8080` 即可使用。

## 功能说明

- **数独求解** — 在 9×9 网格中输入已知数字（空格留空），点击「求解」一键破解
- **合法校验** — 自动检测行、列、3×3 宫内是否有重复数字，拒绝非法输入
- **视觉区分** — 用户输入的数字显示蓝色，求解出的数字显示绿色
- **键盘操作** — 支持方向键导航、Backspace 回退删除
- **示例加载** — 内置经典数独题目，点击「示例」一键加载体验

## 算法原理

采用**回溯法（Backtracking）**求解，本质是带剪枝的深度优先搜索：

1. 按行优先顺序找到第一个空格
2. 尝试填入 1~9，跳过不满足约束的数字（行/列/宫不能重复）
3. 填入后递归求解剩余棋盘
4. 若后续无解则回退——将当前格恢复为空格，尝试下一个数字
5. 填满 81 格即找到解；1~9 全部失败则判定无解

回溯法在 9×9 规模上足够高效，正常难度题目在毫秒级完成。如果需要求解更大规模的数独变体（如 16×16），可考虑将算法替换为 **Dancing Links（DLX）**。

```
求解流程示意：
┌──────────┐    找到空格     ┌──────────┐    尝试 num=1~9   ┌──────────┐
│  当前棋盘  │ ────────────→ │ 填入候选数  │ ──────────────→ │ 递归下一格  │
└──────────┘                └──────────┘                  └──────────┘
                                                              │
                                              1~9 全失败       │ 找到解
                                                 ↓             ↓
                                          ┌──────────┐   ┌──────────┐
                                          │ 回溯（置空）│   │  返回解   │
                                          └──────────┘   └──────────┘
```

## API 接口

### POST /api/sudoku/solve

请求体：9×9 二维数组，已知数字填实际值，空格填 `0`

```json
[[5,3,0,0,7,0,0,0,0],
 [6,0,0,1,9,5,0,0,0],
 [0,9,8,0,0,0,0,6,0],
 [8,0,0,0,6,0,0,0,3],
 [4,0,0,8,0,3,0,0,1],
 [7,0,0,0,2,0,0,0,6],
 [0,6,0,0,0,0,2,8,0],
 [0,0,0,4,1,9,0,0,5],
 [0,0,0,0,8,0,0,7,9]]
```

响应：

```json
{
  "success": true,
  "board": [[5,3,4,6,7,8,9,1,2], ...],
  "message": "求解成功"
}
```

错误情况：

```json
{"success": false, "board": [...], "message": "输入数据不合法：同一行、列或宫内有重复数字"}
{"success": false, "board": [...], "message": "该数独无解"}
```

## 项目结构

```
sudoku-solver/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    └── main/
        ├── java/com/yixin/sudoku/
        │   ├── SudokuApplication.java          # Spring Boot 入口
        │   ├── controller/
        │   │   ├── PageController.java         # 首页路由
        │   │   └── SudokuController.java       # 求解 API
        │   ├── service/
        │   │   └── SudokuSolver.java           # 回溯算法核心
        │   └── model/
        │       └── SolveResult.java            # 响应 DTO
        └── resources/
            ├── application.yml                 # 应用配置
            └── templates/
                └── index.html                  # 前端页面
```

## License

MIT
