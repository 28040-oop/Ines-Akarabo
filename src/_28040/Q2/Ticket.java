package _28040.Q2;
import java.time.LocalDate;
 final class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;

    public Ticket(int id, LocalDate createdDate, LocalDate updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears, String crewName, String role, String shift, String passengerName, int age, String gender, String contact, LocalDate bookingDate, String seatNumber, String travelClass, LocalDate paymentDate, String paymentMethod, double amountPaid, String ticketNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, gender, contact, bookingDate, seatNumber, travelClass, paymentDate, paymentMethod, amountPaid);

        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }


    public void calculateFare(String studentID) {
        double baseFare = getBaseFare();
        double taxes = baseFare * 0.15;
        double discounts = baseFare * 0.05;
        double finalFare = baseFare + taxes - discounts;

        System.out.println("\n" + studentID + " FLIGHT BOOKING SYSTEM - TICKET DETAILS");
        displayInfo(studentID);
        System.out.println(studentID + " - Ticket Number: " + ticketNumber);
        System.out.println(studentID + " - Issue Date: " + issueDate);


        System.out.println(studentID + " - FARE CALCULATION:");
        System.out.println(studentID + " - Base Fare: $" + baseFare);
        System.out.println(studentID + " - Taxes (15%): $" + taxes);
        System.out.println(studentID + " - Discounts (5%): $" + discounts);
        System.out.println(studentID + " - Final Fare: $" + finalFare);
        System.out.println(studentID + " \n");
    }
}

