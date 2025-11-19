package _28040.Q3;
import java.time.LocalDate;
class TaxPayment extends TaxAssessment {
    private LocalDate paymentDate;
    private double paymentAmount;

    public TaxPayment(int id, LocalDate createdDate, LocalDate updatedDate, String authorityName, String region, String email, String categoryName, double rate, String code, String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact, String employeeName, double salary, String employeeTIN, String declarationMonth, double totalIncome, LocalDate assessmentDate, double assessedTax, LocalDate paymentDate, double paymentAmount) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN, declarationMonth, totalIncome, assessmentDate, assessedTax);
        if (paymentAmount <= 0) throw new TaxDataException("Payment amount must be greater than 0");

        this.paymentDate = paymentDate;
        this.paymentAmount = paymentAmount;
    }

    public LocalDate getPaymentDate() { return paymentDate; }
    public double getPaymentAmount() { return paymentAmount; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Payment: Date: " + paymentDate + ", Amount: $" + paymentAmount);
    }
}

// 10. TaxRecord class (Final class)
final class TaxRecord extends TaxPayment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, LocalDate createdDate, LocalDate updatedDate, String authorityName, String region, String email, String categoryName, double rate, String code, String tin, String taxpayerName, String address, String employerName, String employerTIN, String contact, String employeeName, double salary, String employeeTIN, String declarationMonth, double totalIncome, LocalDate assessmentDate, double assessedTax, LocalDate paymentDate, double paymentAmount, String receiptNo, double totalTax) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN, declarationMonth, totalIncome, assessmentDate, assessedTax, paymentDate, paymentAmount);

        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
    }


    public void computeTax(String studentID) {
        double salary = getSalary();
        double rate = getRate() / 100;
        double credits = 1000; // Fixed tax credit

        double calculatedTax = (salary * rate) - credits;
        if (calculatedTax < 0) calculatedTax = 0;

        System.out.println("\n" + studentID + " TAX ADMINISTRATION SYSTEM - TAX CALCULATION ");
        displayInfo(studentID);
        System.out.println(studentID + " - Receipt No: " + receiptNo);


        System.out.println(studentID + " - TAX CALCULATION BREAKDOWN:");
        System.out.println(studentID + " - Annual Salary: $" + salary);
        System.out.println(studentID + " - Tax Rate: " + getRate() + "%");
        System.out.println(studentID + " - Taxable Amount: $" + (salary * rate));
        System.out.println(studentID + " - Tax Credits: $" + credits);
        System.out.println(studentID + " - Calculated Tax: $" + calculatedTax);
        System.out.println(studentID + " - Total Tax Paid: $" + totalTax);
        System.out.println(studentID + " \n");
    }
}

