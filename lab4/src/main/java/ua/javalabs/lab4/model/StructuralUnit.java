package ua.javalabs.lab4.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Структурний підрозділ, що складається з елементів нижчого рівня.
 *
 * @param <T> тип елементів нижчого рівня
 */
public abstract class StructuralUnit<T> implements Unit {

    private static final int INDENT = 4;

    private final String name;
    private final Human head;
    private final List<T> members = new ArrayList<>();

    protected StructuralUnit(String name, Human head) {
        this.name = Objects.requireNonNull(name);
        this.head = Objects.requireNonNull(head);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Human getHead() {
        return head;
    }

    /**
     * Повертає елементи нижчого рівня.
     *
     * @return список, доступний лише для читання
     */
    public List<T> getMembers() {
        return Collections.unmodifiableList(members);
    }

    /**
     * Додає елемент нижчого рівня.
     *
     * @param member новий елемент
     */
    public void addMember(T member) {
        members.add(Objects.requireNonNull(member));
    }

    protected abstract String getTypeTitle();

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        StructuralUnit<?> unit = (StructuralUnit<?>) other;
        return Objects.equals(name, unit.name)
                && Objects.equals(head, unit.head)
                && Objects.equals(members, unit.members);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, head, members);
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append(getTypeTitle()).append(" \"").append(name)
                .append("\", керівник: ").append(head);
        for (T member : members) {
            result.append(System.lineSeparator())
                    .append(member.toString().indent(INDENT).stripTrailing());
        }
        return result.toString();
    }
}
