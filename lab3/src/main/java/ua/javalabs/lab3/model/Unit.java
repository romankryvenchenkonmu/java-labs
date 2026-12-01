package ua.javalabs.lab3.model;

/**
 * Підрозділ, що має назву та керівника.
 */
public interface Unit {

    /**
     * Повертає назву підрозділу.
     *
     * @return назва
     */
    String getName();

    /**
     * Повертає керівника підрозділу.
     *
     * @return керівник
     */
    Human getHead();
}
