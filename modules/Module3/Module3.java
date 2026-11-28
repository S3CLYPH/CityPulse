/*
 * CityPulse - Module 3
 * Part of the 1st semester Java project series (Modules 1-6)
 */

import java.util.Scanner;

public class Module3 {
    static final double WATER_RATE = 5.0, SERVICE_CHARGE = 100.0;

    static double propertyTax(double value, double rate) { // method with return value
        return value * rate / 100;
    }

    static double total(double tax, double water) { // method overloading
        return tax + water + SERVICE_CHARGE;
    }

    static double total(double tax, double water, double rebate) {
        return total(tax, water) - rebate;
    }

    static double withLateFee(double amount, int months) { // recursion
        if (months == 0)
            return amount; // base case
        return withLateFee(amount, months - 1) * 1.02; // recursive case
    }

    static int search(double[] a, double key) { // linear search
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key)
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Age, Property Value, Tax Rate: ");
        int age = sc.nextInt();
        double value = sc.nextDouble();
        double rate = sc.nextDouble();

        double[] usage = new double[5]; // 1D array
        for (int i = 0; i < usage.length; i++) {
            System.out.print("Water usage for month " + (i + 1) + ": ");
            usage[i] = sc.nextDouble();
        }
        double sum = 0;
        for (double u : usage)
            sum += u; // enhanced for loop
        double avg = sum / usage.length;
        int above = 0;
        for (double u : usage) {
            if (u > avg)
                above++;
        }

        double tax = propertyTax(value, rate);
        double rebate = (age >= 60) ? tax * 0.10 : 0;
        double amount = total(tax, avg * WATER_RATE, rebate);
        System.out.print("Months late: ");
        int late = sc.nextInt();
        System.out.printf("Total: %.2f   With late fee: %.2f%n", amount, withLateFee(amount, late));
        System.out.printf("Sum: %.1f  Average: %.1f  Above average: %d%n", sum, avg, above);
        System.out.print("Reading to search: ");
        System.out.println("Found at index " + search(usage, sc.nextDouble()));

        double[][] charges = { { tax / 3, usage[0] * WATER_RATE }, { tax / 3, usage[1] * WATER_RATE } };
        double[][] rebates = { { rebate / 3, 0 }, { rebate / 3, 0 } };
        System.out.println("Net charges (charges - rebates):");
        for (int i = 0; i < 2; i++) { // 2D array: matrix subtraction
            for (int j = 0; j < 2; j++) {
                System.out.printf("%10.2f", charges[i][j] - rebates[i][j]);
            }
            System.out.println();
        }
        sc.close();
    }
}
