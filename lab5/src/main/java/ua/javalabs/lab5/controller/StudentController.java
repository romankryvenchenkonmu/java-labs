package ua.javalabs.lab5.controller;

import java.sql.SQLException;
import java.time.Month;
import java.util.Objects;
import ua.javalabs.lab5.dao.StudentRepository;
import ua.javalabs.lab5.view.StudentView;

/**
 * Пов'язує введення користувача, базу даних та виведення результатів.
 */
public class StudentController {

    private static final int EXIT_COMMAND = 0;

    private final StudentRepository repository;
    private final StudentView view;

    public StudentController(StudentRepository repository, StudentView view) {
        this.repository = Objects.requireNonNull(repository);
        this.view = Objects.requireNonNull(view);
    }

    /**
     * Обробляє запити користувача, доки він не вибере вихід.
     */
    public void run() {
        int number = readCommand();
        while (number != EXIT_COMMAND) {
            showStudentsBornIn(Month.of(number));
            number = readCommand();
        }
    }

    private int readCommand() {
        return view.readMonthNumber(EXIT_COMMAND, Month.DECEMBER.getValue());
    }

    private void showStudentsBornIn(Month month) {
        try {
            view.showStudents(month, repository.findByBirthMonth(month));
        } catch (SQLException exception) {
            view.showError("не вдалося виконати запит до бази даних. "
                    + exception.getMessage());
        }
    }
}
