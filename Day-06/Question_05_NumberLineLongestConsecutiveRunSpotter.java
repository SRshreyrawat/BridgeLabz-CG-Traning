/*
NumberLineLongestConsecutiveRunSpotter
Scenario
Race coordinator Vikram receives mixed finish-badge numbers ([100, 4, 200, 1, 3, 2]) and looks for the length of the longest consecutive whole-number run (here 1, 2, 3, 4 gives length 4).
Sort or inspect neighbors in place and count consecutive +1 steps (ignoring duplicates) to print the longest run length.
1. Ignore Duplicates: Repeated equal values do not break or inflate a streak.
2. Output: Print longest consecutive whole-number sequence length.
Problem Requirement
Find the longest unbroken consecutive whole-number sequence length inside an unsorted list.
Sample Input


Badge Numbers: [100, 4, 200, 1, 3, 2]
Sample Output


Longest Consecutive Run Length: 4
 */

import java.util.Arrays;

public class Question_05_NumberLineLongestConsecutiveRunSpotter {
    public static void main(String[] args) {
        // Sample Input: Badge Numbers: [100, 4, 200, 1, 3, 2]
        int[] badges = {100, 4, 200, 1, 3, 2};

        int longestRun = 0;

        if (badges.length > 0) {
            Arrays.sort(badges); // Sorted: [1, 2, 3, 4, 100, 200]

            int currentRun = 1;
            longestRun = 1;

            for (int i = 1; i < badges.length; i++) {
                // 1. Ignore Duplicates: skip equal values without breaking or inflating the streak
                if (badges[i] == badges[i - 1]) {
                    continue;
                }

                // Extend streak on consecutive +1 step; otherwise reset
                if (badges[i] == badges[i - 1] + 1) {
                    currentRun++;
                } else {
                    currentRun = 1;
                }

                if (currentRun > longestRun) {
                    longestRun = currentRun;
                }
            }
        }

        // 2. Output: Print longest consecutive whole-number sequence length
        System.out.println("Longest Consecutive Run Length: " + longestRun);
    }
}
