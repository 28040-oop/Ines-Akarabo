package _28040.Q5;
import java.time.LocalDate;
class AttendanceDepartment extends Institution {
    private String departmentName;
    private String departmentHead;

    public AttendanceDepartment(int id, LocalDate createdDate, LocalDate updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead) {
        super(id, createdDate, updatedDate, institutionName, code, address);
        if (departmentName.isEmpty() || departmentHead.isEmpty()) throw new IllegalArgumentException("Department name and head cannot be empty");

        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentHead() { return departmentHead; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Department: " + departmentName + ", Head: " + departmentHead);
    }
}
