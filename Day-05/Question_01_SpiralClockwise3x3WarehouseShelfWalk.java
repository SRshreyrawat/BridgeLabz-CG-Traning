
/*
 * 1. SpiralClockwise3x3WarehouseShelfWalk
 * Scenario
 * Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
 * Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
 * 1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
 * 2. Output: Print all 9 visited bin numbers in spiral order.
 * Problem Requirement
 * Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
 * Sample Input
 *
 * Departure / Grid:
 * 3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
 * Sample Output
 *
 * Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
 */

import java.util.Scanner;

public class Question_01_SpiralClockwise3x3WarehouseShelfWalk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take row and column size from user
        System.out.print("Enter row size : r = ");
        int rows = sc.nextInt();

        System.out.print("Enter column size : c = ");
        int column = sc.nextInt();

        System.out.println("Matrix Size: " + rows + "x" + column);

        // Create and fill the matrix with user input
        int[][] matrix = new int[rows][column];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < column; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Set up the 4 boundaries of the matrix
        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = column - 1;

        System.out.print("Spiral Order: [");

        while (top <= bottom && left <= right) {
            // 1. Top row (left to right)
            for (int j = left; j <= right; j++) {
                System.out.print(matrix[top][j]);
                if (!(top == bottom && j == right)) {
                    System.out.print(", ");
                }
            }
            top++;

            // 2. Right column (top to bottom)
            for (int i = top; i <= bottom; i++) {
                System.out.print(matrix[i][right]);
                if (!(i == bottom && left == right)) {
                    System.out.print(", ");
                }
            }
            right--;

            // 3. Bottom row (right to left)
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    System.out.print(matrix[bottom][j]);
                    if (!(top == bottom && j == left)) {
                        System.out.print(", ");
                    }
                }
                bottom--;
            }

            // 4. Left column (bottom to top)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(matrix[i][left]);
                    if (!(i == top && left == right)) {
                        System.out.print(", ");
                    }
                }
                left++;
            }
        }

        System.out.println("]");
        sc.close();
    }
}

