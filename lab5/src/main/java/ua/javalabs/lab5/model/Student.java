package ua.javalabs.lab5.model;

import java.time.LocalDate;

/**
 * Студент із таблиці бази даних.
 *
 * @param id               ідентифікатор
 * @param lastName         прізвище
 * @param firstName        ім'я
 * @param middleName       по батькові
 * @param birthDate        дата народження
 * @param recordBookNumber номер залікової книжки
 */
public record Student(int id, String lastName, String firstName,
                      String middleName, LocalDate birthDate,
                      String recordBookNumber) {
}
