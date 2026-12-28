package ua.labs.lab5;

import java.sql.SQLException;
import java.util.List;

/** Source of students. */
public interface StudentRepository {

    List<Student> findByBirthMonth(int month) throws SQLException;
}
