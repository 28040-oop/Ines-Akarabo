package _28040.Q2;
import java.util.*;
import java.time.*;
public class FlightBookingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentID = "28040";

        System.out.println(studentID + " - Flight Booking System");
        System.out.println(studentID + " - Enter booking details:");

        try {

            System.out.print(studentID + " - Enter passenger name: ");
            String passengerName = scanner.nextLine();

            System.out.print(studentID + " - Enter age: ");
            int age = scanner.nextInt();

            scanner.nextLine();

            System.out.print(studentID + " - Enter gender (Male/Female/Other): ");
            String gender = scanner.nextLine();

            System.out.print(studentID + " - Enter contact number: ");
            String contact = scanner.nextLine();

            System.out.print(studentID + " - Enter seat number: ");
            String seatNumber = scanner.nextLine();

            System.out.print(studentID + " - Enter travel class (Economy/Business/First): ");
            String travelClass = scanner.nextLine();

            System.out.print(studentID + " - Enter payment method: ");
            String paymentMethod = scanner.nextLine();


            Ticket ticket = new Ticket(
                    1, LocalDate.now(), LocalDate.now(),
                    "Kigali International Airport", "KGL", "Kigali",
                    "RwandAir", "WB", "info@rwandair.com",
                    "WB101", "Kigali", "Nairobi", 350.0,
                    "John Smith", "P123456", 10,
                    "Alice Brown", "Flight Attendant", "Day",
                    passengerName, age, gender, contact,
                    LocalDate.now(), seatNumber, travelClass,
                    LocalDate.now(), paymentMethod, 350.0,
                    "TKT001", LocalDate.now()
            );


            ticket.calculateFare(studentID);


            System.out.println(studentID + " - ALL INSERTED DATA:");
            ticket.displayInfo(studentID);

        } catch (Exception e) {
            System.out.println(studentID + " - Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

