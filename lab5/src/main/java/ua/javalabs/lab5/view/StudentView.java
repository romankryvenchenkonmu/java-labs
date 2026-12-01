package ua.javalabs.lab5.view;

import java.io.PrintStream;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import ua.javalabs.lab5.model.Student;

/**
 * Взаємодія з користувачем через консоль.
 */
public class StudentView {

    private static final Locale UKRAINIAN = Locale.forLanguageTag("uk-UA");
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final String ROW_FORMAT =
            "%-4s %-14s %-12s %-16s %-12s %s%n";

    private final Scanner scanner;
    private final PrintStream output;

    public StudentView(Scanner scanner, PrintStream output) {
        this.scanner = Objects.requireNonNull(scanner);
        this.output = Objects.requireNonNull(output);
    }

    /**
     * Запитує номер місяця, доки не буде введено число в заданих межах.
     *
     * @param min найменше допустиме число
     * @param max найбільше допустиме число
     * @return введене число
     */
    public int readMonthNumber(int min, int max) {
        while (true) {
            output.print("Номер місяця (1-12), 0 - вихід: ");
            if (!scanner.hasNextInt()) {
                scanner.next();
            } else {
                int number = scanner.nextInt();
                if (number >= min && number <= max) {
                    return number;
                }
            }
            output.printf("Потрібно ввести число від %d до %d.%n", min, max);
        }
    }

    /**
     * Виводить таблицю студентів, які народилися в заданому місяці.
     *
     * @param month    місяць народження
     * @param students знайдені студенти
     */
    public void showStudents(Month month, List<Student> students) {
        String monthName = month.getDisplayName(TextStyle.FULL_STANDALONE,
                UKRAINIAN);
        if (students.isEmpty()) {
            output.println("Місяць " + monthName
                    + ": студентів із днем народження немає.");
            return;
        }
        output.println("Місяць " + monthName + ", знайдено студентів: "
                + students.size());
        output.printf(ROW_FORMAT, "ID", "Прізвище", "Ім'я", "По батькові",
                "Народження", "Залікова книжка");
        for (Student student : students) {
            output.printf(ROW_FORMAT, student.id(), student.lastName(),
                    student.firstName(), student.middleName(),
                    student.birthDate().format(DATE_FORMAT),
                    student.recordBookNumber());
        }
    }

    /**
     * Виводить повідомлення про помилку.
     *
     * @param message текст повідомлення
     */
    public void showError(String message) {
        output.println("Помилка: " + message);
    }
}
