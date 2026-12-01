package ua.javalabs.lab5;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Scanner;
import ua.javalabs.lab5.controller.StudentController;
import ua.javalabs.lab5.dao.DatabaseConfig;
import ua.javalabs.lab5.dao.JdbcStudentRepository;
import ua.javalabs.lab5.view.StudentView;

/**
 * Лабораторна робота 5: пошук студентів за місяцем народження.
 */
public final class Run {

    private static final Path DEFAULT_CONFIG = Path.of("db.properties");

    private Run() {
    }

    /**
     * Точка входу в програму.
     *
     * @param args необов'язковий шлях до файлу параметрів бази даних
     */
    public static void main(String[] args) {
        Path configFile = args.length > 0 ? Path.of(args[0]) : DEFAULT_CONFIG;
        StudentView view = new StudentView(new Scanner(System.in), System.out);
        try {
            DatabaseConfig config = DatabaseConfig.load(configFile);
            new StudentController(new JdbcStudentRepository(config), view)
                    .run();
        } catch (NoSuchFileException exception) {
            view.showError("не знайдено файл " + configFile
                    + ". Створіть його за зразком db.properties.example.");
        } catch (IOException exception) {
            view.showError("не вдалося прочитати " + configFile + ". "
                    + exception.getMessage());
        }
    }
}
