package _28040.Q1;
import java.time.LocalDate;
class Warehouse extends Entity {
        private String warehouseName;
        private String location;
        private String contactNumber;

        public Warehouse(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location, String contactNumber) {
            super(id, createdDate, updatedDate);
            if (!contactNumber.matches("\\d{10}")) throw new IllegalArgumentException("Phone must be 10 digits");

            this.warehouseName = warehouseName;
            this.location = location;
            this.contactNumber = contactNumber;
        }


        public String getWarehouseName() { return warehouseName; }
        public String getLocation() { return location; }
        public String getContactNumber() { return contactNumber; }


        public void displayInfo(String studentID) {
            super.displayInfo(studentID);
            System.out.println(studentID + " - Warehouse: " + warehouseName + ", Location: " + location + ", Contact: " + contactNumber);
        }
    }

