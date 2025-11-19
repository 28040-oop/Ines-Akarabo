package _28040.Q3;
import java.time.LocalDate;
import java.util.*;
import java.time.*;
public class TaxAdministrationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentID = "28040";

        System.out.println(studentID + " - Tax Administration System");
        System.out.println(studentID + " - Enter taxpayer details:");

        try {

            System.out.print(studentID + " - Enter taxpayer name: ");
            String taxpayerName = scanner.nextLine();

            System.out.print(studentID + " - Enter TIN (9 digits): ");
            String tin = scanner.nextLine();

            System.out.print(studentID + " - Enter address: ");
            String address = scanner.nextLine();

            System.out.print(studentID + " - Enter employee name: ");
            String employeeName = scanner.nextLine();

            System.out.print(studentID + " - Enter annual salary: ");
            double salary = scanner.nextDouble();

            scanner.nextLine();

            System.out.print(studentID + " - Enter declaration month: ");
            String declarationMonth = scanner.nextLine();


            TaxRecord taxRecord = new TaxRecord(
                    1, LocalDate.now(), LocalDate.now(),
                    "Rwanda Revenue Authority", "Kigali", "info@rra.gov.rw",
                    "Individual", 15.0, "IND001",
                    tin, taxpayerName, address,
                    "Tech Solutions Ltd", "987654321", "0781234567",
                    employeeName, salary, "123456789",
                    declarationMonth, salary, LocalDate.now(), 6500.0,
                    LocalDate.now(), 6500.0, "RC001", 6500.0
            );


            taxRecord.computeTax(studentID);


            System.out.println(studentID + " - ALL INSERTED DATA:");
            taxRecord.displayInfo(studentID);

        } catch (TaxDataException e) {
            System.out.println(studentID + " - Tax Data Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println(studentID + " - Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
