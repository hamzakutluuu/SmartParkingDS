public class ParkingTicket {
    private static int nextTicketId = 1000;

    private final int ticketId;
    private final String licensePlate;
    private final String spotId;
    private final int entryHour;

    public ParkingTicket(String licensePlate, String spotId, int entryHour) {
        this.ticketId = nextTicketId++;
        this.licensePlate = licensePlate;
        this.spotId = spotId;
        this.entryHour = entryHour;
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getSpotId() {
        return spotId;
    }

    public int getEntryHour() {
        return entryHour;
    }
}
