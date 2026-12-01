package ua.javalabs.lab4.controller;

import ua.javalabs.lab4.model.Sex;
import ua.javalabs.lab4.model.Student;

/**
 * Створювач студентів.
 */
public class StudentCreator implements PersonCreator<Student> {

    @Override
    public Student create(String lastName, String firstName,
                          String middleName, Sex sex) {
        return new Student(lastName, firstName, middleName, sex);
    }
}
