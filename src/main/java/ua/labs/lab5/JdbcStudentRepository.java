package ua.labs.lab5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Reads students from PostgreSQL through JDBC. */
public class JdbcStudentRepository implements StudentRepository {

    private static final String QUERY =
            "SELECT id, last_name, first_name, patronymic, birth_date, "
            + "record_book_no FROM students "
            + "WHERE EXTRACT(MONTH FROM birth_date) = ? ORDER BY id";

    private final String url;
    private final String user;
    private final String password;

    public JdbcStudentRepository(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    @Override
    public List<Student> findByBirthMonth(int month) throws SQLException {
        List<Student> students = new ArrayList<>();
        try (Connection connection =
                     DriverManager.getConnection(url, user, password);
             PreparedStatement statement =
                     connection.prepareStatement(QUERY)) {
            statement.setInt(1, month);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    students.add(new Student(
                            rows.getInt("id"),
                            rows.getString("last_name"),
                            rows.getString("first_name"),
                            rows.getString("patronymic"),
                            rows.getObject("birth_date", LocalDate.class),
                            rows.getString("record_book_no")));
                }
            }
        }
        return students;
    }
}
