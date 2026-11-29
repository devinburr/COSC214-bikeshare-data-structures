public class TestAdvanced {

    public static void main(String[] args) {

        // Test Dynamic Array resizing
        DynamicArray array = new DynamicArray();

        for (int i = 0; i < 20; i++) {
            array.insert(new BikeTrip("Trip" + i,
                    "10:00", "10:30", "classic_bike"));
        }

        System.out.println("=== ARRAY RESIZING TEST ===");
        System.out.println("Expected size: 20");
        System.out.println("Actual size: " + array.size());
        System.out.println("Search: " + array.search("Trip19"));

        // Test Hash Table collisions
        HashTable table = new HashTable(1);

        table.insert("101",
                new BikeTrip("101", "10:00", "10:30", "classic_bike"));

        table.insert("102",
                new BikeTrip("102", "11:00", "11:30", "electric_bike"));

        System.out.println("\n=== HASH COLLISION TEST ===");
        System.out.println("Expected size: 2");
        System.out.println("Actual size: " + table.size());
        System.out.println("Search: " + table.search("101"));
        System.out.println("Search: " + table.search("102"));
    }
}