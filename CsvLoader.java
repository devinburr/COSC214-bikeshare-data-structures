public class BikeTrip {
    private String tripId;
    private int duration;
    private String startStation;
    private String endStation;

    public BikeTrip(String tripId, int duration, String startStation, String endStation) {
        this.tripId = tripId;
        this.duration = duration;
        this.startStation = startStation;
        this.endStation = endStation;
    }

    public String getTripId() {
        return tripId;
    }

    public int getDuration() {
        return duration;
    }

    public String getStartStation() {
        return startStation;
    }

    public String getEndStation() {
        return endStation;
    }

    @Override
    public String toString() {
        return "Trip ID: " + tripId + " | Duration: " + duration + "s | From: " + startStation + " To: " + endStation;
    }
}
