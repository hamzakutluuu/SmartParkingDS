public class EVSpot extends ParkingSpot {
    private static final double BASE_RATE = 50.0;
    private final double chargingFeePerHour;

    public EVSpot(String spotId, int locationId, double chargingFeePerHour) {
        super(spotId, locationId);
        this.chargingFeePerHour = chargingFeePerHour;
    }

    @Override
    public double calculateFee(int hours) {
        int validHours = Math.max(1, hours);
        return validHours * (BASE_RATE + chargingFeePerHour);
    }

    @Override
    public String getSpotType() {
        return "EV";
    }
}
