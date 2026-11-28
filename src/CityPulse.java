/*
 * CityPulse - Smart Citizen Service Portal
 * Integrated final project (Modules 1-6)
 * B.Tech CSE, 1st Semester - KL University
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;

// ---------------- Module 4: classes, interfaces, inheritance, exceptions ----------------
// Checked exception: the compiler forces callers to handle or declare it
class InvalidServiceDataException extends Exception {
    public InvalidServiceDataException(String message) {
        super(message);
    }
}

// Interface: a contract that every bill must follow
interface Billable {
    double calculateAmount();

    String getBillName();
}

// Class = blueprint, objects = instances; fields are private (encapsulation)
class Citizen {

    private String name;
    private int age;
    private int zoneNumber;
    private static int totalCitizens = 0; // static member shared by all objects

    // Default constructor
    public Citizen() {
        this("Not Provided", 0, 0);
    }

    // Constructor overloading
    public Citizen(String name) {
        this(name, 0, 0);
    }

    // Parameterized constructor, "this" refers to the current object
    public Citizen(String name, int age, int zoneNumber) {
        this.name = name;
        this.age = age;
        this.zoneNumber = zoneNumber;
        totalCitizens++;
    }

    // Accessors
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getZoneNumber() {
        return zoneNumber;
    }

    // Mutators with validation (unchecked exception)
    public void setAge(int age) {
        if (age < 1 || age > 120) {
            throw new IllegalArgumentException("Age must be between 1 and 120");
        }
        this.age = age;
    }

    public void setZoneNumber(int zoneNumber) {
        if (zoneNumber < 1 || zoneNumber > 5) {
            throw new IllegalArgumentException("Zone must be between 1 and 5");
        }
        this.zoneNumber = zoneNumber;
    }

    public static int getTotalCitizens() { // static method
        return totalCitizens;
    }

    @Override
    public String toString() {
        return "Citizen[name=" + name + ", age=" + age + ", zone=" + zoneNumber + "]";
    }
}

// Base class
class Bill implements Billable {
    public static final double WATER_RATE = 5.0;
    public static final double SERVICE_CHARGE = 100.0;

    protected Citizen citizen;

    public Bill(Citizen citizen) {
        this.citizen = citizen;
    }

    @Override
    public double calculateAmount() {
        return SERVICE_CHARGE;
    }

    @Override
    public String getBillName() {
        return "Service Charge";
    }
}

// Hierarchical inheritance: PropertyTaxBill and WaterBill both extend Bill
class PropertyTaxBill extends Bill {
    private double propertyValue;
    private double taxRate;

    public PropertyTaxBill(Citizen citizen, double propertyValue, double taxRate) {
        super(citizen);
        this.propertyValue = propertyValue;
        this.taxRate = taxRate;
    }

    @Override
    public double calculateAmount() {
        return (propertyValue * taxRate) / 100;
    }

    @Override
    public String getBillName() {
        return "Property Tax";
    }
}

// Multilevel inheritance: SeniorPropertyTaxBill -> PropertyTaxBill -> Bill
class SeniorPropertyTaxBill extends PropertyTaxBill {

    public SeniorPropertyTaxBill(Citizen citizen, double propertyValue, double taxRate) {
        super(citizen, propertyValue, taxRate);
    }

    @Override
    public double calculateAmount() { // method overriding
        return super.calculateAmount() * 0.90; // 10% senior rebate
    }

    @Override
    public String getBillName() {
        return "Property Tax (Senior, 10% rebate)";
    }
}

class WaterBill extends Bill {
    private double waterUsage;

    public WaterBill(Citizen citizen, double waterUsage) {
        super(citizen);
        this.waterUsage = waterUsage;
    }

    @Override
    public double calculateAmount() {
        return waterUsage * WATER_RATE;
    }

    @Override
    public String getBillName() {
        return "Water Charge";
    }
}

// One service record: a citizen plus property and water details (Comparable by
// total)
class ServiceRecord implements Comparable<ServiceRecord> {

    private final Citizen citizen;
    private final double propertyValue;
    private final double taxRate;
    private final double waterUsage;

    public ServiceRecord(Citizen citizen, double propertyValue, double taxRate, double waterUsage) {
        this.citizen = citizen;
        this.propertyValue = propertyValue;
        this.taxRate = taxRate;
        this.waterUsage = waterUsage;
    }

    // Parse a line of the data file: name,age,zone,propertyValue,taxRate,waterUsage
    public static ServiceRecord fromLine(String line) {
        String[] p = line.split(",");
        if (p.length != 6) {
            throw new IllegalArgumentException("Expected 6 fields but found " + p.length);
        }
        Citizen citizen = new Citizen(p[0].trim());
        citizen.setAge(Integer.parseInt(p[1].trim()));
        citizen.setZoneNumber(Integer.parseInt(p[2].trim()));
        return new ServiceRecord(citizen, Double.parseDouble(p[3].trim()),
                Double.parseDouble(p[4].trim()), Double.parseDouble(p[5].trim()));
    }

    // Programming to the interface: the bills are used through Billable
    public Billable[] getBills() {
        Billable[] bills = new Billable[3];
        if (citizen.getAge() >= 60) {
            bills[0] = new SeniorPropertyTaxBill(citizen, propertyValue, taxRate);
        } else {
            bills[0] = new PropertyTaxBill(citizen, propertyValue, taxRate);
        }
        bills[1] = new WaterBill(citizen, waterUsage);
        bills[2] = new Bill(citizen);
        return bills;
    }

    public double getTotal() {
        double total = 0;
        for (Billable bill : getBills()) {
            total += bill.calculateAmount();
        }
        return total;
    }

    public Citizen getCitizen() {
        return citizen;
    }

    public String getName() {
        return citizen.getName();
    }

    public int getAge() {
        return citizen.getAge();
    }

    public int getZone() {
        return citizen.getZoneNumber();
    }

    public String toLine() {
        return citizen.getName() + "," + citizen.getAge() + "," + citizen.getZoneNumber() + ","
                + propertyValue + "," + taxRate + "," + waterUsage;
    }

    @Override
    public int compareTo(ServiceRecord other) {
        return Double.compare(this.getTotal(), other.getTotal());
    }
}

public class CityPulse {

    static final Path DATA_FILE = Path.of("citizens.txt");
    static final Path REPORT_FILE = Path.of("report.txt");
    static List<ServiceRecord> records = new ArrayList<>();

    // ---------------- Module 3: methods and recursion ----------------
    static double totalWithLateFee(double amount, int monthsLate) {
        if (monthsLate == 0) { // base case
            return amount;
        }
        return totalWithLateFee(amount, monthsLate - 1) * 1.02; // recursive case
    }

    static String ask(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    static double parseNonNegative(String text) throws InvalidServiceDataException {
        double value = Double.parseDouble(text);
        if (value < 0) {
            throw new InvalidServiceDataException("Value cannot be negative: " + value);
        }
        return value;
    }

    // ---------------- Module 5: file I/O ----------------
    static void loadRecords() throws IOException {
        if (Files.notExists(DATA_FILE)) {
            Files.createFile(DATA_FILE);
            System.out.println("Data file created: " + DATA_FILE);
            return;
        }
        int malformed = 0;
        try (BufferedReader reader = Files.newBufferedReader(DATA_FILE)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                try {
                    records.add(ServiceRecord.fromLine(line));
                } catch (IllegalArgumentException e) {
                    malformed++;
                }
            }
        }
        System.out.println("Loaded " + records.size() + " record(s), skipped "
                + malformed + " malformed.");
    }

    // ---------------- Module 1 + 4: statement generation ----------------
    static void printStatement(ServiceRecord record) {
        System.out.println();
        System.out.println("========================================");
        System.out.println("          CITYPULSE SERVICE STATEMENT");
        System.out.println("========================================");
        System.out.println(record.getCitizen());
        System.out.println("----------------------------------------");
        for (Billable bill : record.getBills()) { // polymorphic call
            System.out.printf("%-34s: %9.2f%n", bill.getBillName(), bill.calculateAmount());
        }
        double total = record.getTotal();
        double averageCharge = total / 3;
        int wholeAverage = (int) averageCharge; // typecasting
        System.out.println("----------------------------------------");
        System.out.printf("%-34s: %9.2f%n", "TOTAL AMOUNT", total);
        System.out.printf("%-34s: %9.2f%n", "Average Charge", averageCharge);
        System.out.printf("%-34s: %9d%n", "Integer Conversion", wholeAverage);
        System.out.println("========================================");
    }

    static void registerCitizen(Scanner scanner) {
        try {
            String name = ask(scanner, "Enter Citizen Name: ");
            int age = Integer.parseInt(ask(scanner, "Enter Citizen Age: "));
            int zone = Integer.parseInt(ask(scanner, "Enter Zone Number (1-5): "));
            Citizen citizen = new Citizen(name);
            citizen.setAge(age); // validation in the mutator
            citizen.setZoneNumber(zone);
            double propertyValue = parseNonNegative(ask(scanner, "Enter Property Value: "));
            double taxRate = parseNonNegative(ask(scanner, "Enter Property Tax Rate (%): "));
            double waterUsage = parseNonNegative(ask(scanner, "Enter Water Usage (units): "));

            ServiceRecord record = new ServiceRecord(citizen, propertyValue, taxRate, waterUsage);
            records.add(record);
            Files.writeString(DATA_FILE, record.toLine() + System.lineSeparator(),
                    StandardOpenOption.APPEND);
            printStatement(record);
        } catch (IllegalArgumentException e) { // includes NumberFormatException
            System.out.println("Input error  : " + e.getMessage());
        } catch (InvalidServiceDataException | IOException e) { // multi-catch
            System.out.println("Cannot save   : " + e.getMessage());
        } finally {
            System.out.println("Request processed.");
        }
    }

    // ---------------- Module 5: sorting and report ----------------
    static void sortedReport() throws IOException {
        if (records.isEmpty()) {
            System.out.println("No records available.");
            return;
        }
        List<ServiceRecord> sorted = new ArrayList<>(records);
        Collections.sort(sorted); // natural order: total amount
        System.out.println("\nSorted by total amount:");
        for (ServiceRecord r : sorted) {
            System.out.printf("  %-14s zone %d  %10.2f%n", r.getName(), r.getZone(), r.getTotal());
        }
        sorted.sort(Comparator.comparingInt(ServiceRecord::getZone)
                .thenComparing(ServiceRecord::getName));
        StringBuilder report = new StringBuilder("CITYPULSE REPORT (by zone)");
        report.append(System.lineSeparator());
        for (ServiceRecord r : sorted) {
            report.append(String.format("%-14s %2d %10.2f%n",
                    r.getName(), r.getZone(), r.getTotal()));
        }
        try (BufferedWriter writer = Files.newBufferedWriter(REPORT_FILE)) {
            writer.write(report.toString());
        }
        System.out.println("Report written to " + REPORT_FILE);
    }

    static void searchByName(Scanner scanner) {
        String key = ask(scanner, "Enter name or part of name: ").toLowerCase();
        int found = 0;
        for (ServiceRecord r : records) {
            if (r.getName().toLowerCase().contains(key)) {
                System.out.printf("  %-14s age %d  zone %d  %10.2f%n",
                        r.getName(), r.getAge(), r.getZone(), r.getTotal());
                found++;
            }
        }
        System.out.println(found + " match(es) found.");
    }

    // ---------------- Module 2: switch ----------------
    static void zoneInformation(Scanner scanner) {
        int zone = Integer.parseInt(ask(scanner, "Enter Zone Number: "));
        switch (zone) {
            case 1:
                System.out.println("Zone 1 - North Zone, Ward Office A");
                break;
            case 2:
                System.out.println("Zone 2 - South Zone, Ward Office B");
                break;
            case 3:
                System.out.println("Zone 3 - Central Zone, Ward Office C");
                break;
            case 4:
            case 5:
                System.out.println("Zone " + zone + " - Outer Zone, Sub Office");
                break;
            default:
                System.out.println("Invalid zone number.");
        }
    }

    static void lateFeeCalculator(Scanner scanner) {
        double amount = Double.parseDouble(ask(scanner, "Enter Amount: "));
        int months = Integer.parseInt(ask(scanner, "Enter Months Late: "));
        System.out.printf("Amount with late fee : %.2f%n", totalWithLateFee(amount, months));
    }

    // ---------------- Module 6: collections and streams ----------------
    static void dashboard() {
        if (records.isEmpty()) {
            System.out.println("No records available.");
            return;
        }
        long seniors = records.stream().filter(r -> r.getAge() >= 60).count();
        double revenue = records.stream().map(ServiceRecord::getTotal).reduce(0.0, Double::sum);
        Map<Integer, Long> countByZone = records.stream()
                .collect(Collectors.groupingBy(ServiceRecord::getZone,
                        TreeMap::new, Collectors.counting()));
        String names = records.stream().map(ServiceRecord::getName).sorted()
                .collect(Collectors.joining(", "));

        System.out.println("\n====== CITYPULSE ANALYTICS DASHBOARD ======");
        System.out.println("Total citizens   : " + records.size());
        System.out.println("Senior citizens  : " + seniors);
        System.out.printf("Total revenue    : %.2f%n", revenue);
        System.out.printf("Average amount   : %.2f%n", revenue / records.size());
        System.out.println("Citizens by zone : " + countByZone);
        System.out.println("Names            : " + names);
        System.out.println("Top payers:");
        records.stream()
                .sorted((a, b) -> Double.compare(b.getTotal(), a.getTotal()))
                .limit(3)
                .forEach(r -> System.out.printf("  %-14s %10.2f%n", r.getName(), r.getTotal()));
        System.out.println("===========================================");
    }

    // ---------------- Module 2: menu-driven main ----------------
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("              CITYPULSE");
        System.out.println("     Smart Citizen Service Portal");
        System.out.println("========================================");
        loadRecords();

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1. Register Citizen & Generate Statement");
            System.out.println("2. Sorted Report");
            System.out.println("3. Search by Name");
            System.out.println("4. Zone Information");
            System.out.println("5. Late Fee Calculator");
            System.out.println("6. Analytics Dashboard");
            System.out.println("7. Exit");
            try {
                int choice = Integer.parseInt(ask(scanner, "Enter Choice: "));
                switch (choice) {
                    case 1:
                        registerCitizen(scanner);
                        break;
                    case 2:
                        sortedReport();
                        break;
                    case 3:
                        searchByName(scanner);
                        break;
                    case 4:
                        zoneInformation(scanner);
                        break;
                    case 5:
                        lateFeeCalculator(scanner);
                        break;
                    case 6:
                        dashboard();
                        break;
                    case 7:
                        System.out.println("Thank you for using CityPulse.");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1-7.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        scanner.close();
    }
}
