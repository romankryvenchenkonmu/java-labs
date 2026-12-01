package ua.javalabs.lab3.model;

/**
 * Факультет, складається з кафедр.
 */
public class Faculty extends StructuralUnit<Department> {

    /**
     * Створює факультет.
     *
     * @param name назва
     * @param head декан
     */
    public Faculty(String name, Human head) {
        super(name, head);
    }

    @Override
    protected String getTypeTitle() {
        return "Факультет";
    }
}
