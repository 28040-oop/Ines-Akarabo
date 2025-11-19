package _28040.Q4;
import java.time.LocalDate;
class Organization extends Entity {
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (!contactEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) throw new IllegalArgumentException("Invalid email format");

        this.orgName = orgName;
        this.address = address;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }
    public String getAddress() { return address; }
    public String getContactEmail() { return contactEmail; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Organization: " + orgName + ", Address: " + address + ", Email: " + contactEmail);
    }
}

