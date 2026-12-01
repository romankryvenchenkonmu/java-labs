package ua.javalabs.lab4.model;

/**
 * Студент.
 */
public class Student extends Human {

    /**
     * Створює студента.
     *
     * @param lastName   прізвище
     * @param firstName  ім'я
     * @param middleName по батькові
     * @param sex        стать
     */
    public Student(String lastName, String firstName, String middleName,
                   Sex sex) {
        super(lastName, firstName, middleName, sex);
    }
}
