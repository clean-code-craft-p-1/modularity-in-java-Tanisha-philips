package temperature;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;

public class CalculateStatisticsAndSaveReport {
    public static  void calculateStatisticsAndSaveReport(String filename, List<Double> temps, List<String> lines, int errors, List<String> badLines) {
        double maxTemp = Collections.max(temps);
        double minTemp = Collections.min(temps);
        double avgTemp = temps.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);

        // Print summary
        System.out.println("============================================================");
        System.out.println("Temperature Analysis Summary");
        System.out.println("============================================================");
        System.out.println("Total readings: " + lines.size());
        System.out.println("Valid readings: " + temps.size());
        System.out.println("Errors: " + errors);
        System.out.println("------------------------------------------------------------");
        System.out.printf("Max temperature: %.2f%n", maxTemp);
        System.out.printf("Min temperature: %.2f%n", minTemp);
        System.out.printf("Average temperature: %.2f%n", avgTemp);
        System.out.println("------------------------------------------------------------");

        // Print invalid lines (verbose)
        if (errors > 0) {
            System.out.println("Invalid lines:");
            for (String badLine : badLines) {
                System.out.println(badLine);
            }
        }

        String outName = filename + "_summary.txt";
        try (PrintWriter out = new PrintWriter(new FileWriter(outName))) {
            out.println("Temperature Analysis Summary");
            out.println("==================================================");
            out.println("File analyzed: " + filename);
            out.println("Total readings: " + lines.size());
            out.println("Valid readings: " + temps.size());
            out.println("Errors: " + errors);
            out.printf("Max temperature: %.2f%n", maxTemp);
            out.printf("Min temperature: %.2f%n", minTemp);
            out.printf("Average temperature: %.2f%n", avgTemp);
            out.println("------------------------------------------------------------");
            if (errors > 0) {
                out.println("\nInvalid lines:");
                for (String badLine : badLines) {
                    out.println(badLine);
                }
            }
            System.out.println("Report saved to " + outName);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }


}
