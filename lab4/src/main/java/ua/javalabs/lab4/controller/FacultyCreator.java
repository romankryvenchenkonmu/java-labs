package ua.javalabs.lab4.controller;

import ua.javalabs.lab4.model.Department;
import ua.javalabs.lab4.model.Faculty;
import ua.javalabs.lab4.model.Human;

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
