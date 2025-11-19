package _28040.Q2;
import java.time.LocalDate;
 class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, LocalDate createdDate, LocalDate updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail);
        if (baseFare <= 0) throw new IllegalArgumentException("Base fare must be greater than 0");
        if (flightNumber.isEmpty() || departure.isEmpty() || destination.isEmpty())
            throw new IllegalArgumentException("Fields cannot be empty");

        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public double getBaseFare() { return baseFare; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Flight: " + flightNumber + ", Departure: " + departure +
                ", Destination: " + destination + ", Base Fare: $" + baseFare);
    }
}

