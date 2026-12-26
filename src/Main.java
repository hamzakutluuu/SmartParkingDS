import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ParkingMap map = createParkingMap();
        ParkingLot lot = createParkingLot(map);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Smart Parking ===");
            System.out.println("1. Park vehicle");
            System.out.println("2. Checkout vehicle");
            System.out.println("3. Show available spots");
            System.out.println("0. Exit");

            int choice = readInt(scanner, "Choice: ", 0, 3);

            if (choice == 0) {
                System.out.println("Goodbye.");
                break;
            }

            if (choice == 1) {
                parkVehicle(scanner, lot);
            } else if (choice == 2) {
                checkoutVehicle(scanner, lot);
            } else if (choice == 3) {
                System.out.println(
                        "Available spots: " + lot.getAvailableSpotCount()
                );
            }
        }

        scanner.close();
    }

    private static ParkingMap createParkingMap() {
        ParkingMap map = new ParkingMap(6);

        // 0 = entrance
        // 1 and 3 = junctions
        // 2 = C-1, 4 = E-1, 5 = C-2
        map.addRoad(0, 1);
        map.addRoad(1, 2);
        map.addRoad(1, 3);
        map.addRoad(3, 4);
        map.addRoad(3, 5);

        return map;
    }

    private static ParkingLot createParkingLot(ParkingMap map) {
        ParkingLot lot = new ParkingLot(map);

        lot.addSpot(new CompactSpot("C-1", 2));
        lot.addSpot(new EVSpot("E-1", 4, 15.0));
        lot.addSpot(new CompactSpot("C-2", 5));

        lot.addSubscription(new SubscriptionPass("34ABC123", 0.20));

        return lot;
    }

    private static void parkVehicle(Scanner scanner, ParkingLot lot) {
        System.out.print("License plate: ");
        String plate = scanner.nextLine().trim();

        int entryHour = readInt(scanner, "Entry hour (0-23): ", 0, 23);
        int entranceId = readInt(scanner, "Map entry point (0-5): ", 0, 5);

        System.out.print("Prefer an EV spot? (y/n): ");
        boolean preferEV = scanner.nextLine().trim().equalsIgnoreCase("y");

        try {
            ParkingTicket ticket = lot.parkVehicle(
                    plate,
                    entryHour,
                    entranceId,
                    preferEV
            );

            if (ticket == null) {
                System.out.println("No suitable spot, or this plate is already parked.");
            } else {
                System.out.println("Ticket #" + ticket.getTicketId());
                System.out.println("Assigned spot: " + ticket.getSpotId());
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void checkoutVehicle(Scanner scanner, ParkingLot lot) {
        System.out.print("License plate: ");
        String plate = scanner.nextLine().trim();

        int exitHour = readInt(scanner, "Exit hour (0-23): ", 0, 23);

        try {
            double fee = lot.checkoutVehicle(plate, exitHour);

            if (fee < 0) {
                System.out.println("No active ticket found for that plate.");
            } else {
                System.out.println("Parking fee: " + ParkingLot.formatFee(fee));
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static int readInt(
            Scanner scanner,
            String prompt,
            int minimum,
            int maximum
    ) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);

                if (value >= minimum && value <= maximum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Show the same message below for non-numeric input.
            }

            System.out.println(
                    "Enter a whole number from " + minimum + " to " + maximum + "."
            );
        }
    }
}
