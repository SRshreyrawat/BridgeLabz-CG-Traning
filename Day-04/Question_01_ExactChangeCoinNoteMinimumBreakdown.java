/*
ExactChangeCoin&NoteMinimumBreakdown
Scenario
At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
1. Change Owed: Paid amount minus ticket fare.
2. Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
Problem Requirement
Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
Sample Input


Paid: Rs 2000 | Ticket Fare: Rs 637
Sample Output


Change Owed: Rs 1363
500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1
 */

import java.util.Scanner;

public class Question_01_ExactChangeCoinNoteMinimumBreakdown{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int paid = sc.nextInt();
        int ticketFair = sc.nextInt();
        int changeOwed = sc.nextInt();
        int fiveHundred = 0;
        int twoHundred = 0;
        int hundred = 0;
        int fifty = 0;
        int ten = 0;
        int two = 0;
        int one = 0;
         while(changeOwed%500!=1){
            fiveHundred++;
            
         }
         changeOwed = changeOwed-(500*fiveHundred);
         while (changeOwed%200!=1) {
            twoHundred++;
         }
         changeOwed = changeOwed - (200*twoHundred);
         
        
        System.out.println("change owed: "+ changeOwed);
        
    }
}
