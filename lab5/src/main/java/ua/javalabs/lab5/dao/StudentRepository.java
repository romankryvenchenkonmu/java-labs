package ua.javalabs.lab5.dao;

import java.sql.SQLException;
import java.time.Month;
import java.util.List;
import ua.javalabs.lab5.model.Student;

/**
 * Джерело відомостей про студентів.
 */
public interface StudentRepository {

    /**
     * Знаходить студентів, які народилися в заданому місяці.
     *
     * @param month місяць народження
     * @return список студентів, порожній, якщо таких немає
     * @throws SQLException якщо запит до бази даних не виконано
     */
    List<Student> findByBirthMonth(Month month) throws SQLException;
}
