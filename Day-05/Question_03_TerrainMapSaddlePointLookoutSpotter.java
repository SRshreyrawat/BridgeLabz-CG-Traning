/*
3.TerrainMapSaddlePointLookoutSpotter
Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
1. Dual Condition: Cell must be minimum in its row and maximum in its column.
2. Output: Print the value and 1-based row/column position.
Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
Sample Input
Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
Sample Output:
Saddle Point: 15 at (Row 3, Col 1)
 */

public class Question_03_TerrainMapSaddlePointLookoutSpotter {
    public static void main(String[] args) {
        // Sample Input: Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
        int[][] grid = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int rows = grid.length;
        int cols = grid[0].length;
        boolean found = false;

        for (int i = 0; i < rows; i++) {
            // Step 1: Find the minimum value and its column index in the current row
            int rowMin = grid[i][0];
            int minColIndex = 0;

            for (int j = 1; j < cols; j++) {
                if (grid[i][j] < rowMin) {
                    rowMin = grid[i][j];
                    minColIndex = j;
                }
            }

            // Step 2: Check if rowMin is the maximum value in its column
            boolean isColMax = true;
            for (int k = 0; k < rows; k++) {
                if (grid[k][minColIndex] > rowMin) {
                    isColMax = false;
                    break;
                }
            }

            // Step 3: If both conditions hold, print value and 1-based position
            if (isColMax) {
                System.out.println("Saddle Point: " + rowMin + " at (Row " + (i + 1) + ", Col " + (minColIndex + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No saddle point found.");
        }
    }
}
