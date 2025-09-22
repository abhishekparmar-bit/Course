
package OOPs;

import java.time.LocalDate;
import java.util.ArrayList;

class Flight {
    private String flightId;
    private String source;
    private String destination;
    private LocalDate date;
    private int capacity;

    public Flight(String flightId, String source, String destination, LocalDate date, int capacity) {
        this.flightId = flightId;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.capacity = capacity;
    }

    // Getters
    public String getFlightId() { return flightId; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public LocalDate getDate() { return date; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return flightId + " (" + source + "->" + destination + " on " + date + ", cap=" + capacity + ")";
    }
}

class Passenger {
    private String passengerId;
    private String name;

    public Passenger(String passengerId, String name) {
        this.passengerId = passengerId;
        this.name = name;
    }

    // Getters
    public String getPassengerId() { return passengerId; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return name + " [" + passengerId + "]";
    }
}

class Booking {
    private String bookingId;
    private String flightId;
    private String passengerId;
    private LocalDate flightDate;
    private boolean traveled;

    public Booking(String bookingId, String flightId, String passengerId, LocalDate flightDate, boolean traveled) {
        this.bookingId = bookingId;
        this.flightId = flightId;
        this.passengerId = passengerId;
        this.flightDate = flightDate;
        this.traveled = traveled;
    }

    // Getters
    public String getBookingId() { return bookingId; }
    public String getFlightId() { return flightId; }
    public String getPassengerId() { return passengerId; }
    public LocalDate getFlightDate() { return flightDate; }
    public boolean isTraveled() { return traveled; }
}

class FlightService {

    // 1) Count passengers booked for each flight
    public void showPassengerCount(ArrayList<Flight> flights, ArrayList<Booking> bookings) {
        System.out.println("1) Passenger count per flight:");
        for (Flight f : flights) {
            int count = 0;
            for (Booking b : bookings) {
                if (b.getFlightId().equals(f.getFlightId())) {
                    count++;
                }
            }
            System.out.println("   " + f.getFlightId() + " -> " + count);
        }
    }

    // 2) Show flights with zero bookings
    public void showFlightsWithZeroBookings(ArrayList<Flight> flights, ArrayList<Booking> bookings) {
        System.out.println("2) Flights with zero bookings:");
        for (Flight f : flights) {
            boolean booked = false;
            for (Booking b : bookings) {
                if (b.getFlightId().equals(f.getFlightId())) {
                    booked = true;
                    break;
                }
            }
            if (!booked) {
                System.out.println("   " + f);
            }
        }
    }

    // 5) Detect overbooked flights
    public void showOverbookedFlights(ArrayList<Flight> flights, ArrayList<Booking> bookings) {
        System.out.println("3) Overbooked flights:");
        for (Flight f : flights) {
            int count = 0;
            for (Booking b : bookings) {
                if (b.getFlightId().equals(f.getFlightId())) {
                    count++;
                }
            }
            if (count > f.getCapacity()) {
                System.out.println("   " + f + " -> booked=" + count);
            }
        }
    }

    // 6) Top 3 most booked flights (simple version)
    public void showTop3Flights(ArrayList<Flight> flights, ArrayList<Booking> bookings) {
        System.out.println("4) Top 3 flights (by booking count):");

        int[] counts = new int[flights.size()];
        for (int i = 0; i < flights.size(); i++) {
            for (Booking b : bookings) {
                if (b.getFlightId().equals(flights.get(i).getFlightId())) {
                    counts[i]++;
                }
            }
        }

        // Find top 3
        for (int k = 0; k < 3; k++) {
            int maxIndex = -1;
            for (int i = 0; i < counts.length; i++) {
                if (maxIndex == -1 || counts[i] > counts[maxIndex]) {
                    maxIndex = i;
                }
            }
            if (maxIndex != -1 && counts[maxIndex] > 0) {
                System.out.println("   " + flights.get(maxIndex).getFlightId() + " -> " + counts[maxIndex] + " bookings");
                counts[maxIndex] = -1; // mark used
            }
        }
    }

    // 10) Loyal passengers (>5 bookings)
    public void showLoyalPassengers(ArrayList<Passenger> passengers, ArrayList<Booking> bookings) {
        System.out.println("5) Loyal passengers (>5 bookings):");
        for (Passenger p : passengers) {
            int count = 0;
            for (Booking b : bookings) {
                if (b.getPassengerId().equals(p.getPassengerId())) {
                    count++;
                }
            }
            if (count > 5) {
                System.out.println("   " + p + " -> " + count + " bookings");
            }
        }
    }
}

public class Flight_System {
    public static void main(String[] args) {
        ArrayList<Flight> flights = new ArrayList<>();
        flights.add(new Flight("F100", "Delhi", "Mumbai", LocalDate.now().plusDays(2), 2));
        flights.add(new Flight("F101", "Delhi", "Mumbai", LocalDate.now().plusDays(6), 3));
        flights.add(new Flight("F200", "Mumbai", "Bengaluru", LocalDate.now().plusDays(3), 150));
        flights.add(new Flight("F300", "Delhi", "Kolkata", LocalDate.now().plusDays(4), 1));

        ArrayList<Passenger> passengers = new ArrayList<>();
        passengers.add(new Passenger("P1", "Amit"));
        passengers.add(new Passenger("P2", "Riya"));
        passengers.add(new Passenger("P3", "Rahul"));
        passengers.add(new Passenger("P4", "Sara"));

        ArrayList<Booking> bookings = new ArrayList<>();
        bookings.add(new Booking("B1", "F100", "P1", LocalDate.now().plusDays(2), true));
        bookings.add(new Booking("B2", "F100", "P2", LocalDate.now().plusDays(2), true));
        bookings.add(new Booking("B3", "F100", "P3", LocalDate.now().plusDays(2), false)); // no-show
        bookings.add(new Booking("B4", "F101", "P1", LocalDate.now().plusDays(6), true));
        bookings.add(new Booking("B5", "F200", "P4", LocalDate.now().plusDays(3), true));
        bookings.add(new Booking("B6", "F300", "P2", LocalDate.now().plusDays(4), true));
        // P1 extra bookings
        bookings.add(new Booking("B7", "F200", "P1", LocalDate.now().plusDays(3), true));
        bookings.add(new Booking("B8", "F200", "P1", LocalDate.now().plusDays(3), true));
        bookings.add(new Booking("B9", "F200", "P1", LocalDate.now().plusDays(3), true));
        bookings.add(new Booking("B10", "F200", "P1", LocalDate.now().plusDays(3), true));
        bookings.add(new Booking("B11", "F200", "P1", LocalDate.now().plusDays(3), true));

        // Service
        FlightService service = new FlightService();
        service.showPassengerCount(flights, bookings);
        service.showFlightsWithZeroBookings(flights, bookings);
        service.showOverbookedFlights(flights, bookings);
        service.showTop3Flights(flights, bookings);
        service.showLoyalPassengers(passengers, bookings);
    }
}