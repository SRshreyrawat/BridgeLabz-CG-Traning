/*
StockPriceSingleBuyThenSellBestProfit
Scenario
Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day and sell strictly on a later day to earn the largest single-trade profit possible (or 0 if prices only drop).
Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against the best seen.
1. Buy Before Sell: Always update minimum price seen strictly up to today.
2. Output: Print best profit and buy/sell prices.
Problem Requirement
Find the maximum profit from one buy followed by one later sell across 6 daily prices.
Sample Input


Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
Sample Output

 */

public class Question_04_StockPriceSingleBuyThenSellBestProfit {
    public static void main(String[] args) {
        // Sample Input: Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
        int[] prices = {70, 15, 50, 30, 65, 40};

        int minPrice = prices[0];
        int maxProfit = 0;
        int bestBuyPrice = prices[0];
        int bestSellPrice = prices[0];

        for (int i = 1; i < prices.length; i++) {
            int todayPrice = prices[i];

            // 1. Check potential profit if sold today after buying at the lowest price seen earlier
            int profit = todayPrice - minPrice;
            if (profit > maxProfit) {
                maxProfit = profit;
                bestBuyPrice = minPrice;
                bestSellPrice = todayPrice;
            }

            // 2. Update minimum buying price seen up to today
            if (todayPrice < minPrice) {
                minPrice = todayPrice;
            }
        }

        // Print best profit and buy/sell prices
        if (maxProfit > 0) {
            System.out.println("Best Profit: Rs " + maxProfit + " (Buy at Rs " + bestBuyPrice + ", Sell at Rs " + bestSellPrice + ")");
        } else {
            System.out.println("Best Profit: Rs 0 (No profitable trade)");
        }
    }
}
