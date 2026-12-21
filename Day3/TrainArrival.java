

/*
14. Train Arrival 24-Hour Time Addition With Day Wrap
Scenario
Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) 
to announce the exact arrival clock time and note how many days later it arrives.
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

public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Departure Time (HH MM): ");
        int Hour = sc.nextInt();
        int Minute = sc.nextInt();

        System.out.print("Enter Travel Duration (minutes): ");
        int Duration = sc.nextInt();

        int TotalMinutes = Hour * 60 + Minute + Duration;
        int DaysAhead = TotalMinutes / 1440;

        int ArrivalHour = (TotalMinutes % 1440) / 60;
        int ArrivalMinute = (TotalMinutes % 1440) % 60;

        if(ArrivalHour < 10) System.out.print("Arrival Time: 0" + ArrivalHour + ":");
        else System.out.print("Arrival Time: " + ArrivalHour + ":");

        if(ArrivalMinute < 10) System.out.print("0" + ArrivalMinute);
        else System.out.print(ArrivalMinute);
        
        System.out.println(" (+" + DaysAhead + " day)" );
    }
}
