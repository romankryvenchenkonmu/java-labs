package ua.javalabs.lab3.controller;

import ua.javalabs.lab3.model.Human;
import ua.javalabs.lab3.model.Sex;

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
