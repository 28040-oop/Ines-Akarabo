package _28040.Q3;
import java.util.*;
import java.time.*;

class TaxDataException extends Exception {
    public TaxDataException(String message) {
        super(message);
    }
}

class TaxEntity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    public TaxEntity(int id, LocalDate createdDate, LocalDate updatedDate) throws TaxDataException {
        if (id <= 0) throw new TaxDataException("ID must be greater than 0");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getUpdatedDate() { return updatedDate; }

    public void displayInfo(String studentID) {
        System.out.println(studentID + " - Entity ID: " + id + ", Created: " + createdDate + ", Updated: " + updatedDate);
    }
}

