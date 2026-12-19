package Day1;

import java.util.Scanner;

public class NextDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Date:");
        int day = sc.nextInt();

        System.out.println("Enter Month:");
        int month = sc.nextInt();

        System.out.println("Enter Year:");
        int year = sc.nextInt();

        if (year < 1 || month < 1 || month > 12 || day < 1) {
            System.out.println("Invalid Date");
            return;
        }

        int daysInMonth;

        if (month == 1 || month == 3 || month == 5 || month == 7
                || month == 8 || month == 10 || month == 12) {
            daysInMonth = 31;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else {
            boolean leap = (year % 400 == 0)
                    || (year % 4 == 0 && year % 100 != 0);
            daysInMonth = leap ? 29 : 28;
        }

        if (day > daysInMonth) {
            System.out.println("Invalid Date");
            return;
        }

        if (day < daysInMonth) {
            day++;
        } else {
            day = 1;

            if (month < 12) {
                month++;
            } else {
                month = 1;
                year++;
            }
        }

        System.out.println("Next Date: " + day + "-" + month + "-" + year);
    }
}
