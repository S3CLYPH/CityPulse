/*
 * CityPulse - Module 1
 * Part of the 1st semester Java project series (Modules 1-6)
 */

import java.util.Scanner;

public class Module1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Constants
        final double WATER_RATE = 5.0;
        final double SERVICE_CHARGE = 100.0;
        // CityPulse heading
        System.out.println("========================================");
        System.out.println("              CITYPULSE");
        System.out.println("     Smart Citizen Service Portal");
        System.out.println("========================================");
        // Citizen information
        System.out.print("Enter Citizen Name: ");
        String citizenName = scanner.nextLine();
        System.out.print("Enter Citizen Age: ");
        int citizenAge = scanner.nextInt();
        System.out.print("Enter Zone Number: ");
        int zoneNumber = scanner.nextInt();
        // Property information
        System.out.print("Enter Property Value: ");
        double propertyValue = scanner.nextDouble();
        System.out.print("Enter Property Tax Rate (%): ");
        double taxRate = scanner.nextDouble();
        // Property tax
        double propertyTax = (propertyValue * taxRate) / 100;
        // Water service
        System.out.print("Enter Water Usage (units): ");
        double waterUsage = scanner.nextDouble();
        double waterCharge = waterUsage * WATER_RATE;
        // Total payable amount
        double totalAmount = propertyTax + waterCharge + SERVICE_CHARGE;
        // Average charge and typecasting
        double averageCharge = totalAmount / 3;
        int wholeAverage = (int) averageCharge;
        // Formatted output
        System.out.println();
        System.out.println("========================================");
        System.out.println("          CITYPULSE SERVICE STATEMENT");
        System.out.println("========================================");
        System.out.printf("Citizen Name       : %s%n", citizenName);
        System.out.printf("Citizen Age        : %d%n", citizenAge);
        System.out.printf("Zone Number        : %d%n", zoneNumber);
        System.out.println("----------------------------------------");
        System.out.printf("Property Value     : %.2f%n", propertyValue);
        System.out.printf("Tax Rate           : %.2f%%%n", taxRate);
        System.out.printf("Property Tax       : %.2f%n", propertyTax);
        System.out.printf("Water Usage        : %.2f units%n", waterUsage);
        System.out.printf("Water Charge       : %.2f%n", waterCharge);
        System.out.printf("Service Charge     : %.2f%n", SERVICE_CHARGE);
        System.out.println("----------------------------------------");
        System.out.printf("TOTAL AMOUNT       : %.2f%n", totalAmount);
        System.out.printf("Average Charge     : %.2f%n", averageCharge);
        System.out.printf("Integer Conversion : %d%n", wholeAverage);
        System.out.println("========================================");
        scanner.close();
    }
}
