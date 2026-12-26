/*
 GridRowZeroCleaner (Without Chain Reaction)
Scenario
At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
2. Print: Display all 3 updated rows.
Problem Requirement
Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
Sample Input


Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
Sample Output


[1, 0, 1]
[0, 0, 0]
[1, 0, 1]
 */

import java.util.Arrays;

public class Question_03_GridRowZeroCleaner {
    public static void main(String[] args) {
        // Sample Input: Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
        int[][] grid = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };

        int rows = grid.length;
        int cols = grid[0].length;

        // 1. Two-Pass Rule: Record rows and columns containing an original 0
        boolean[] zeroRows = new boolean[rows];
        boolean[] zeroCols = new boolean[cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 0) {
                    zeroRows[i] = true;
                    zeroCols[j] = true;
                }
            }
        }

        // 2. Second Pass: Apply zeroing cleanly without chain reaction
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (zeroRows[i] || zeroCols[j]) {
                    grid[i][j] = 0;
                }
            }
        }

        // Print all 3 updated rows
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}
