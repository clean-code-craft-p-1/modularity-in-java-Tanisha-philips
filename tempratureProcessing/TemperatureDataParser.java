package tempratureProcessing;

import java.util.List;

public class TemperatureDataParser {
    public TemperatureData parseLines(List<String> lines) {
        TemperatureData data = new TemperatureData();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;

            processLine(line, i + 1, data);
        }
        return data;
    }

    private void processLine(String line, int lineNumber, TemperatureData data) {
        String[] parts = line.split(",");
        if (parts.length != 2) {
            data.addError(lineNumber, line);
            return;
        }
        String timestamp = parts[0].strip();
        String value = parts[1].strip();
        if (!isValidTimestamp(timestamp)) {
            data.addError(lineNumber, line);
            return;
        }
        try {
            double temp = Double.parseDouble(value);
            if (isValidTemperature(temp)) {
                data.addValidReading(timestamp, temp);
            } else {
                data.addError(lineNumber, line);
            }
        } catch (NumberFormatException e) {
            data.addError(lineNumber, line);
        }
    }

    private boolean isValidTimestamp(String timestamp) {
        return timestamp.split(":").length == 3;
    }

    private boolean isValidTemperature(double temp) {
        return temp >= -100 && temp <= 200;
    }
}
