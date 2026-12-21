import java.util.Scanner;
public class WaterSupplyMeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the water usage in kL: ");
        int usage = sc.nextInt();

        double usageCharge = 0;
        if (usage <= 20) {
            usageCharge = usage * 15;
        }
        else if (usage <= 50) {
            usageCharge = 20*15 + (usage - 20) * 28;
        }
        else {
            usageCharge = 20*15 + 30*28 + (usage - 50) * 42;
        }

        double Levy = 0;
        if (usage < 15) {
            Levy = -100;
        }
        else if (usage > 60) {
            Levy = usageCharge * 0.12;
        }

        double totalBill = usageCharge + Levy;

        System.out.printf("Usage Charge: Rs %.2f%n", usageCharge);
        System.out.printf("Levy (12%%): Rs %.2f%n", Levy);
        System.out.printf("Total: Rs %.2f", totalBill);
    }
}
