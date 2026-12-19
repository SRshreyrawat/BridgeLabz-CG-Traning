/*
 
3. Calendar Next-Day Date Rollover Calculator
Scenario
Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
Year Rollover: December 31 moves to 01-01 of (year + 1).
Problem Requirement
Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
Sample Input
Current Date: 28-02-2024
Sample Output
Next Date: 29-02-2024
 */

import java.util.*;
public class Question_03_calculateNextDay {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int day = sc.nextInt();
            int month = sc.nextInt();
            int year = sc.nextInt();
            if (month < 1 || month > 12) {
                System.out.println("Invalid month.");
                return;

            }
            int calMaxDaysInMonth = getMaxDaysInMonth(month,year);
            if (day<1 || day>calMaxDaysInMonth) {
                return;
            }
            day++;
            if(day>calMaxDaysInMonth){
                day = 1;
                month++;
                if(month>12){
                    month = 1;
                    year++;
                }
            }
            System.out.println("Next Date: " + day + "-"+month+"-"+year);

        }
         private static boolean isLeapYear(int year) {
                 return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
         }
        static int getMaxDaysInMonth(int month,int year){
            
            switch (month) {
            case 2:
                return isLeapYear(year) ? 29 : 28;
            case 4:
                return 30;
            case 6:
                return 30;
            case 9:
                return 30;
            case 11:
                return 30;
            default:
                return 31;
        }
            
          
        }
}
