package Day2;

import java.util.*;

public class QuadraticEquationRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter coefficient");
        System.out.print("Enter a:  ");
        int a = sc.nextInt();

        System.out.print("Enter b:  ");
        int b = sc.nextInt();

        System.out.print("Enter c:  ");
        int c = sc.nextInt();

        if (a == 0) {
            System.out.println("Invalid: a cannot be 0");
        }

        else{
            int d = b*b - (4*a*c);
            System.out.println("Discriminant: " + d);

            if (d > 0) {
                double root1 = (-b + Math.sqrt(d)) / (2*a);
                double root2 = (-b - Math.sqrt(d)) / (2*a);

                System.out.println("Nature : Two real roots");
                System.out.println("Root 1: " + root1);
                System.out.println("Root 2: " + root2);
            }

            else if (d == 0) {
                double root = -b / (2*a);
                System.out.println("Nature: One Repeated Real Root");
                System.out.println("Root: " + root);
            }

            else {
                System.out.println("Nature: Complex (No Real Roots)");
            }

        }

    }
}
