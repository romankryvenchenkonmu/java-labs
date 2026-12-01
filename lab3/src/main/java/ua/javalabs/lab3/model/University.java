package ua.javalabs.lab3.model;

/**
 * Університет, складається з факультетів.
 */
public class University extends StructuralUnit<Faculty> {

    /**
     * Створює університет.
     *
     * @param name назва
     * @param head ректор
     */
    public University(String name, Human head) {
        super(name, head);
    }

    @Override
    protected String getTypeTitle() {
        return "Університет";
    }
}
