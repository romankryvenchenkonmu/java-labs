package ua.javalabs.lab4.model;

/**
 * Академічна група, складається зі студентів.
 */
public class Group extends StructuralUnit<Student> {

    /**
     * Створює групу.
     *
     * @param name назва
     * @param head керівник
     */
    public Group(String name, Human head) {
        super(name, head);
    }

    @Override
    protected String getTypeTitle() {
        return "Група";
    }
}
