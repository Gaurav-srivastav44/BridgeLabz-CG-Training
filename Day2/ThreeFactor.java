package Day2;

import java.util.*;
public class ThreeFactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter credit:");
        int score = sc.nextInt();
        
        System.out.print("Enter Annual Income: ");
        double annualIncome = sc.nextDouble();

        System.out.println("Enter debit:");
        double debt = sc.nextDouble();


        if(score < 600){
            System.out.println("Loan Decision: Rejected");
        }

        else if(score >= 600 && score <= 749 && debt <= 35 && annualIncome >= 400000){
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        }

        else if(score >= 700 && debt <= 40){
            System.out.println("Loan Decision: Approved (Prime 9.0%)");
        }

        else{
            System.out.println("Loan Decision: Mannual Review");
        }


    }
    
}
