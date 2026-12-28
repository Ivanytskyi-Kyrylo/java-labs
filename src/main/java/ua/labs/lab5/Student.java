package ua.labs.lab5;

import java.time.LocalDate;

/** A row of the students table. */
public record Student(int id, String lastName, String firstName,
                      String patronymic, LocalDate birthDate,
                      String recordBookNumber) {

    @Override
    public String toString() {
        return String.format("%2d | %-11s %-9s %-13s | %s | %s", id,
                lastName, firstName, patronymic, birthDate,
                recordBookNumber);
    }
}
