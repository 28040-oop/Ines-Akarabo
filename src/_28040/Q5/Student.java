package _28040.Q5;
import java.util.*;
import java.time.*;
import java.time.LocalDate;
class Student extends Instructor {
    private String studentName;
    private String studentID;
    private int age;

    public Student(int id, LocalDate createdDate, LocalDate updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone);
        if (age <= 0) throw new IllegalArgumentException("Age must be greater than 0");

        this.studentName = studentName;
        this.studentID = studentID;
        this.age = age;
    }

    public String getStudentName() { return studentName; }
    public String getStudentID() { return studentID; }
    public int getAge() { return age; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Student: " + this.studentName + ", ID: " + this.studentID + ", Age: " + age);
    }
}

