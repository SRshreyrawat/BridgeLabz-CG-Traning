
/*
 4. NumberTrianglePascalRowsBuilder (5 Rows)
Scenario
Math teacher Anita draws 5 symmetrical rows of Pascal's counting triangle on the chalkboard: Row 1 is [1], Row 2 is [1, 1], Row 3 is [1, 2, 1], and every inner entry equals the sum of the two entries directly above it.
Construct all 5 rows neatly and display each row.
1. Outer Edges: Every row starts and ends with 1.
2. Inner Rule: Entry (r, c) equals (r-1, c-1) plus (r-1, c).
Problem Requirement
Generate and print the first 5 rows of Pascal's number triangle.
Sample Input


Rows: 5
Sample Output


1
1 1
1 2 1
1 3 3 1
1 4 6 4 1
 */
public class Question_01_NumberTrianglePascalRowsBuilder {
    public static void main(String[] args) {
        // Sample Input: Rows: 5
        int numRows = 5;
        int[][] triangle = new int[numRows][];

        for (int r = 0; r < numRows; r++) {
            triangle[r] = new int[r + 1];

            // 1. Outer Edges: Every row starts and ends with 1
            triangle[r][0] = 1;
            triangle[r][r] = 1;

            // 2. Inner Rule: Entry (r, c) = (r-1, c-1) + (r-1, c)
            for (int c = 1; c < r; c++) {
                triangle[r][c] = triangle[r - 1][c - 1] + triangle[r - 1][c];
            }
        }

        // Print each row neatly
        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c <= r; c++) {
                System.out.print(triangle[r][c]);
                if (c < r) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}