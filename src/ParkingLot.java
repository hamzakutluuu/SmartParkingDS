import edu.princeton.cs.algs4.ST;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private final List<ParkingSpot> spots = new ArrayList<>();
    private final ST<String, ParkingTicket> activeTickets = new ST<>();
    private final ST<String, SubscriptionPass> passes = new ST<>();
    private final ParkingMap parkingMap;

    public ParkingLot(ParkingMap parkingMap) {
        this.parkingMap = parkingMap;
    }

    public void addSpot(ParkingSpot spot) {
        if (spot.getLocationId() < 0
                || spot.getLocationId() >= parkingMap.getVertexCount()) {
            throw new IllegalArgumentException(
                    "Park yerinin konumu harita sınırlarının dışında."
            );
        }

        spots.add(spot);
    }

    public void addSubscription(SubscriptionPass pass) {
        passes.put(pass.getLicensePlate(), pass);
    }

    public ParkingTicket parkVehicle(
            String plate,
            int entryHour,
            int entranceId,
            boolean preferEV
    ) {
        checkHour(entryHour);

        String normalizedPlate = normalizePlate(plate);

        if (activeTickets.contains(normalizedPlate)) {
            return null;
        }

        int[] distances = parkingMap.distancesFrom(entranceId);
        ParkingSpot chosenSpot = findClosestSpot(distances, preferEV);

        if (chosenSpot == null) {
            return null;
        }

        chosenSpot.occupy(normalizedPlate);

        ParkingTicket ticket = new ParkingTicket(
                normalizedPlate,
                chosenSpot.getSpotId(),
                entryHour
        );

        activeTickets.put(normalizedPlate, ticket);
        return ticket;
    }

    private ParkingSpot findClosestSpot(int[] distances, boolean preferEV) {
        if (preferEV) {
            ParkingSpot closestEVSpot = findClosestSpotOfType(distances, true);
            if (closestEVSpot != null) {
                return closestEVSpot;
            }
        }

        return findClosestSpotOfType(distances, false);
    }

    private ParkingSpot findClosestSpotOfType(
            int[] distances,
            boolean EVOnly
    ) {
        ParkingSpot bestSpot = null;
        int bestDistance = Integer.MAX_VALUE;

        for (ParkingSpot spot : spots) {
            int location = spot.getLocationId();
            int distance = distances[location];

            if (spot.isOccupied() || distance < 0) {
                continue;
            }

            if (EVOnly && !(spot instanceof EVSpot)) {
                continue;
            }

            if (distance < bestDistance) {
                bestDistance = distance;
                bestSpot = spot;
            }
        }

        return bestSpot;
    }

    public double checkoutVehicle(String plate, int exitHour) {
        checkHour(exitHour);

        String normalizedPlate = normalizePlate(plate);
        ParkingTicket ticket = activeTickets.get(normalizedPlate);

        if (ticket == null) {
            return -1.0;
        }

        activeTickets.delete(normalizedPlate);

        ParkingSpot spot = findSpotById(ticket.getSpotId());
        if (spot == null) {
            return 0.0;
        }

        int hours = (exitHour - ticket.getEntryHour() + 24) % 24;
        if (hours == 0) {
            hours = 1;
        }

        double fee = spot.calculateFee(hours);
        spot.release();

        SubscriptionPass pass = passes.get(normalizedPlate);
        if (pass != null) {
            fee = pass.applyDiscount(fee);
        }

        return fee;
    }

    private ParkingSpot findSpotById(String spotId) {
        for (ParkingSpot spot : spots) {
            if (spot.getSpotId().equals(spotId)) {
                return spot;
            }
        }
        return null;
    }

    public int getAvailableSpotCount() {
        int count = 0;

        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied()) {
                count++;
            }
        }

        return count;
    }

    public static String formatFee(double amount) {
        return String.format("%.2f TRY", amount);
    }

    private void checkHour(int hour) {
        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Saat 0 ile 23 arasında olmalı.");
        }
    }

    private String normalizePlate(String plate) {
        if (plate == null || plate.trim().isEmpty()) {
            throw new IllegalArgumentException("Plaka boş olamaz.");
        }

        return plate.trim().toUpperCase();
    }
}
