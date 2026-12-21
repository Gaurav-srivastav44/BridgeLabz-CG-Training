import java.util.*;

public class UniversityEncodingScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks for three subjects (out of 100):");
        System.out.println("Subject 1: ");
        int m1 = sc.nextInt();
        System.out.println("Subject 2: ");
        int m2 = sc.nextInt();
        System.out.println("Subject 3: ");
        int m3 = sc.nextInt();

        double percentage = (m1 + m2 + m3)/3;
        double score = percentage / 10.0;
        String standing;

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%n ", percentage);
        System.out.printf("Score: %.2f%n ", score);
        System.out.println("Standing: " + standing);
    }
}
