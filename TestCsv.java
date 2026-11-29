public class TestCsv {

    public static void main(String[] args) {

        var trips = CsvLoader.loadTrips("bikeshare_data.csv", 10000);

        System.out.println("Total records: " + trips.size());

        if (!trips.isEmpty()) {
            System.out.println("First record: " + trips.get(0));
        }
    }
}