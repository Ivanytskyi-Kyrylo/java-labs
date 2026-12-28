package ua.labs.lab4.model;

/** A student is a human. */
public class Student extends Human {

    public Student(String firstName, String lastName,
                   String patronymic, Sex sex) {
        super(firstName, lastName, patronymic, sex);
    }
}
