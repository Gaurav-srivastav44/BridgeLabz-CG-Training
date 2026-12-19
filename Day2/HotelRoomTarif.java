package Day2;

import java.util.*;
public class HotelRoomTarif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Room Type (S/D/U):");
        char room = sc.next().charAt(0);

        System.out.println("Enter Number of Nights:");
        int nights = sc.nextInt();

        System.out.println("Peak Season (true/false):");
        boolean peak = sc.nextBoolean();

        System.out.println("Weekend (true/false):");
        boolean weekend = sc.nextBoolean();

        System.out.println("Breakfast (true/false):");
        boolean breakfast = sc.nextBoolean();

        double rate = 0;
        if(room == 'S'){
            rate = 2500;
        }
        else if(room == 'D'){
            rate = 4000;
        }
        else if(room == 'U'){
            rate = 7000;
        }
        else{
            System.out.println("Invalid Room Type");
            return;
        }


        if(peak){
            rate += rate * 0.25;
        }

        if(weekend){
            rate = rate + 500;
        }

        if(breakfast){
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.println("Nightly Rate: Rs " + rate);
        System.out.println("Total Bill: Rs " + total);
    }
}
