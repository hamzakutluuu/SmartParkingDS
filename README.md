# Smart Parking Lot System

A Java console application that manages parking spots, parking tickets,
EV spot preferences, and subscription discounts.

## Features

- Assigns the nearest available parking spot using BFS.
- Supports compact and EV parking spots.
- Allows the driver to prefer an EV spot.
- Rejects a second active parking request for the same license plate.
- Calculates parking fees, including overnight parking.
- Applies subscription discounts.
- Uses Princeton algs4 `Graph` and `ST`.

## Project Structure

- `src/Main.java` — console menu and example parking map
- `src/ParkingLot.java` — parking, ticket, and fee management
- `src/ParkingMap.java` — graph and BFS distance calculation
- `src/ParkingSpot.java` — abstract parking spot class
- `src/CompactSpot.java` — compact spot fee calculation
- `src/EVSpot.java` — EV spot fee calculation
- `src/ParkingTicket.java` — parking ticket information
- `src/SubscriptionPass.java` — subscription discount information
- `docs/Test_Results.md` — manual test cases and observed results
- `docs/Technical_Report.md` — technical report
- `lib/algs4.jar` — Princeton algs4 library

## Requirements

- Java
- Princeton algs4 library at `lib/algs4.jar`

## Compile and Run

Run these commands from the project root:

```powershell
javac -cp "lib\algs4.jar" -d out src\*.java
java -cp "out;lib\algs4.jar" Main
