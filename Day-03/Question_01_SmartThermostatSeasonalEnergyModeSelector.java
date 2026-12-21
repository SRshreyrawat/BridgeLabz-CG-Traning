import java.util.Scanner;

/**
 9. SmartThermostatSeasonalEnergyModeSelector
Scenario
At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius.
In Summer: >28 C triggers 'High Cool', 
23-28 C triggers 'Eco Cool',
<23 C triggers 'Fan Only'.
In Winter: <16 C triggers 'High Heat', 
16-22 C triggers 'Eco Heat', 
>22 C triggers 'Fan Only'.
Determine the active mode for Summer at 26 C and display recommended target temperature.
Season Choice: Branch cleanly on 'S' vs 'W'.
Temp Thresholds: Apply matching cooling/heating bands and display active mode.
Problem Requirement
Select the thermostat operating mode from season letter and indoor temperature.
Sample Input
Season: 'S' (Summer) | Room Temp: 26 C
Sample Output
Season: Summer | Temp: 26 C -> Mode: Eco Cool
 */

public class Question_01_SmartThermostatSeasonalEnergyModeSelector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String season = sc.nextLine();
        int roomTemperature = sc.nextInt();
        switch (season) {
            case "S":
                if (roomTemperature> 28) {
                    System.out.println("High Cool");
                    
                }
                else if(roomTemperature>23 && roomTemperature<=28){
                    System.out.println("Eco Cool");
                }
                else if(roomTemperature<23){
                    System.out.println("Fan Only");
                }
                break;
            case "D":
                if (roomTemperature<16) {
                    System.out.println("High Heat");

                }
                else if (roomTemperature>=16 && roomTemperature<=22) {
                    System.out.println("Eco Heat");
                }
                else{
                    System.out.println("Fan Only");
                }
                break;
                
            default:
                break;
        }

    }
    
}
