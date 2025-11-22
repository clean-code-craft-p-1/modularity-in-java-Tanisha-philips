package tempratureProcessing;

import java.util.ArrayList;
import java.util.List;

public class TemperatureData {
    private List<Double> temps = new ArrayList<>();
    private List<String> timestamps = new ArrayList<>();
    private int errors = 0;
    private List<String> badLines = new ArrayList<>();
    
    public void addValidReading(String timestamp, double temp) {
        timestamps.add(timestamp);
        temps.add(temp);
    }
    
    public void addError(int lineNumber, String line) {
        errors++;
        badLines.add("  Line " + lineNumber + ": " + line);
    }
    
    public List<Double> getTemps() { return temps; }
    public List<String> getTimestamps() { return timestamps; }
    public int getErrors() { return errors; }
    public List<String> getBadLines() { return badLines; }
}
