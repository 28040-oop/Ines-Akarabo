package _28040.Q5;
import java.time.LocalDate;
final class AttendanceSummary extends LeaveRequest {
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, LocalDate createdDate, LocalDate updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, LocalDate sessionDate, String topic, String recordStudentID, String sessionID, String status, LocalDate requestDate, String reason, boolean approved, LocalDate reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age, sessionDate, topic, recordStudentID, sessionID, status, requestDate, reason, approved);

        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }


    public void generateSummary(String studentID) {
        int totalSessions = totalPresent + totalAbsent;
        double attendanceRate = totalSessions > 0 ? (double) totalPresent / totalSessions * 100 : 0;

        System.out.println("\n" + studentID + "ATTENDANCE MANAGEMENT SYSTEM REPORT");
        displayInfo(studentID);
        System.out.println(studentID + " - Report Date: " + reportDate);


        System.out.println(studentID + " - ATTENDANCE SUMMARY:");
        System.out.println(studentID + " - Total Present: " + totalPresent);
        System.out.println(studentID + " - Total Absent: " + totalAbsent);
        System.out.println(studentID + " - Total Sessions: " + totalSessions);
        System.out.println(studentID + " - Attendance Rate: " + String.format("%.2f", attendanceRate) + "%");

        if (attendanceRate >= 80) {
            System.out.println(studentID + " - Status: Excellent Attendance");
        } else if (attendanceRate >= 60) {
            System.out.println(studentID + " - Status: Good Attendance");
        } else {
            System.out.println(studentID + " - Status: Poor Attendance - Needs Improvement");
        }
        System.out.println(studentID + "\n");
    }
}

