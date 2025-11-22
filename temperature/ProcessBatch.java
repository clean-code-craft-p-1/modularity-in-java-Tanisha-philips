package temperature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ProcessBatch {
    public static void processBatch(String filename) {
        List<String> lines;

        try {
            lines = Files.readAllLines(Paths.get(filename));
        } catch (IOException e) {
            System.out.println("Error: File not found.");
            return;
        }

        List<Double> temps = new ArrayList<>();
        List<String> timestamps = new ArrayList<>();
        int errors = 0;
        List<String> badLines = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split(",");
            if (parts.length != 2) {
                errors++;
                badLines.add("  Line " + (i + 1) + ": " + line);
                continue;
            }

            String timestamp = parts[0].strip();
            String value = parts[1].strip();

            // Validate timestamp
            if (timestamp.split(":").length != 3) {
                errors++;
                badLines.add("  Line " + (i + 1) + ": " + line);
                continue;
            }

            double temp;
            try {
                temp = Double.parseDouble(value);
            } catch (NumberFormatException e) {
                errors++;
                badLines.add("  Line " + (i + 1) + ": " + line);
                continue;
            }

            // Drop impossible temperatures
            if (temp < -100 || temp > 200) {
                errors++;
                badLines.add("  Line " + (i + 1) + ": " + line);
                continue;
            }

            temps.add(temp);
            timestamps.add(timestamp);
        }

        if (temps.isEmpty()) {
            System.out.println("No valid temperature data found.");
            return;
        }

        // Calculate statistics and save report
        CalculateStatisticsAndSaveReport.calculateStatisticsAndSaveReport(filename, temps, timestamps, errors, badLines);
    }
}
