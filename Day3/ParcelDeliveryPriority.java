/*
15. Parcel Delivery Priority Lane Score Assigner
Scenario
Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, 
perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. 
Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.
Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.
1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
2. Tiers: >=80 Urgent, >=40 Fast, <40 Standard.
Problem Requirement
Sum conditional priority points for a shipment and assign its urgency tier.
Sample Input


Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
Sample Output



Priority Score: 90 | Tier: Tier-1 Urgent
 */

import java.util.Scanner;
public class ParcelDeliveryPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Parcel Attributes (fragile, perishable, express) as true/false and distance in km:");

        System.out.println("Fragile (true/false): ");
        boolean fragile =  sc.nextBoolean();
        System.out.println("Perishable (true/false): ");
        boolean perishable =  sc.nextBoolean();
        System.out.println("Express (true/false): ");
        boolean express =  sc.nextBoolean();

        System.out.println("Distance (in km): ");
        int distance = sc.nextInt();

        int point = 0;

        if(fragile) point += 40;
        if(perishable) point += 50;
        if(express) point += 30;
        if(distance > 200) point += 20;

        String tier;
        if(point >= 80) tier = "Tier-1 Urgent";
        else if(point >= 40) tier = "Tier-2 Fast";
        else tier = "Tier-3 Standard";

        System.out.println("Priority Score: " + point + " | Tier: " + tier);

    }
}
