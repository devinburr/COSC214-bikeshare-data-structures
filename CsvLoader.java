import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvLoader {

    public static List<BikeTrip> loadTrips(String filePath, int maxRecords) {

        List<BikeTrip> trips = new ArrayList<>();
        String line;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            // Skip header
            br.readLine();

            // Read records
            while (trips.size() < maxRecords &&
                   (line = br.readLine()) != null) {

                String[] values = line.split(",", -1);

                if (values.length >= 4 && !values[0].isBlank()) {

                    String tripId = values[0].trim();
                    String bikeType = values[1].trim();
                    String startTime = values[2].trim();
                    String endTime = values[3].trim();

                    BikeTrip trip = new BikeTrip(
                        tripId, startTime, endTime, bikeType
                    );

                    trips.add(trip);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }

        System.out.println("Successfully loaded " + trips.size() + " records.");
        return trips;
    }
}