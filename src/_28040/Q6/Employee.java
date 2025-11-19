package _28040.Q6;
import java.time.LocalDate;
class PayrollEmployee extends PayrollDepartment {
    private String employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public PayrollEmployee(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName);
        if (Integer.parseInt(employeeID) < 1000) throw new IllegalArgumentException("Employee ID must be ≥ 1000");
        if (baseSalary <= 0) throw new IllegalArgumentException("Base salary must be greater than 0");

        this.employeeID = employeeID;
        this.fullName = fullName;
        this.position = position;
        this.baseSalary = baseSalary;
        this.rssbRegistered = rssbRegistered;
    }

    public String getEmployeeID() { return employeeID; }
    public String getFullName() { return fullName; }
    public String getPosition() { return position; }
    public double getBaseSalary() { return baseSalary; }
    public boolean isRssbRegistered() { return rssbRegistered; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Employee: " + fullName + ", ID: " + employeeID +
                ", Position: " + position + ", Salary: $" + baseSalary + ", RSSB: " + rssbRegistered);
    }
}
