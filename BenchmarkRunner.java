import java.util.List;
import java.util.Random;

public class BenchmarkRunner {

    public static void main(String[] args) {

        String csvFilePath = "bikeshare_data.csv";
        int[] testSizes = {100, 1000, 5000, 10000};
        int numRuns = 5;

        List<BikeTrip> allTrips = CsvLoader.loadTrips(csvFilePath, 10000);

        if (allTrips.size() < 10000) {
            System.out.println("Warning: Not enough records.");
        }

        // Dynamic Array
        printHeader("DYNAMIC ARRAY");

        for (int size : testSizes) {
            if (size <= allTrips.size()) {
                runDynamicArrayBenchmark(allTrips, size, numRuns);
            }
        }

        // Hash Table
        printHeader("HASH TABLE");

        for (int size : testSizes) {
            if (size <= allTrips.size()) {
                runHashTableBenchmark(allTrips, size, numRuns);
            }
        }

        // Linked List
        printHeader("LINKED LIST");

        for (int size : testSizes) {
            if (size <= allTrips.size()) {
                runLinkedListBenchmark(allTrips, size, numRuns);
            }
        }

        // Priority Queue
        System.out.println("\n=== PRIORITY QUEUE BENCHMARK (5-Run Average) ===");

        System.out.printf("%-10s | %-14s | %-14s | %-14s | %-14s | %-14s%n",
                "Records", "Insert (ns)", "RemoveMax (ns)",
                "Search (ns)", "Delete (ns)", "Traverse (ns)");

        for (int size : testSizes) {
            if (size <= allTrips.size()) {
                runPriorityQueueBenchmark(allTrips, size, numRuns);
            }
        }
    }

    // Print table header
    private static void printHeader(String name) {

        System.out.println("\n=== " + name + " BENCHMARK (5-Run Average) ===");

        System.out.printf("%-10s | %-15s | %-15s | %-15s | %-15s%n",
                "Records", "Insert (ns)", "Search (ns)",
                "Delete (ns)", "Traverse (ns)");
    }

    // Dynamic Array Benchmark
    private static void runDynamicArrayBenchmark(
            List<BikeTrip> allTrips, int size, int runs) {

        long totalInsert = 0;
        long totalSearch = 0;
        long totalDelete = 0;
        long totalTraverse = 0;

        String targetTripId = allTrips.get(size / 2).getTripId();

        for (int r = 0; r < runs; r++) {

            DynamicArray array = new DynamicArray();

            // Insert
            long start = System.nanoTime();

            for (int i = 0; i < size; i++) {
                array.insert(allTrips.get(i));
            }

            totalInsert += System.nanoTime() - start;

            // Search
            start = System.nanoTime();
            array.search(targetTripId);
            totalSearch += System.nanoTime() - start;

            // Traverse
            start = System.nanoTime();
            int count = array.traverseCount();
            totalTraverse += System.nanoTime() - start;

            if (count != size) {
    throw new IllegalStateException("Incorrect traversal count");
}

            // Delete
            start = System.nanoTime();
            array.delete(targetTripId);
            totalDelete += System.nanoTime() - start;
        }

        System.out.printf("%-10d | %-15d | %-15d | %-15d | %-15d%n",
                size,
                totalInsert / runs,
                totalSearch / runs,
                totalDelete / runs,
                totalTraverse / runs);
    }

    // Hash Table Benchmark
    private static void runHashTableBenchmark(
            List<BikeTrip> allTrips, int size, int runs) {

        long totalInsert = 0;
        long totalSearch = 0;
        long totalDelete = 0;
        long totalTraverse = 0;

        String targetTripId = allTrips.get(size / 2).getTripId();

        for (int r = 0; r < runs; r++) {

            HashTable table = new HashTable();

            // Insert
            long start = System.nanoTime();

            for (int i = 0; i < size; i++) {
                BikeTrip trip = allTrips.get(i);
                table.insert(trip.getTripId(), trip);
            }

            totalInsert += System.nanoTime() - start;

            // Search
            start = System.nanoTime();
            table.search(targetTripId);
            totalSearch += System.nanoTime() - start;

            // Traverse
            // Traverse
            start = System.nanoTime();
            int count = table.traverseCount();
            totalTraverse += System.nanoTime() - start;

            if (count != size) {
                throw new IllegalStateException("Incorrect traversal count");
}   

            // Delete
            start = System.nanoTime();
            table.delete(targetTripId);
            totalDelete += System.nanoTime() - start;
        }

        System.out.printf("%-10d | %-15d | %-15d | %-15d | %-15d%n",
                size,
                totalInsert / runs,
                totalSearch / runs,
                totalDelete / runs,
                totalTraverse / runs);
    }

    // Linked List Benchmark
    private static void runLinkedListBenchmark(
            List<BikeTrip> allTrips, int size, int runs) {

        long totalInsert = 0;
        long totalSearch = 0;
        long totalDelete = 0;
        long totalTraverse = 0;

        String targetTripId = allTrips.get(size / 2).getTripId();

        for (int r = 0; r < runs; r++) {

            LinkedList list = new LinkedList();

            // Insert
            long start = System.nanoTime();

            for (int i = 0; i < size; i++) {
                list.insert(allTrips.get(i));
            }

            totalInsert += System.nanoTime() - start;

            // Search
            start = System.nanoTime();
            list.search(targetTripId);
            totalSearch += System.nanoTime() - start;

            // Traverse
            start = System.nanoTime();
            list.traverse();
            totalTraverse += System.nanoTime() - start;

            // Delete
            start = System.nanoTime();
            list.delete(targetTripId);
            totalDelete += System.nanoTime() - start;
        }

        System.out.printf("%-10d | %-15d | %-15d | %-15d | %-15d%n",
                size,
                totalInsert / runs,
                totalSearch / runs,
                totalDelete / runs,
                totalTraverse / runs);
    }

    // Priority Queue Benchmark
    private static void runPriorityQueueBenchmark(
            List<BikeTrip> allTrips, int size, int runs) {

        long totalInsert = 0;
        long totalRemoveMax = 0;
        long totalSearch = 0;
        long totalDelete = 0;
        long totalTraverse = 0;

        Random rand = new Random(42);
        int[] priorities = new int[size];

        for (int i = 0; i < size; i++) {
            priorities[i] = rand.nextInt(100) + 1;
        }

        String targetTripId = allTrips.get(size / 2).getTripId();

        for (int r = 0; r < runs; r++) {

            PriorityQueue pq = new PriorityQueue(size);

            // Insert
            long start = System.nanoTime();

            for (int i = 0; i < size; i++) {
                pq.insert(allTrips.get(i), priorities[i]);
            }

            totalInsert += System.nanoTime() - start;

            // Search
            start = System.nanoTime();
            pq.search(targetTripId);
            totalSearch += System.nanoTime() - start;

            // Traverse
            start = System.nanoTime();
            pq.traverse();
            totalTraverse += System.nanoTime() - start;

            // Delete
            start = System.nanoTime();
            pq.delete(targetTripId);
            totalDelete += System.nanoTime() - start;

            // Remove highest priority
            start = System.nanoTime();
            pq.removeMax();
            totalRemoveMax += System.nanoTime() - start;
        }

        System.out.printf("%-10d | %-14d | %-14d | %-14d | %-14d | %-14d%n",
                size,
                totalInsert / runs,
                totalRemoveMax / runs,
                totalSearch / runs,
                totalDelete / runs,
                totalTraverse / runs);
    }
}