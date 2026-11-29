public class TestStructures {

    public static void main(String[] args) {

        // Create sample trips
        BikeTrip trip1 = new BikeTrip("101", "10:00", "10:30", "B1");
        BikeTrip trip2 = new BikeTrip("102", "11:00", "11:30", "B2");
        BikeTrip trip3 = new BikeTrip("103", "12:00", "12:30", "B3");

        // Test Dynamic Array
        DynamicArray array = new DynamicArray();

        System.out.println("=== DYNAMIC ARRAY TEST ===");

        array.insert(trip1);
        array.insert(trip2);
        array.insert(trip3);

        System.out.println("Size: " + array.size());
        System.out.println("Search: " + array.search("102"));
        System.out.println("Delete: " + array.delete("102"));
        System.out.println("New size: " + array.size());

        System.out.println("Remaining trips:");
        array.traverse();

        // Test Hash Table
        HashTable table = new HashTable();

        System.out.println("\n=== HASH TABLE TEST ===");

        table.insert("101", trip1);
        table.insert("102", trip2);
        table.insert("103", trip3);

        System.out.println("Size: " + table.size());
        System.out.println("Search: " + table.search("102"));
        System.out.println("Delete: " + table.delete("102"));
        System.out.println("New size: " + table.size());

        System.out.println("Remaining trips:");
        table.traverse();
    }
}