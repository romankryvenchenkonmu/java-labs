package ua.javalabs.lab4.model;

import java.util.Objects;

/**
 * Людина.
 */
public class Human {

    private final String firstName;
    private final String lastName;
    private final String middleName;
    private final Sex sex;

    /**
     * Створює людину.
     *
     * @param lastName   прізвище
     * @param firstName  ім'я
     * @param middleName по батькові
     * @param sex        стать
     */
    public Human(String lastName, String firstName, String middleName,
                 Sex sex) {
        this.lastName = Objects.requireNonNull(lastName);
        this.firstName = Objects.requireNonNull(firstName);
        this.middleName = Objects.requireNonNull(middleName);
        this.sex = Objects.requireNonNull(sex);
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public Sex getSex() {
        return sex;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Human human = (Human) other;
        return Objects.equals(firstName, human.firstName)
                && Objects.equals(lastName, human.lastName)
                && Objects.equals(middleName, human.middleName)
                && sex == human.sex;
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, middleName, sex);
    }

    @Override
    public String toString() {
        return lastName + " " + firstName + " " + middleName
                + " (стать: " + sex.getTitle() + ")";
    }
}
