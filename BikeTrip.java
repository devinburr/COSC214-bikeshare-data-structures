public class BikeTrip {

    public String rideId;
    public String startTime;
    public String endTime;
    public String bikeId;

    // Constructor
    public BikeTrip(String tripId, String startTime,
                    String endTime, String bikeId) {

        this.rideId = tripId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.bikeId = bikeId;
    }

    // Get trip ID
    public String getTripId() {
        return rideId;
    }

    // Display trip information
    public String toString() {
        return rideId + " | " + startTime + " | "
                + endTime + " | " + bikeId;
    }
}
