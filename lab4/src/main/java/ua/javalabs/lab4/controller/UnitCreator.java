package ua.javalabs.lab4.controller;

import ua.javalabs.lab4.model.Human;
import ua.javalabs.lab4.model.Unit;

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
