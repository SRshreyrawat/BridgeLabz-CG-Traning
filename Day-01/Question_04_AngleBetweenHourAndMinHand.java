import java.util.Scanner;

public class Question_04_AngleBetweenHourAndMinHand {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        double angle = Math.abs(30 * (hour % 12) - 5.5 * minute);
        angle = Math.min(angle, 360 - angle);
        System.out.println("Angle betwwen hour and min hand: "+ angle);
    }
}
