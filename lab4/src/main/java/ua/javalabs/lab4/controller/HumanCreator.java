package ua.javalabs.lab4.controller;

import ua.javalabs.lab4.model.Human;
import ua.javalabs.lab4.model.Sex;

/**
 * Створювач людей, зокрема керівників підрозділів.
 */
public class HumanCreator implements PersonCreator<Human> {

    @Override
    public Human create(String lastName, String firstName,
                        String middleName, Sex sex) {
        return new Human(lastName, firstName, middleName, sex);
    }
}
