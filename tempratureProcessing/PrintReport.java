package tempratureProcessing;

import java.util.List;

public class PrintReport {
    public static void printReport(List<String> lines, List<Double> temps, int errors, List<String> badLines,
                                   double maxTemp, double minTemp, double avgTemp) {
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
    }
}
