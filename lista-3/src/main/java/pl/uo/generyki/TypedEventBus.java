package pl.uo.generyki;

import java.util.function.Consumer;

/**
 * Zadanie dodatkowe – szyna zdarzeń z typowanymi subskrypcjami.
 *
 * subscribe rejestruje obsługę zdarzeń danego typu. publish przekazuje zdarzenie do każdej obsługi,
 * której typ pasuje do zdarzenia – także wtedy, gdy zarejestrowano nadtyp (subskrypcja Object.class
 * dostaje wszystko). Obsługi wywoływane są w kolejności subskrypcji.
 *
 * Postaraj się nie używać rzutowania (T) ani adnotacji @SuppressWarnings("unchecked").
 */
public class TypedEventBus {

    public <T> void subscribe(Class<T> type, Consumer<? super T> handler) {
        // TODO
        throw new UnsupportedOperationException("TODO: zadanie dodatkowe – subscribe");
    }

    /** Przekazuje zdarzenie do pasujących obsług; zwraca liczbę wywołanych obsług. */
    public int publish(Object event) {
        // TODO
        throw new UnsupportedOperationException("TODO: zadanie dodatkowe – publish");
    }

    public static void main(String[] args) {
        TypedEventBus bus = new TypedEventBus();
        bus.subscribe(String.class, text -> System.out.println("Tekst o długości " + text.length()));
        bus.subscribe(Integer.class, number -> System.out.println("Liczba razy dwa: " + number * 2));
        bus.subscribe(Object.class, event -> System.out.println("Log: " + event));

        System.out.println("Obsług: " + bus.publish("Jakarta EE"));
        System.out.println("Obsług: " + bus.publish(21));
        System.out.println("Obsług: " + bus.publish(3.14));
    }
}
