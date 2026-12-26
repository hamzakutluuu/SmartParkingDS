# Smart Parking Lot System

**Course:** Data Structures
**Student:** [Hamza Kutlu]
**Project:** Smart Parking Lot and Subscription Management System

## 1. Project Overview

This project is a console-based smart parking lot system written in Java. It manages compact and electric vehicle parking spots, assigns a suitable available spot, creates parking tickets, calculates parking fees, and applies subscription discounts.

The project also represents the parking area as a graph. When a vehicle arrives, the system uses Breadth-First Search (BFS) to calculate distances from the selected entry point and assigns the nearest available spot.

## 2. Features

- Park a vehicle at an available spot.
- Prefer an electric vehicle spot when requested.
- Reject a second active parking request for the same license plate.
- Create a ticket containing the vehicle plate, spot, and entry hour.
- Calculate checkout fees based on parking duration and spot type.
- Apply a subscription discount.
- Show the number of available spots.
- Find spot distances from a map entry point using BFS.

## 3. Design and Data Structures

### Main classes

- `ParkingSpot` is the abstract base class for parking spots. It stores the spot ID, map location, occupancy state, and current license plate.
- `CompactSpot` calculates fees for compact parking.
- `EVSpot` calculates fees for electric vehicle parking, including a charging fee.
- `ParkingTicket` stores ticket details and assigns a unique ticket ID.
- `SubscriptionPass` stores a license plate and its discount rate.
- `ParkingMap` stores the parking layout and calculates distances using BFS.
- `ParkingLot` coordinates parking spots, tickets, subscriptions, and spot assignment.
- `Main` creates the example parking layout and provides the console menu.

### Data structures

- Princeton algs4 `Graph` stores the map locations and roads.
- `ArrayDeque` stores vertices waiting to be visited during BFS.
- `ArrayList` stores the parking spots.
- Princeton algs4 `ST` stores active tickets and subscription passes by license plate.
- Arrays store BFS visitation state and distances.

## 4. Map and Spot Assignment

The example map uses six numbered locations:

- Location 0 is the entry point.
- Locations 1 and 3 are junctions.
- Locations 2, 4, and 5 contain spots C-1, E-1, and C-2.

Each road is an edge in the algs4 `Graph`. The graph is unweighted, so each road contributes one step to the distance.

After BFS calculates distances from the selected entry point, the parking lot scans its spots. It ignores occupied or unreachable spots and selects the available spot with the smallest distance. If EV preference is selected, it first searches for the nearest available EV spot. If there is no available EV spot, it searches all spot types.

When multiple suitable spots have the same distance, the first one in the spot list is selected.

## 5. BFS Algorithm

BFS starts by marking the selected entry point as visited and adding it to a queue. It repeatedly removes the next location from the queue and checks its adjacent locations. Each unvisited neighbor is marked, assigned a distance one greater than the current location, and added to the queue.

The algorithm returns an array of distances. A distance of `-1` means that the location cannot be reached from the selected entry point.

### Complexity

Let `V` be the number of map locations and `E` the number of roads.

- BFS time complexity: `O(V + E)`
- BFS additional space: `O(V)`
- Scanning the parking spots: `O(n)`, where `n` is the number of spots
- Overall spot assignment: `O(V + E + n)`

The BFS traversal is implemented in the project code. The algs4 `Graph` class stores the map and its adjacency relationships.

## 6. Fee Calculation

Compact spots cost 40 TRY per hour. EV spots cost 50 TRY per hour plus the configured charging fee per hour.

The checkout duration is calculated using the entry and exit hours. The calculation supports a checkout after midnight. If the entry and exit hour are equal, the system charges for one hour.

A subscription pass reduces the calculated fee by its discount rate. The example subscription for plate `34ABC123` has a 20% discount.

## 7. Testing

Manual test cases and observed results are recorded in `Test_Results.md`. They cover normal parking, EV preference, duplicate plates, a full parking lot, overnight checkout, subscription discounts, and checkout with an unknown ticket.

## 8. How to Compile and Run

The project uses the Princeton algs4 library stored in `lib/algs4.jar`.

From the project root, compile and run with:

```powershell
javac -cp "lib\algs4.jar" -d out src\*.java
java -cp "out;lib\algs4.jar" Main
