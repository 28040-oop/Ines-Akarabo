package _28040.Q5;
import java.time.*;
import java.util.*;
public class AttendanceManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentID = "28040"; // Your student ID

        System.out.println(studentID + " - Attendance Management System");
        System.out.println(studentID + " - Enter student attendance details:");

        try {

            System.out.print(studentID + " - Enter student name: ");
            String studentName = scanner.nextLine();

            System.out.print(studentID + " - Enter student ID: ");
            String attendanceStudentID = scanner.nextLine();

            System.out.print(studentID + " - Enter age: ");
            int age = scanner.nextInt();

            scanner.nextLine();

            System.out.print(studentID + " - Enter session topic: ");
            String topic = scanner.nextLine();

            System.out.print(studentID + " - Enter attendance status (Present/Absent): ");
            String status = scanner.nextLine();

            System.out.print(studentID + " - Enter total present sessions: ");
            int totalPresent = scanner.nextInt();

            System.out.print(studentID + " - Enter total absent sessions: ");
            int totalAbsent = scanner.nextInt();


            AttendanceSummary summary = new AttendanceSummary(
                    1, LocalDate.now(), LocalDate.now(),
                    "University of Rwanda", "UR001", "Kigali, Rwanda",
                    "Computer Science", "Dr. Smith", "Object Oriented Programming",
                    "CS201", 4, "Dr. Johnson", "johnson@ur.ac.rw", "0781234567",
                    studentName, attendanceStudentID, age, LocalDate.now(),
                    topic, attendanceStudentID, "SESS001", status,
                    LocalDate.now(), "Medical appointment", false,
                    LocalDate.now(), totalPresent, totalAbsent
            );


            summary.generateSummary(studentID);


            System.out.println(studentID + " - ALL INSERTED DATA:");
            summary.displayInfo(studentID);

        } catch (Exception e) {
            System.out.println(studentID + " - Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
