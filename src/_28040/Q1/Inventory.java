package _28040.Q1;
 import java.time.LocalDate;
  class Inventory extends Sale {
     private int totalItems;
     private double stockValue;

     public Inventory(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location, String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel, LocalDate purchaseDate, int purchasedQuantity, String purchaseSupplierName, LocalDate saleDate, int soldQuantity, String customerName, int totalItems, double stockValue) {
         super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, purchaseSupplierName, saleDate, soldQuantity, customerName);
         if (totalItems < 0 || stockValue < 0) throw new IllegalArgumentException("Values cannot be negative");

         this.totalItems = totalItems;
         this.stockValue = stockValue;
     }

     public int getTotalItems() { return totalItems; }
     public double getStockValue() { return stockValue; }


     public void displayInfo(String studentID) {
         super.displayInfo(studentID);
         System.out.println(studentID + " - Inventory: Total Items: " + totalItems + ", Stock Value: $" + stockValue);
     }
 }

