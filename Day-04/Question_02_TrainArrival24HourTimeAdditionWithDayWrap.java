/*
TrainArrival24-HourTimeAdditionWithDayWrap
Scenario
Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
1. Convert to Total Minutes: (hour * 60 + minute) + duration.
2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
Problem Requirement
Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
Sample Input


Departure: 22:45 | Travel Duration: 195 minutes
Sample Output


Arrival Time: 02:00 (+1 day)
 */

import java.util.Scanner;

public class Question_02_TrainArrival24HourTimeAdditionWithDayWrap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();

        // CONVERT INTO TOTAL TIME IN SINGLE UNIT i.e MINUTES
        int totalMinutes = (hour*60)+minute+duration;

        // IN 24HOUR TOTAL MINUTES IS 1440min.
        // CALCULATE THE NO OF DAYS.
        int dayAhead = totalMinutes/1440;
        // REMAINING TIME LEFT AFTER COMPELETE DAY
        int remainingMinutes = totalMinutes%1440;

        // CALCULATE TOTAL OF HOUR ON DATE OF ARRIVAL
        int arrivalHour = remainingMinutes/60;
        // CALCULATE THE MINUTE AFTER HOUR SO THAT EXACT TIME WE SHOULD KNOW
        int arrivalMinute = remainingMinutes%60;
        
         if (dayAhead > 0) {
            String dayLabel = (dayAhead == 1) ? "day" : "days";
            System.out.printf("Arrival Time: %02d:%02d (+%d %s)%n", 
                              arrivalHour, arrivalMinute, dayAhead, dayLabel);
        } else {
            System.out.printf("Arrival Time: %02d:%02d%n", 
                              arrivalHour, arrivalMinute);
        }
    }
}
