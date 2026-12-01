package ua.javalabs.lab3.controller;

import ua.javalabs.lab3.model.Department;
import ua.javalabs.lab3.model.Faculty;
import ua.javalabs.lab3.model.Human;

/**
 * Створювач факультетів, використовує створювач кафедр.
 */
public class FacultyCreator
        extends CompositeUnitCreator<Faculty, Department, DepartmentCreator> {

    public FacultyCreator(DepartmentCreator departmentCreator) {
        super(departmentCreator);
    }

    @Override
    public Faculty create(String name, Human head) {
        return new Faculty(name, head);
    }
}
