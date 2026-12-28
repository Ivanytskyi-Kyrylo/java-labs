package ua.labs.lab5;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/** Shows students born in the month chosen by the user. */
public class StudentApp {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/university";
    private static final String USER = "student_admin";
    private static final String PASSWORD = "student123";
    private static final int MONTHS = 12;

    public static void main(String[] args) {
        StudentRepository repository =
                new JdbcStudentRepository(URL, USER, PASSWORD);
        Scanner scanner = new Scanner(System.in);
        int month = readMonth(scanner);
        while (month != 0) {
            showStudents(repository, month);
            month = readMonth(scanner);
        }
    }

    private static int readMonth(Scanner scanner) {
        while (true) {
            System.out.print("Місяць (1-12, 0 - вихід): ");
            String input = scanner.next();
            if (input.matches("\\d{1,2}")
                    && Integer.parseInt(input) <= MONTHS) {
                return Integer.parseInt(input);
            }
            System.out.println("Некоректне значення");
        }
    }

    private static void showStudents(StudentRepository repository,
                                     int month) {
        try {
            List<Student> students = repository.findByBirthMonth(month);
            if (students.isEmpty()) {
                System.out.println("У цьому місяці іменинників немає");
            }
            students.forEach(System.out::println);
        } catch (SQLException e) {
            System.err.println("Помилка бази даних: " + e.getMessage());
        }
    }
}
