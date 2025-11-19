package _28040.Q6;
import java.time.LocalDate;
final class Payslip extends Payroll {
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, LocalDate startDate, LocalDate endDate, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus, double grossSalary, double totalDeductions, double netSalary, String payslipNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus, grossSalary, totalDeductions, netSalary);

        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }


    public void generatePayslip(String studentID) {
        double basicPay = getBasicPay();
        double transport = getTransportAllowance();
        double housing = getHousingAllowance();
        double overtime = getOvertimeHours() * getOvertimeRate();
        double bonus = getBonus();


        double rssb = basicPay * 0.05;


        double taxableIncome = basicPay + transport + housing + overtime + bonus;
        double paye = taxableIncome > 30000 ? taxableIncome * 0.20 : taxableIncome * 0.15;

        double loan = getLoanDeduction();
        double totalDeductions = rssb + paye + loan;
        double grossSalary = basicPay + transport + housing + overtime + bonus;
        double netSalary = grossSalary - totalDeductions;

        System.out.println("\n" + studentID + " PAYROLL MANAGEMENT SYSTEM - PAYSLIP ");
        displayInfo(studentID);
        System.out.println(studentID + " - Payslip No: " + payslipNumber);
        System.out.println(studentID + " - Issue Date: " + issueDate);


        System.out.println(studentID + " - SALARY BREAKDOWN:");
        System.out.println(studentID + " - Basic Pay: $" + basicPay);
        System.out.println(studentID + " - Transport Allowance: $" + transport);
        System.out.println(studentID + " - Housing Allowance: $" + housing);
        System.out.println(studentID + " - Overtime Pay: $" + overtime);
        System.out.println(studentID + " - Bonus: $" + bonus);
        System.out.println(studentID + " - Gross Salary: $" + grossSalary);

        System.out.println(studentID + " - DEDUCTIONS:");
        System.out.println(studentID + " - RSSB Contribution (5%): $" + rssb);
        System.out.println(studentID + " - PAYE Tax: $" + paye);
        System.out.println(studentID + " - Loan Deduction: $" + loan);
        System.out.println(studentID + " - Total Deductions: $" + totalDeductions);

        System.out.println(studentID + " - NET SALARY: $" + netSalary);
        System.out.println(studentID + " \n");
    }
}

