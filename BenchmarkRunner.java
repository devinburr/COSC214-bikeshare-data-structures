
import java.util.List;
import java.util.Random;

public class BenchmarkRunner {

    public static void main(String[] args) {
        // Update this path to match your actual Capital Bikeshare CSV filename
        String csvFilePath = "bikeshare_data.csv"; 
        int[] testSizes = {100, 1000, 5000, 10000};
        int numRuns = 5;

        System.out.println("Loading dataset from: " + csvFilePath + "...");
        List<BikeTrip> allTrips = CsvLoader.loadTrips(csvFilePath, 10000);

        if (allTrips.size() < 10000) {
            System.out.println("Warning: Loaded fewer than 10,000 records (" + allTrips.size() + "). Adjust testSizes if needed.");
        }

        System.out.println("\n==========================================");
        System.out.println("   LINKED LIST BENCHMARK (5-Run Average)");
        System.out.println("==========================================");
        System.out.printf("%-10s | %-15s | %-15s | %-15s | %-15s%n", 
            "Records", "Insert (ns)", "Search (ns)", "Delete (ns)", "Traverse (ns)");
        System.out.println("--------------------------------------------------------------------------------");

        for (int size : testSizes) {
            if (size <= allTrips.size()) {
                runLinkedListBenchmark(allTrips, size, numRuns);
            }
        }

        System.out.println("\n===================================================");
        System.out.println("   PRIORITY QUEUE BENCHMARK (5-Run Average)");
        System.out.println("===================================================");
        System.out.printf("%-10s | %-14s | %-14s | %-14s | %-14s | %-14s%n", 
            "Records", "Insert (ns)", "RemoveMax (ns)", "Search (ns)", "Delete (ns)", "Traverse (ns)");
        System.out.println("----------------------------------------------------------------------------------------------");

        for (int size : testSizes) {
            if (size <= allTrips.size()) {
                runPriorityQueueBenchmark(allTrips, size, numRuns);
            }
        }
    }

    private static void runLinkedListBenchmark(List<BikeTrip> allTrips, int size, int runs) {
        long totalInsert = 0;
        long totalSearch = 0;
        long totalDelete = 0;
        long totalTraverse = 0;

        // Target an item in the middle of the dataset for realistic search/delete timing
        String targetTripId = allTrips.get(size / 2).getTripId();

        for (int r = 0; r < runs; r++) {
            LinkedList list = new LinkedList();

            // 1. Time Insert
            long start = System.nanoTime();
            for (int i = 0; i < size; i++) {
                list.insert(allTrips.get(i));
            }
            totalInsert += (System.nanoTime() - start);

            // 2. Time Search
            start = System.nanoTime();
            list.search(targetTripId);
            totalSearch += (System.nanoTime() - start);

            // 3. Time Traverse
            start = System.nanoTime();
            list.traverse();
            totalTraverse += (System.nanoTime() - start);

            // 4. Time Delete
            start = System.nanoTime();
            list.delete(targetTripId);
            totalDelete += (System.nanoTime() - start);
        }

        System.out.printf("%-10d | %-15d | %-15d | %-15d | %-15d%n",
            size,
            (totalInsert / runs),
            (totalSearch / runs),
            (totalDelete / runs),
            (totalTraverse / runs));
    }

    private static void runPriorityQueueBenchmark(List<BikeTrip> allTrips, int size, int runs) {
        long totalInsert = 0;
        long totalRemoveMax = 0;
        long totalSearch = 0;
        long totalDelete = 0;
        long totalTraverse = 0;

        Random rand = new Random(42); // Fixed seed for consistent priority scores across runs
        int[] priorities = new int[size];
        for (int i = 0; i < size; i++) {
            priorities[i] = rand.nextInt(100) + 1; // Priority score 1-100
        }

        String targetTripId = allTrips.get(size / 2).getTripId();

        for (int r = 0; r < runs; r++) {
            PriorityQueue pq = new PriorityQueue(size);

            // 1. Time Insert
            long start = System.nanoTime();
            for (int i = 0; i < size; i++) {
                pq.insert(allTrips.get(i), priorities[i]);
            }
            totalInsert += (System.nanoTime() - start);

            // 2. Time Search
            start = System.nanoTime();
            pq.search(targetTripId);
            totalSearch += (System.nanoTime() - start);

            // 3. Time Traverse
            start = System.nanoTime();
            pq.traverse();
            totalTraverse += (System.nanoTime() - start);

            // 4. Time Delete (specific ID)
            start = System.nanoTime();
            pq.delete(targetTripId);
            totalDelete += (System.nanoTime() - start);

            // 5. Time RemoveMax (highest priority removal)
            start = System.nanoTime();
            pq.removeMax();
            totalRemoveMax += (System.nanoTime() - start);
        }

        System.out.printf("%-10d | %-14d | %-14d | %-14d | %-14d | %-14d%n",
            size,
            (totalInsert / runs),
            (totalRemoveMax / runs),
            (totalSearch / runs),
            (totalDelete / runs),
            (totalTraverse / runs));
    }
}
