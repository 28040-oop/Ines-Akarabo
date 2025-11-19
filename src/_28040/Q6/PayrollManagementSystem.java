package _28040.Q6;
import java.time.*;
import java.util.*;
public class PayrollManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentID = "28040";

        System.out.println(studentID + " - Payroll Management System (RSSB)");
        System.out.println(studentID + " - Enter employee payroll details:");

        try {

            System.out.print(studentID + " - Enter employee name: ");
            String employeeName = scanner.nextLine();

            System.out.print(studentID + " - Enter employee ID (≥1000): ");
            String employeeID = scanner.nextLine();

            System.out.print(studentID + " - Enter position: ");
            String position = scanner.nextLine();

            System.out.print(studentID + " - Enter base salary: ");
            double baseSalary = scanner.nextDouble();

            System.out.print(studentID + " - Is RSSB registered? (true/false): ");
            boolean rssbRegistered = scanner.nextBoolean();

            System.out.print(studentID + " - Enter basic pay: ");
            double basicPay = scanner.nextDouble();

            System.out.print(studentID + " - Enter overtime hours: ");
            double overtimeHours = scanner.nextDouble();


            Payslip payslip = new Payslip(
                    1, LocalDate.now(), LocalDate.now(),
                    "Tech Solutions Ltd", "TEC001", "12345678",
                    "hr@techsolutions.rw", "IT Department", "IT001",
                    "John Manager", employeeID, employeeName,
                    position, baseSalary, rssbRegistered, 3, 2024,
                    LocalDate.of(2024, 3, 1), LocalDate.of(2024, 3, 31),
                    basicPay, 5000.0, 10000.0, 2000.0, 7500.0, 1500.0,
                    overtimeHours, 25.0, 5000.0, 60000.0, 11000.0, 49000.0,
                    "PSL001", LocalDate.now()
            );


            payslip.generatePayslip(studentID);

            // Display all inserted data
            System.out.println(studentID + " - ALL INSERTED DATA:");
            payslip.displayInfo(studentID);

        } catch (Exception e) {
            System.out.println(studentID + " - Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
