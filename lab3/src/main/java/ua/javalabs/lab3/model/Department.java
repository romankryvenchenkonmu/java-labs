package ua.javalabs.lab3.model;

/**
 * Кафедра, складається з груп.
 */
public class Department extends StructuralUnit<Group> {

    /**
     * Створює кафедру.
     *
     * @param name назва
     * @param head завідувач
     */
    public Department(String name, Human head) {
        super(name, head);
    }

    @Override
    protected String getTypeTitle() {
        return "Кафедра";
    }
}
