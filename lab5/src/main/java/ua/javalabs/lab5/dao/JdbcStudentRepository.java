package ua.javalabs.lab5.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ua.javalabs.lab5.model.Student;

/**
 * Отримує студентів із бази даних за допомогою JDBC.
 * Відбір за місяцем виконує сервер баз даних.
 */
public class JdbcStudentRepository implements StudentRepository {

    private static final String FIND_BY_BIRTH_MONTH_SQL = """
            SELECT id, last_name, first_name, middle_name,
                   birth_date, record_book_number
            FROM students
            WHERE EXTRACT(MONTH FROM birth_date) = ?
            ORDER BY last_name, first_name
            """;

    private final DatabaseConfig config;

    public JdbcStudentRepository(DatabaseConfig config) {
        this.config = Objects.requireNonNull(config);
    }

    @Override
    public List<Student> findByBirthMonth(Month month) throws SQLException {
        try (Connection connection = DriverManager.getConnection(
                     config.url(), config.user(), config.password());
             PreparedStatement statement = connection.prepareStatement(
                     FIND_BY_BIRTH_MONTH_SQL)) {
            statement.setInt(1, month.getValue());
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Student> students = new ArrayList<>();
                while (resultSet.next()) {
                    students.add(mapStudent(resultSet));
                }
                return students;
            }
        }
    }

    private Student mapStudent(ResultSet resultSet) throws SQLException {
        return new Student(
                resultSet.getInt("id"),
                resultSet.getString("last_name"),
                resultSet.getString("first_name"),
                resultSet.getString("middle_name"),
                resultSet.getObject("birth_date", LocalDate.class),
                resultSet.getString("record_book_number"));
    }
}
