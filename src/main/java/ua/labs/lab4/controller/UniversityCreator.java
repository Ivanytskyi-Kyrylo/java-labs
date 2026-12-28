package ua.labs.lab4.controller;

import ua.labs.lab4.model.University;
import ua.labs.lab4.model.Faculty;
import ua.labs.lab4.model.Human;

/** Creates a university using the lower level creator. */
public class UniversityCreator implements Creator<University> {

    private final FacultyCreator facultyCreator = new FacultyCreator();

    @Override
    public University create(String name, Human head) {
        return new University(name, head);
    }

    public Faculty addFaculty(University university, String name, Human head) {
        Faculty faculty = facultyCreator.create(name, head);
        university.add(faculty);
        return faculty;
    }

    public FacultyCreator getFacultyCreator() {
        return facultyCreator;
    }
}
