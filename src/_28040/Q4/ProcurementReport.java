package _28040.Q4;
import java.time.LocalDate;
final class ProcurementReport extends Invoice {
    private LocalDate reportDate;
    private String summary;

    public ProcurementReport(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode, String supplierName, String supplierTIN, String contact, String productName, double unitPrice, int quantity, String poNumber, LocalDate orderDate, double totalAmount, LocalDate deliveryDate, String deliveredBy, String inspectionName, String status, String remarks, String invoiceNo, double invoiceAmount, LocalDate reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate, totalAmount, deliveryDate, deliveredBy, inspectionName, status, remarks, invoiceNo, invoiceAmount);

        this.reportDate = reportDate;
        this.summary = summary;
    }


    public void calculateTotal(String studentID) {
        double total = getInvoiceAmount();

        System.out.println("\n" + studentID + "  PROCUREMENT MANAGEMENT SYSTEM REPORT ");
        displayInfo(studentID);
        System.out.println(studentID + " - Report Date: " + reportDate);
        System.out.println(studentID + " - Summary: " + summary);


        System.out.println(studentID + " - FINANCIAL SUMMARY:");
        System.out.println(studentID + " - Product Cost: $" + (getUnitPrice() * getQuantity()));
        System.out.println(studentID + " - Purchase Order Total: $" + getTotalAmount());
        System.out.println(studentID + " - Invoice Amount: $" + getInvoiceAmount());
        System.out.println(studentID + " - Total Procurement Value: $" + total);
        System.out.println(studentID + " \n");
    }
}

