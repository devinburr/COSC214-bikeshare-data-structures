import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvLoader {

    // Loads a specified maximum number of records from the CSV file
    public static List<BikeTrip> loadTrips(String filePath, int maxRecords) {
        List<BikeTrip> trips = new ArrayList<>();
        String line;
        boolean isHeader = true;
        int loadedCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            while ((line = br.readLine()) != null && loadedCount < maxRecords) {
                // Skip the header row of the CSV
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                // Split the CSV line by commas
                // Note: If your CSV has commas inside quotes, you may need a more robust parser, 
                // but standard split works for basic datasets.
                String[] values = line.split(",");

                if (values.length >= 4) { // Adjust based on your BikeTrip columns
                    // Example parsing (modify indices to match your CSV columns):
                    String tripId = values[0].trim();
                    String startTime = values[1].trim();
                    String endTime = values[2].trim();
                    String bikeId = values[3].trim();
                    
                    // Create the BikeTrip object (update constructor to match your BikeTrip.java)
                    BikeTrip trip = new BikeTrip(tripId, startTime, endTime, bikeId);
                    
                    trips.add(trip);
                    loadedCount++;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading the CSV file: " + e.getMessage());
        }

        System.out.println("Successfully loaded " + trips.size() + " records from CSV.");
        return trips;
    }
}
