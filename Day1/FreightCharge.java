package Day1;

import java.util.Scanner;

public class FreightCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Zone (N/S/E/W):");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.println("Enter Weight:");
        double weight = sc.nextDouble();

        if (weight < 0) {
            System.out.println("Invalid Weight");
            return;
        }

        System.out.println("Is Hazardous (true/false):");
        boolean hazardous = sc.nextBoolean();

        System.out.println("Is Priority (true/false):");
        boolean priority = sc.nextBoolean();

        double rate = 0;
        if (zone == 'N') {
            rate = 12;
        } else if (zone == 'S') {
            rate = 15;
        } else if (zone == 'E') {
            rate = 18;
        } else if (zone == 'W') {
            rate = 14;
        } else {
            System.out.println("Invalid Zone");
            return;
        }

        double baseCharge = weight * rate;
        double heavyFee = weight > 50 ? baseCharge * 0.10 : 0;
        double hazardFee = hazardous ? 500 : 0;

        double subtotal = baseCharge + heavyFee + hazardFee;
        double priorityFee = priority ? subtotal * 0.25 : 0;
        double total = subtotal + priorityFee;

        System.out.printf("Zone Base Charge: %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%): %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee: %.2f%n", hazardFee);
        System.out.printf("Priority Fee (25%%): %.2f%n", priorityFee);
        System.out.printf("Total Freight Charge: %.2f%n", total);
    }
}
