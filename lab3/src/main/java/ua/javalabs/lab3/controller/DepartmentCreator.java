package ua.javalabs.lab3.controller;

import ua.javalabs.lab3.model.Department;
import ua.javalabs.lab3.model.Group;
import ua.javalabs.lab3.model.Human;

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
