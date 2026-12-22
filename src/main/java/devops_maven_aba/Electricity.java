
package devops_maven_aba;

import java.util.Scanner;

public class Electricity {

    public static double calculateBill(int units) {

        if (units < 0) {
            throw new IllegalArgumentException("Units cannot be negative");
        }

        double energyCharge;

        if (units <= 100) {
            energyCharge = units * 2;
        }
        else if (units <= 200) {
            energyCharge = (100 * 2) + ((units - 100) * 3);
        }
        else if (units <= 300) {
            energyCharge = (100 * 2) + (100 * 3)
                    + ((units - 200) * 5);
        }
        else {
            energyCharge = (100 * 2) + (100 * 3)
                    + (100 * 5) + ((units - 300) * 7);
        }

        return energyCharge + 50;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("    ELECTRICITY BILL CALCULATOR");
        System.out.println("================================");

        System.out.print("Enter Consumer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        try {
            double totalBill = calculateBill(units);
            double energyCharge = totalBill - 50;
            double fixedCharge = 50;

            System.out.println("\n========== ELECTRICITY BILL ==========");
            System.out.println("Consumer Name : " + name);
            System.out.println("Units Consumed: " + units);
            System.out.println("--------------------------------------");
            System.out.println("Energy Charge : Rs." + energyCharge);
            System.out.println("Fixed Charge  : Rs." + fixedCharge);
            System.out.println("--------------------------------------");
            System.out.println("Total Bill    : Rs." + totalBill);
            System.out.println("======================================");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid units entered!");
        }

        sc.close();
    }
}
