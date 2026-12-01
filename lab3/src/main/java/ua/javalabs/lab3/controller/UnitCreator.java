package ua.javalabs.lab3.controller;

import ua.javalabs.lab3.model.Human;
import ua.javalabs.lab3.model.Unit;

/**
 * Створювач структурних підрозділів.
 *
 * @param <T> тип підрозділу
 */
public interface UnitCreator<T extends Unit> {

    /**
     * Створює порожній підрозділ.
     *
     * @param name назва
     * @param head керівник
     * @return створений підрозділ
     */
    T create(String name, Human head);
}
