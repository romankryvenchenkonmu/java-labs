package ua.javalabs.lab3.controller;

import java.util.Objects;
import ua.javalabs.lab3.model.Human;
import ua.javalabs.lab3.model.StructuralUnit;
import ua.javalabs.lab3.model.Unit;

/**
 * Створювач підрозділу, що використовує створювач нижчого рівня.
 *
 * @param <P> тип підрозділу
 * @param <C> тип підрозділу нижчого рівня
 * @param <K> тип створювача нижчого рівня
 */
public abstract class CompositeUnitCreator<P extends StructuralUnit<C>,
        C extends Unit, K extends UnitCreator<C>> implements UnitCreator<P> {

    private final K childCreator;

    protected CompositeUnitCreator(K childCreator) {
        this.childCreator = Objects.requireNonNull(childCreator);
    }

    public K getChildCreator() {
        return childCreator;
    }

    /**
     * Створює підрозділ нижчого рівня та додає його до батьківського.
     *
     * @param parent батьківський підрозділ
     * @param name   назва нового підрозділу
     * @param head   керівник нового підрозділу
     * @return створений підрозділ нижчого рівня
     */
    public C addChild(P parent, String name, Human head) {
        C child = childCreator.create(name, head);
        parent.addMember(child);
        return child;
    }
}
