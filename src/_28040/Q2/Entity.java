package _28040.Q2;
import java.time.LocalDate;
import java.util.*;
import java.time.*;
class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) {
            if (id <= 0) throw new IllegalArgumentException("ID must be greater than 0");
            if (createdDate == null || updatedDate == null) throw new IllegalArgumentException("Dates cannot be null");

            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }

        public int getId() {
            return id;
        }

        public LocalDate getCreatedDate() {
            return createdDate;
        }

        public LocalDate getUpdatedDate() {
            return updatedDate;
        }

        public void displayInfo(String studentID) {
            System.out.println(studentID + " - Entity ID: " + id + ", Created: " + createdDate + ", Updated: " + updatedDate);
        }
    }


