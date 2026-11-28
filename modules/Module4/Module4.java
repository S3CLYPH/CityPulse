/*
 * CityPulse - Module 4
 * Part of the 1st semester Java project series (Modules 1-6)
 */

import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidDataException extends Exception { // checked exception
    InvalidDataException(String msg) {
        super(msg);
    }
}

interface Billable {
    double amount();
}

class Citizen {
    private String name; // private fields
    private int age;
    private static int count = 0; // static member

    Citizen() {
        this("Unknown", 1);
    } // default constructor

    Citizen(String name, int age) { // parameterized constructor
        this.name = name;
        setAge(age);
        count++;
    }

    void setAge(int age) { // mutator with validation
        if (age < 1 || age > 120)
            throw new IllegalArgumentException("Age must be 1-120");
        this.age = age;
    }

    int getAge() {
        return age;
    } // accessor

    static int getCount() {
        return count;
    }

    public String toString() {
        return name + " (" + age + ")";
    }
}

class PropertyBill implements Billable {
    protected double value, rate;

    PropertyBill(double value, double rate) {
        this.value = value;
        this.rate = rate;
    }

    public double amount() {
        return value * rate / 100;
    }
}

class SeniorBill extends PropertyBill { // inheritance
    SeniorBill(double value, double rate) {
        super(value, rate);
    }

    public double amount() {
        return super.amount() * 0.90;
    } // method overriding
}

public class Module4 {
    static double readPositive(Scanner sc) throws InvalidDataException {
        double v = sc.nextDouble();
        if (v < 0)
            throw new InvalidDataException("Negative value: " + v);
        return v;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Name, Age, Property Value, Tax Rate, Water Usage: ");
            String name = sc.next();
            int age = sc.nextInt();
            Citizen c = new Citizen(name, age);
            double value = readPositive(sc);
            double rate = readPositive(sc);
            double usage = readPositive(sc);

            Billable bill = (age >= 60) ? new SeniorBill(value, rate) : new PropertyBill(value, rate);
            double total = bill.amount() + usage * 5.0 + 100.0; // programming to the interface
            System.out.printf("%s pays %.2f%n", c, total);
        } catch (InputMismatchException | IllegalArgumentException e) { // multi-catch
            System.out.println("Input error: " + e);
        } catch (InvalidDataException e) {
            System.out.println("Invalid data: " + e.getMessage());
        } finally {
            System.out.println("Citizens created: " + Citizen.getCount());
        }
    }
}
