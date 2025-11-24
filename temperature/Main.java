package temperature;
import CONSTANTS.TestConstants;
import java.io.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) {
        // Generate test data file
        String testFilename = "test_temps.csv";
        String[] testData = TestConstants.TEST_DATA;
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(testFilename))) {
            for (String line : testData) {
                writer.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error creating test file: " + e.getMessage());
            return;
        }

        System.out.println("Created test file: " + testFilename);

        // Process the test file
        ProcessBatch.processBatch(testFilename);

        // Verify the summary file was created
        String summaryFile = testFilename + "_summary.txt";
        Path summaryPath = Paths.get(summaryFile);
        if (Files.exists(summaryPath)) {
            System.out.println("\nSummary file created: " + summaryFile);
            try {
                String content = Files.readString(summaryPath);
                assert content.contains("Total readings: 10") : "Total readings assertion failed";
                assert content.contains("Valid readings: 10") : "Valid readings assertion failed";
                assert content.contains("Errors: 0") : "Errors assertion failed";
                System.out.println("✓ Summary file contents verified");
            } catch (IOException e) {
                System.out.println("Error reading summary file: " + e.getMessage());
            }
        }

        // Clean up test files
        try {
            Files.deleteIfExists(Paths.get(testFilename));
            Files.deleteIfExists(summaryPath);
        } catch (IOException e) {
            System.out.println("Error cleaning up files: " + e.getMessage());
        }
    }
}