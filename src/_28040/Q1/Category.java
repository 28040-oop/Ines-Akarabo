package _28040.Q1;
import java.time.LocalDate;

 class Category extends Warehouse {
        private String categoryName;
        private String categoryCode;

        public Category(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location, String contactNumber, String categoryName, String categoryCode) {
            super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
            if (categoryCode.length() < 3 || !categoryCode.matches("[a-zA-Z0-9]+"))
                throw new IllegalArgumentException("Code must be alphanumeric and ≥ 3 chars");

            this.categoryName = categoryName;
            this.categoryCode = categoryCode;
        }

        public String getCategoryName() { return categoryName; }
        public String getCategoryCode() { return categoryCode; }


        public void displayInfo(String studentID) {
            super.displayInfo(studentID);
            System.out.println(studentID + " - Category: " + categoryName + ", Code: " + categoryCode);
        }
    }

