public abstract class ParkingSpot {
    private static int totalSpotsCreated = 0;

    private final String spotId;
    private final int locationId;
    private boolean occupied;
    private String currentPlate;

    protected ParkingSpot(String spotId, int locationId) {
        this.spotId = spotId;
        this.locationId = locationId;
        this.occupied = false;
        this.currentPlate = null;
        totalSpotsCreated++;
    }

    public String getSpotId() {
        return spotId;
    }

    public int getLocationId() {
        return locationId;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public String getCurrentPlate() {
        return currentPlate;
    }

    public static int getTotalSpotsCreated() {
        return totalSpotsCreated;
    }

    public void occupy(String plate) {
        occupied = true;
        currentPlate = plate;
    }

    public void release() {
        occupied = false;
        currentPlate = null;
    }

    public abstract double calculateFee(int hours);

    public abstract String getSpotType();
}
