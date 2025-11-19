package _28040.Q2;
import java.time.LocalDate;
class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;

    public Airport(int id, LocalDate createdDate, LocalDate updatedDate, String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        if (!code.matches("[A-Z]{3}")) throw new IllegalArgumentException("Airport code must be 3 uppercase letters");

        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }

    public String getAirportName() { return airportName; }
    public String getCode() { return code; }
    public String getLocation() { return location; }


    public void displayInfo(String studentID) {
        super.displayInfo(studentID);
        System.out.println(studentID + " - Airport: " + airportName + ", Code: " + code + ", Location: " + location);
    }
}

