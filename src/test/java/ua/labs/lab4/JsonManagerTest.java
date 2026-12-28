package ua.labs.lab4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.labs.lab4.controller.DepartmentCreator;
import ua.labs.lab4.controller.FacultyCreator;
import ua.labs.lab4.controller.GroupCreator;
import ua.labs.lab4.controller.JsonManager;
import ua.labs.lab4.controller.UniversityCreator;
import ua.labs.lab4.model.Department;
import ua.labs.lab4.model.Faculty;
import ua.labs.lab4.model.Group;
import ua.labs.lab4.model.Human;
import ua.labs.lab4.model.Sex;
import ua.labs.lab4.model.University;

class JsonManagerTest {

    private static final int CHILDREN = 2;

    @TempDir
    private Path directory;

    @Test
    void restoredUniversityEqualsOriginal() throws IOException {
        University oldUniversity = createUniversity();
        JsonManager jsonManager = new JsonManager();
        Path file = directory.resolve("university.json");

        jsonManager.write(oldUniversity, file);
        University newUniversity = jsonManager.read(file);

        assertEquals(oldUniversity, newUniversity);
    }

    private University createUniversity() {
        UniversityCreator universityCreator = new UniversityCreator();
        FacultyCreator facultyCreator = universityCreator.getFacultyCreator();
        DepartmentCreator departmentCreator =
                facultyCreator.getDepartmentCreator();
        GroupCreator groupCreator = departmentCreator.getGroupCreator();
        Human head = new Human("Іван", "Петренко", "Ігорович", Sex.MALE);
        University university =
                universityCreator.create("Університет", head);

        for (int f = 1; f <= CHILDREN; f++) {
            Faculty faculty = universityCreator.addFaculty(university,
                    "Факультет " + f, head);
            for (int d = 1; d <= CHILDREN; d++) {
                Department department = facultyCreator.addDepartment(faculty,
                        "Кафедра " + f + "." + d, head);
                for (int g = 1; g <= CHILDREN; g++) {
                    Group group = departmentCreator.addGroup(department,
                            "Група " + f + d + g, head);
                    for (int s = 1; s <= CHILDREN; s++) {
                        groupCreator.addStudent(group, "Ім'я" + s,
                                "Прізвище" + s, "Побатькові" + s, Sex.MALE);
                    }
                }
            }
        }
        return university;
    }
}
