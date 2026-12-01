package ua.javalabs.lab4.controller;

import ua.javalabs.lab4.model.Faculty;
import ua.javalabs.lab4.model.Human;
import ua.javalabs.lab4.model.University;

/**
 * Створювач університетів, використовує створювач факультетів.
 */
public class UniversityCreator
        extends CompositeUnitCreator<University, Faculty, FacultyCreator> {

    public UniversityCreator(FacultyCreator facultyCreator) {
        super(facultyCreator);
    }

    @Override
    public University create(String name, Human head) {
        return new University(name, head);
    }
}
