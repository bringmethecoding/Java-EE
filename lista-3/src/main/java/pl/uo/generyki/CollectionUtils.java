package pl.uo.generyki;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Zadanie 3 – metody generyczne i wildcardy.
 *
 * KROK 1: zaimplementuj trzy metody (pętlą – bez Stream API).
 * KROK 2: zmień ich sygnatury, dodając wildcardy ? extends T / ? super T zgodnie z zasadą PECS,
 *         tak żeby skompilowały się zakomentowane linie w main. Parametr typu ma się nazywać T.
 */
public final class CollectionUtils {

    private CollectionUtils() {
    }

    /** Zwraca nową listę elementów src spełniających warunek p (w kolejności z src). */
    public static <T> List<T> filter(Collection<? extends T> src, Predicate<? super T> p) {
        // TODO: krok 1 – implementacja, krok 2 – wildcardy w sygnaturze
        List<T> result = new ArrayList<>();
        for (T item : src) {
            if (p.test(item)) {
                result.add(item);
            }
        }
        return result;
//        throw new UnsupportedOperationException("TODO: zadanie 3 – filter");
    }

    /** Największy element src według komparatora cmp; pusty Optional dla pustej kolekcji. */
    public static <T> Optional<T> max(Collection<? extends T> src, Comparator<? super T> cmp) {
        // TODO: krok 1 – implementacja, krok 2 – wildcardy w sygnaturze
        T best = null;
        boolean found = false;
        for (T item : src) {
            if (!found || cmp.compare(item, best) > 0) {
                best = item;
                found = true;
            }
        }
        return found ? Optional.of(best) : Optional.empty();
//        throw new UnsupportedOperationException("TODO: zadanie 3 – max");
    }

    /** Dodaje wszystkie elementy src na koniec listy dest. */
    public static <T> void copy(List<? super T> dest, List<? extends T> src) {
        // TODO: krok 1 – implementacja, krok 2 – wildcardy w sygnaturze
        for (T item : src) {
            dest.add(item);
        }
//        throw new UnsupportedOperationException("TODO: zadanie 3 – copy");
    }

    public static void main(String[] args) {
        List<Integer> ints = List.of(-3, 7, 12, -40, 105);

        // ── Krok 1: to działa już z obecnymi sygnaturami ──
        System.out.println("Dodatnie: " + filter(ints, n -> n > 0));
        System.out.println("Największa: " + max(ints, Comparator.naturalOrder()));
        List<Integer> target = new ArrayList<>();
        copy(target, ints);
        System.out.println("Skopiowane: " + target);

////         ── Krok 2: odkomentuj po zmianie sygnatur – wszystkie linie muszą się skompilować ──
         Predicate<Number> positive = n -> n.doubleValue() > 0;
         List<Integer> positiveInts = filter(ints, positive);

         Comparator<Object> byTextLength = Comparator.comparingInt(o -> o.toString().length());
         Optional<Integer> longest = max(ints, byTextLength);

         List<Number> numbers = new ArrayList<>();
         copy(numbers, ints);
         copy(numbers, List.of(2.5, 3.75));

         System.out.println(positiveInts + " " + longest + " " + numbers);
    }
}
