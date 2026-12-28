package ua.labs.lab4.controller;

import ua.labs.lab4.model.Faculty;
import ua.labs.lab4.model.Department;
import ua.labs.lab4.model.Human;

/** Creates a faculty using the lower level creator. */
public class FacultyCreator implements Creator<Faculty> {

    private final DepartmentCreator departmentCreator = new DepartmentCreator();

    @Override
    public Faculty create(String name, Human head) {
        return new Faculty(name, head);
    }

    public Department addDepartment(Faculty faculty, String name, Human head) {
        Department department = departmentCreator.create(name, head);
        faculty.add(department);
        return department;
    }

    public DepartmentCreator getDepartmentCreator() {
        return departmentCreator;
    }
}
