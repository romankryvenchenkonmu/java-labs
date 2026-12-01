package ua.javalabs.lab4.controller;

import ua.javalabs.lab4.model.Human;
import ua.javalabs.lab4.model.Sex;

/**
 * Створювач людей.
 *
 * @param <T> тип людини, яку створює реалізація
 */
public interface PersonCreator<T extends Human> {

    /**
     * Створює людину.
     *
     * @param lastName   прізвище
     * @param firstName  ім'я
     * @param middleName по батькові
     * @param sex        стать
     * @return створений об'єкт
     */
    T create(String lastName, String firstName, String middleName, Sex sex);
}
