package _28040.Q1;


import java.util.*;
import java.time.*;
 public class main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentID = "28040";

        System.out.println(studentID + " - Stock Management System");
        System.out.println(studentID + " - Enter product details:");

        try {

            System.out.print(studentID + " - Enter product name: ");
            String productName = scanner.nextLine();

            System.out.print(studentID + " - Enter unit price: ");
            double unitPrice = scanner.nextDouble();

            System.out.print(studentID + " - Enter stock limit: ");
            int stockLimit = scanner.nextInt();

            System.out.print(studentID + " - Enter quantity available: ");
            int quantityAvailable = scanner.nextInt();

            scanner.nextLine();

            System.out.print(studentID + " - Enter supplier name: ");
            String supplierName = scanner.nextLine();


            StockReport report = new StockReport(
                    1, LocalDate.now(), LocalDate.now(),
                    "Main Warehouse", "Kigali", "0781234567",
                    "Electronics", "ELC001", supplierName,
                    "supplier@tech.com", "0787654321", productName,
                    unitPrice, stockLimit, quantityAvailable, 10,
                    LocalDate.now(), 30, supplierName,
                    LocalDate.now(), 5, "John Doe",
                    150, 180000.0, LocalDate.now(), "Monthly stock report"
            );


            report.generateReport(studentID);


            System.out.println(studentID + " - ALL INSERTED DATA:");
            report.displayInfo(studentID);

        } catch (Exception e) {
            System.out.println(studentID + " - Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}


