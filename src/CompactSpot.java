public class CompactSpot extends ParkingSpot {
    private static final double HOURLY_RATE = 40.0;

    public CompactSpot(String spotId, int locationId) {
        super(spotId, locationId);
    }

    @Override
    public double calculateFee(int hours) {
        return Math.max(1, hours) * HOURLY_RATE;
    }

    @Override
    public String getSpotType() {
        return "COMPACT";
    }
}
