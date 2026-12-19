package Day1;

import java.util.Scanner;

public class AnnualIncomeTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Annual Taxable Income:");
        double income = sc.nextDouble();

        if (income < 0) {
            System.out.println("Invalid Income");
            return;
        }

        double tax = 0;

        if (income > 300000) {
            double amount = Math.min(income, 700000) - 300000;
            tax = tax + amount * 0.05;
        }

        if (income > 700000) {
            double amount = Math.min(income, 1200000) - 700000;
            tax = tax + amount * 0.10;
        }

        if (income > 1200000) {
            tax = tax + (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double takeHome = income - totalTax;

        System.out.printf("Base Tax: %.2f%n", tax);
        System.out.printf("Cess (4%%): %.2f%n", cess);
        System.out.printf("Total Tax: %.2f%n", totalTax);
        System.out.printf("Take Home: %.2f%n", takeHome);
    }
}
