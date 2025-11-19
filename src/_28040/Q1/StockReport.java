package _28040.Q1;
import java.time.LocalDate;
 final class StockReport extends Inventory {
    private LocalDate reportDate;
    private String remarks;

    public StockReport(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location, String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel, LocalDate purchaseDate, int purchasedQuantity, String purchaseSupplierName, LocalDate saleDate, int soldQuantity, String customerName, int totalItems, double stockValue, LocalDate reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, purchaseSupplierName, saleDate, soldQuantity, customerName, totalItems, stockValue);

        this.reportDate = reportDate;
        this.remarks = remarks;
    }


    public void generateReport(String studentID) {
        System.out.println("\n" + studentID + " STOCK MANAGEMENT SYSTEM REPORT");
        displayInfo(studentID);
        System.out.println(studentID + " - Report Date: " + reportDate);
        System.out.println(studentID + " - Remarks: " + remarks);


        double totalSalesValue = getSoldQuantity() * getUnitPrice();
        System.out.println(studentID + " - SUMMARY:");
        System.out.println(studentID + " - Total Stock Value: $" + getStockValue());
        System.out.println(studentID + " - Total Sales Value: $" + totalSalesValue);
        System.out.println(studentID + " - Items in Stock: " + getTotalItems());
        System.out.println(studentID + " \n");
    }
}

