/*
 * CityPulse - Module 5
 * Part of the 1st semester Java project series (Modules 1-6)
 */

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Module5 {

    static double total(String[] p) { // name,age,zone,value,rate,usage
        double tax = Double.parseDouble(p[3]) * Double.parseDouble(p[4]) / 100;
        if (Integer.parseInt(p[1]) >= 60)
            tax = tax * 0.90;
        return tax + Double.parseDouble(p[5]) * 5.0 + 100.0;
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        Path file = Path.of("citizens.txt");
        if (Files.notExists(file)) { // missing file
            Files.write(file, List.of("Anita Rao,34,2,800000,2.5,250",
                    "Suresh Babu,67,1,500000,1.5,100", "Bad Record,xx"));
        }

        System.out.print("Enter record (name,age,zone,value,rate,usage): ");
        String[] p = sc.nextLine().split(","); // split into tokens
        for (int i = 0; i < p.length; i++)
            p[i] = p[i].trim(); // trim
        if (p.length != 6) { // validation
            System.out.println("Malformed record");
            sc.close();
            return;
        }
        Files.writeString(file, String.join(",", p) + "\n", StandardOpenOption.APPEND);

        String name = p[0]; // String operations
        System.out.println(name.length() + " " + name.toUpperCase() + " "
                + name.substring(name.indexOf(' ') + 1) + " " + name.charAt(0));
        String copy = new String(name);
        System.out.println("==: " + (name == copy) + "  equals: " + name.equals(copy));

        List<String> names = new ArrayList<>();
        List<Double> totals = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(file)) { // try-with-resources
            String line;
            while ((line = br.readLine()) != null) {
                String[] f = line.split(",");
                try {
                    totals.add(total(f));
                    names.add(f[0]);
                } catch (RuntimeException e) {
                    System.out.println("Skipped malformed line: " + line);
                }
            }
        }

        names.sort(String.CASE_INSENSITIVE_ORDER); // Comparator
        Collections.sort(totals); // Comparable (natural order)
        double[] t = new double[totals.size()];
        for (int i = 0; i < t.length; i++)
            t[i] = totals.get(i);
        Arrays.sort(t);
        System.out.println("Names: " + names);
        System.out.println("Totals: " + Arrays.toString(t));
        System.out.println("binarySearch index: " + Arrays.binarySearch(t, t[1]));

        StringBuilder sb = new StringBuilder("REPORT\n"); // StringBuilder
        for (int i = 0; i < names.size(); i++)
            sb.append(names.get(i)).append("\n");
        Files.writeString(Path.of("report.txt"), sb.toString());
        System.out.println("report.txt written");
        sc.close();
    }
}
