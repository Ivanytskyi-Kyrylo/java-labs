package ua.labs.lab4.controller;

import ua.labs.lab4.model.Sex;
import ua.labs.lab4.model.Student;

/** Creates students. */
public class StudentCreator {

    public Student create(String firstName, String lastName,
                          String patronymic, Sex sex) {
        return new Student(firstName, lastName, patronymic, sex);
    }
}
