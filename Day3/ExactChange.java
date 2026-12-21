import java.util.Scanner;

public class ExactChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Paid Amount: ");
        int paid  = sc.nextInt();
        System.out.print("Enter Ticket Fare: ");
        int fare = sc.nextInt();

        int change = paid - fare;
        System.out.println("Change Owed: Rs " + change);

        int n500 = change / 500;
        change %= 500;
        int n200 = change / 200;
        change %= 200;
        int n100 = change / 100;
        change %= 100;
        int n50 = change / 50;
        change %= 50;
        int n20 = change / 20;
        change %= 20;
        int n10 = change / 10;
        change %= 10;
        int n5 = change / 5;
        change %= 5;
        int n2 = change / 2;
        change %= 2;
        int n1 = change / 1;

        System.out.println("500x" + n500 + " | 200x" + n200 + " | 100x" + n100 + 
        "| 50x" + n50 + " | 20x" + n20 + " | 10x" + n10 + " | 5x" + n5 + " | 2x" + n2 + " | 1x" + n1);
    }
    
}
