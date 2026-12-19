/*
 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
Scenario
At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
Problem Requirement
Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
Sample Input
Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
Sample Output
Nightly Rate : Rs 5850.00 3-Night Total: Rs 17550.00
 */

import java.util.Scanner;

public class Question_02_HotelBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String roomType = sc.nextLine();
        int night = sc.nextInt();
        boolean peakSeason = sc.nextBoolean();
        boolean weekend = sc.nextBoolean();
        boolean breakfast = sc.nextBoolean();
        double roomCharge;
        switch (roomType) {
            case "S":
                roomCharge = 2500;
                break;
            case "D":
                roomCharge = 4000;
                break;
            case "U":
                roomCharge = 7000;
                break;

            default:
                roomCharge = 0;
                break;
        }
        if (peakSeason) {
            roomCharge = roomCharge+(0.25*roomCharge);

        }
        if (weekend) {
            roomCharge = roomCharge+ 500;

        }
        if (breakfast) {
            roomCharge = roomCharge + 350;
        }
        System.out.println("Total Bill: "+ night*roomCharge);


    }
}