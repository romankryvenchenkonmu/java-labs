package ua.javalabs.lab4.controller;

import ua.javalabs.lab4.model.Department;
import ua.javalabs.lab4.model.Group;
import ua.javalabs.lab4.model.Human;

/**
 * Створювач кафедр, використовує створювач груп.
 */
public class DepartmentCreator
        extends CompositeUnitCreator<Department, Group, GroupCreator> {

    public DepartmentCreator(GroupCreator groupCreator) {
        super(groupCreator);
    }

    @Override
    public Department create(String name, Human head) {
        return new Department(name, head);
    }
}
