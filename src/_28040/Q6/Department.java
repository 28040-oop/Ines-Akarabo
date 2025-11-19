package _28040.Q6;
import java.time.LocalDate;
class PayrollDepartment extends Organization {
    private String deptName;
    private String deptCode;
    private String managerName;

    public PayrollDepartment(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);
        if (deptCode.length() < 3) throw new IllegalArgumentException("Dept code must be ≥ 3 chars");
        if (deptName.isEmpty() || managerName.isEmpty()) throw new IllegalArgumentException("Names cannot be empty");

        this.deptName = deptName;
        this.deptCode = deptCode;
        this.managerName = managerName;
    }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }
    public String getManagerName() { return managerName; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Department: " + deptName + ", Code: " + deptCode + ", Manager: " + managerName);
    }
}

