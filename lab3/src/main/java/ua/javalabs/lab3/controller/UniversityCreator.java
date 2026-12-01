package ua.javalabs.lab3.controller;

import ua.javalabs.lab3.model.Faculty;
import ua.javalabs.lab3.model.Human;
import ua.javalabs.lab3.model.University;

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
