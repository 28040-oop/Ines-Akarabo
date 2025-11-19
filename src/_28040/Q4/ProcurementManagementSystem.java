package _28040.Q4;
import java.util.*;
import java.time.*;
public class ProcurementManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentID = "28040";

        System.out.println(studentID + " - Procurement Management System");
        System.out.println(studentID + " - Enter procurement details:");

        try {

            System.out.print(studentID + " - Enter supplier name: ");
            String supplierName = scanner.nextLine();

            System.out.print(studentID + " - Enter supplier TIN (9 digits): ");
            String supplierTIN = scanner.nextLine();

            System.out.print(studentID + " - Enter product name: ");
            String productName = scanner.nextLine();

            System.out.print(studentID + " - Enter unit price: ");
            double unitPrice = scanner.nextDouble();

            System.out.print(studentID + " - Enter quantity: ");
            int quantity = scanner.nextInt();

            scanner.nextLine();

            System.out.print(studentID + " - Enter inspection status (Passed/Failed): ");
            String inspectionStatus = scanner.nextLine();


            ProcurementReport report = new ProcurementReport(
                    1, LocalDate.now(), LocalDate.now(),
                    "Tech Solutions Ltd", "Kigali Heights", "procurement@techsolutions.rw",
                    "IT Department", "IT001", supplierName,
                    supplierTIN, "0781234567", productName,
                    unitPrice, quantity, "PO001", LocalDate.now(),
                    unitPrice * quantity, LocalDate.now().plusDays(7), "John Delivery",
                    "Quality Check", inspectionStatus, "All items inspected",
                    "INV001", unitPrice * quantity, LocalDate.now(), "Monthly procurement summary"
            );


            report.calculateTotal(studentID);


            System.out.println(studentID + " - ALL INSERTED DATA:");
            report.displayInfo(studentID);

        } catch (Exception e) {
            System.out.println(studentID + " - Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
