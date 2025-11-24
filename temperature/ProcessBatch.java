package temperature;

import tempratureProcessing.CalculateStatisticsAndSaveReport;
import tempratureProcessing.TemperatureData;
import tempratureProcessing.TemperatureDataParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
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

        TemperatureDataParser parser = new TemperatureDataParser();
        TemperatureData data = parser.parseLines(lines);

        if (data.getTemps().isEmpty()) {
            System.out.println("No valid temperature data found.");
            return;
        }

        CalculateStatisticsAndSaveReport.calculateStatisticsAndSaveReport(
            filename, data.getTemps(), data.getTimestamps(), 
            data.getErrors(), data.getBadLines());
    }
}
