package ua.labs.lab4;

import ua.labs.lab4.controller.DepartmentCreator;
import ua.labs.lab4.controller.FacultyCreator;
import ua.labs.lab4.controller.GroupCreator;
import ua.labs.lab4.controller.UniversityCreator;
import ua.labs.lab4.model.Department;
import ua.labs.lab4.model.Faculty;
import ua.labs.lab4.model.Group;
import ua.labs.lab4.model.Human;
import ua.labs.lab4.model.Sex;
import ua.labs.lab4.model.Student;
import ua.labs.lab4.model.University;

/** Entry point. */
public class Run {

    public static void main(String[] args) {
        print(createTypycalUniversity());
    }

    public static University createTypycalUniversity() {
        UniversityCreator universityCreator = new UniversityCreator();
        FacultyCreator facultyCreator = universityCreator.getFacultyCreator();
        DepartmentCreator departmentCreator =
                facultyCreator.getDepartmentCreator();
        GroupCreator groupCreator = departmentCreator.getGroupCreator();
        Human head = new Human("Іван", "Петренко", "Ігорович", Sex.MALE);

        University university =
                universityCreator.create("Університет", head);
        Faculty faculty = universityCreator.addFaculty(university,
                "Факультет комп'ютерних наук", head);
        Department department = facultyCreator.addDepartment(faculty,
                "Кафедра програмування", head);
        Group group = departmentCreator.addGroup(department, "ПЗ-1", head);
        groupCreator.addStudent(group, "Анна", "Коваль", "Олегівна",
                Sex.FEMALE);
        groupCreator.addStudent(group, "Богдан", "Мельник", "Андрійович",
                Sex.MALE);
        return university;
    }

    private static void print(University university) {
        System.out.println(university.getName()
                + " (ректор: " + university.getHead() + ")");
        for (Faculty faculty : university.getMembers()) {
            System.out.println("  " + faculty.getName());
            for (Department department : faculty.getMembers()) {
                System.out.println("    " + department.getName());
                for (Group group : department.getMembers()) {
                    System.out.println("      Група " + group.getName());
                    for (Student student : group.getMembers()) {
                        System.out.println("        " + student);
                    }
                }
            }
        }
    }
}
