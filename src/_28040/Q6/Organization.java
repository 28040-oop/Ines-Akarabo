package _28040.Q6;

import java.time.LocalDate;

class Organization extends PayrollEntity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, LocalDate createdDate, LocalDate updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (!rssbNumber.matches("\\d{8}")) throw new IllegalArgumentException("RSSB number must be 8 digits");
        if (!contactEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) throw new IllegalArgumentException("Invalid email format");
        if (orgCode.length() < 3) throw new IllegalArgumentException("Org code must be ≥ 3 chars");

        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }
    public String getOrgCode() { return orgCode; }
    public String getRssbNumber() { return rssbNumber; }
    public String getContactEmail() { return contactEmail; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Organization: " + orgName + ", Code: " + orgCode +
                ", RSSB: " + rssbNumber + ", Email: " + contactEmail);
    }
}
