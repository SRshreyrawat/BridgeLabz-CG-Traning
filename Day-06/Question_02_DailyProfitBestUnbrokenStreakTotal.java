/**
 5. DailyProfitBestUnbrokenStreakTotal
Scenario
Shop owner Harish records daily net profit/loss across 8 bumpy days: [-2, 1, -3, 4, -1, 2, 1, -5] hundreds. He wants to know the highest combined total earned across any single unbroken run of consecutive days.
Track current streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.
1. Extend or Restart: Choose max(current day alone, running streak + current day).
2. Peak Total: Save and print the maximum unbroken streak total.
Problem Requirement
Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
Sample Input


Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
Sample Output


Best Unbroken Streak Total: 6
 */

public class Question_02_DailyProfitBestUnbrokenStreakTotal {
    public static void main(String[] args) {
        // Sample Input: Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
        int[] dailyProfit = {-2, 1, -3, 4, -1, 2, 1, -5};

        int currentStreak = dailyProfit[0];
        int bestStreak = dailyProfit[0];

        for (int i = 1; i < dailyProfit.length; i++) {
            // 1. Extend or Restart: choose max(current day alone, running streak + current day)
            currentStreak = Math.max(dailyProfit[i], currentStreak + dailyProfit[i]);

            // 2. Peak Total: update the all-time best streak
            if (currentStreak > bestStreak) {
                bestStreak = currentStreak;
            }
        }

        // Print output matching the sample format
        System.out.println("Best Unbroken Streak Total: " + bestStreak);
    }
}
