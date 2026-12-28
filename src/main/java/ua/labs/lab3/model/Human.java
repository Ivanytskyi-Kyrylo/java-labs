package ua.labs.lab3.model;

/** A person. */
public class Human {

    private final String firstName;
    private final String lastName;
    private final String patronymic;
    private final Sex sex;

    public Human(String firstName, String lastName,
                 String patronymic, Sex sex) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.patronymic = patronymic;
        this.sex = sex;
    }

    public Sex getSex() {
        return sex;
    }

    @Override
    public String toString() {
        return lastName + " " + firstName + " " + patronymic;
    }
}
