/*
 * CityPulse - Module 6
 * Part of the 1st semester Java project series (Modules 1-6)
 */

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Module6 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        Supplier<String> title = () -> "CITYPULSE SUMMARY"; // functional interfaces
        Predicate<String[]> valid = p -> p.length == 6;
        Function<String[], Double> total = p -> Double.parseDouble(p[3]) * Double.parseDouble(p[4]) / 100
                * (Integer.parseInt(p[1]) >= 60 ? 0.90 : 1.0)
                + Double.parseDouble(p[5]) * 5.0 + 100.0;
        Consumer<String[]> show = p -> System.out.printf("%-12s %10.2f%n", p[0], total.apply(p));

        List<String[]> records;
        try (Stream<String> lines = Files.lines(Path.of("citizens.txt"))) { // stream from a file
            records = lines.map(l -> l.split(",")).filter(valid).collect(Collectors.toList());
        }

        Set<String> zones = new TreeSet<>(); // ordered Set
        Map<String, Double> revenue = new HashMap<>(); // Map
        for (String[] p : records) { // for-each loop
            zones.add(p[2]);
            revenue.merge(p[2], total.apply(p), Double::sum);
        }
        System.out.println(title.get());
        System.out.println("Zones: " + zones + "  Revenue by zone: " + new TreeMap<>(revenue));

        System.out.print("Enter minimum amount: ");
        double min = sc.nextDouble();
        List<String[]> high = new ArrayList<>(records);
        Iterator<String[]> it = high.iterator(); // Iterator
        while (it.hasNext()) {
            if (total.apply(it.next()) < min)
                it.remove();
        }
        System.out.println("Citizens paying at least " + min + ": " + high.size());

        System.out.println("Top 3 payers:");
        records.stream() // stream pipeline
                .sorted((a, b) -> Double.compare(total.apply(b), total.apply(a)))
                .limit(3)
                .forEach(show);

        long seniors = records.stream().filter(p -> Integer.parseInt(p[1]) >= 60).count();
        double sum = records.stream().map(total).reduce(0.0, Double::sum);
        Map<String, Long> byZone = records.stream()
                .collect(Collectors.groupingBy(p -> p[2], TreeMap::new, Collectors.counting()));
        String names = records.stream().map(p -> p[0]).sorted().collect(Collectors.joining(", "));
        System.out.println("Seniors: " + seniors + "  Revenue: " + sum);
        System.out.println("By zone: " + byZone);
        System.out.println("Names: " + names);
        sc.close();
    }
}
