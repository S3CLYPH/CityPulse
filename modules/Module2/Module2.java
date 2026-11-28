/*
 * CityPulse - Module 2
 * Part of the 1st semester Java project series (Modules 1-6)
 */

import java.util.Scanner;

public class Module2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double WATER_RATE = 5.0, SERVICE_CHARGE = 100.0;
        double lastTotal = 0;

        while (true) { // infinite loop
            System.out.print("\n1.Statement 2.Zone 3.Survey 4.Installments 5.Exit: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    while (age < 1 || age > 120) { // while loop
                        System.out.print("Invalid age. Enter again: ");
                        age = sc.nextInt();
                    }
                    System.out.print("Enter Property Value, Tax Rate, Water Usage: ");
                    double value = sc.nextDouble();
                    double rate = sc.nextDouble();
                    double usage = sc.nextDouble();

                    double tax = value * rate / 100;
                    double rebate = 0;
                    if (age >= 60) { // if and nested-if
                        rebate = tax * 0.10;
                        if (usage <= 100) {
                            System.out.println("Senior citizen with low water usage");
                        }
                    }
                    String category;
                    if (usage <= 100)
                        category = "LOW"; // if-else-if ladder
                    else if (usage <= 200)
                        category = "MODERATE";
                    else
                        category = "HIGH";

                    lastTotal = tax - rebate + usage * WATER_RATE + SERVICE_CHARGE;
                    System.out.printf("Rebate: %.2f  Usage: %s  TOTAL: %.2f%n",
                            rebate, category, lastTotal);
                    break;
                case 2:
                    int zone;
                    do { // do-while loop
                        System.out.print("Enter Zone (1-5): ");
                        zone = sc.nextInt();
                    } while (zone < 1 || zone > 5);
                    switch (zone) {
                        case 1:
                            System.out.println("North Zone");
                            break;
                        case 2:
                            System.out.println("South Zone");
                            break;
                        case 3:
                            System.out.println("Central Zone");
                            break;
                        default:
                            System.out.println("Outer Zone");
                    }
                    break;
                case 3:
                    int seniors = 0;
                    for (int i = 1; i <= 4; i++) { // for loop
                        System.out.print("Age of citizen " + i + ": ");
                        int a = sc.nextInt();
                        if (a < 1 || a > 120)
                            continue; // continue skips invalid age
                        if (a >= 60)
                            seniors++;
                    }
                    System.out.println("Senior citizens: " + seniors);
                    break;
                case 4:
                    for (int parts = 2; parts <= 3; parts++) { // nested loops
                        for (int n = 1; n <= parts; n++) {
                            System.out.printf("%.2f  ", lastTotal / parts);
                        }
                        System.out.println();
                    }
                    break;
                case 5:
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
