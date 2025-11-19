package _28040.Q4;
import java.time.LocalDate;
class Department extends Organization {
    private String deptName;
    private String deptCode;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        if (deptCode.length() < 3 || !deptCode.matches("[a-zA-Z0-9]+"))
            throw new IllegalArgumentException("Code must be alphanumeric and ≥ 3 chars");

        this.deptName = deptName;
        this.deptCode = deptCode;
    }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Department: " + deptName + ", Code: " + deptCode);
    }
}
