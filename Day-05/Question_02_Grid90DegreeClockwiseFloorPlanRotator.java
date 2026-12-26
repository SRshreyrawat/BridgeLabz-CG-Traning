/*
 2. Grid90-DegreeClockwiseFloorPlanRotator
Scenario
Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
2. Print: Display all 3 rotated rows.
Problem Requirement
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
Sample Input


Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]
 */

import java.util.Arrays;

public class Question_02_Grid90DegreeClockwiseFloorPlanRotator {
    public static void main(String[] args) {
        // Sample Input: Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = grid.length;

        // Step 1: Transpose (flip across the main diagonal: swap grid[i][j] and grid[j][i])
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        // Step 2: Reverse each row left-to-right
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
            }
        }

        // Print the rotated rows
        System.out.println("Rotated 90 Clockwise:");
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}
