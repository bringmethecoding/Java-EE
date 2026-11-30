package pl.uo.generyki;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.Supplier;

/**
 * Zadanie 5 – type erasure: typy generyczne istnieją tylko podczas kompilacji.
 *
 * Każdy z trzech fragmentów w komentarzach się NIE kompiluje. Twoim zadaniem jest napisać
 * działającą wersję w metodzie poniżej fragmentu. Przy odbiorze listy wyjaśnisz, dlaczego
 * oryginalny fragment nie mógł zadziałać.
 */
public final class Zadanie5 {

    private Zadanie5() {
    }

    // ── Fragment A – nie kompiluje się ──
    // static <T> List<T> filled(int n) {
    //     List<T> result = new ArrayList<>();
    //     for (int i = 0; i < n; i++) result.add(new T());
    //     return result;
    // }

    /** a) Lista n NOWYCH obiektów – każdy utworzony przez fabrykę (np. ArrayList::new). */
    public static <T> List<T> filled(int n, Supplier<? extends T> factory) {
        // TODO
        List<T> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            result.add(factory.get());
        }
        return result;
//        throw new UnsupportedOperationException("TODO: zadanie 5a – filled");
    }

    // ── Fragment B – nie kompiluje się ──
    // static <T> T[] toArray(List<T> list) {
    //     T[] result = new T[list.size()];
    //     for (int i = 0; i < list.size(); i++) result[i] = list.get(i);
    //     return result;
    // }

    /** b) Tablica z elementami listy; tablicę o właściwym rozmiarze tworzy generator, np. String[]::new. */
    public static <T> T[] toArray(List<? extends T> list, IntFunction<T[]> generator) {
        // TODO
        T[] result = generator.apply(list.size());
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
//        throw new UnsupportedOperationException("TODO: zadanie 5b – toArray");
    }

    // ── Fragment C – nie kompiluje się ──
    // static <T> List<T> onlyOfType(List<?> items) {
    //     List<T> result = new ArrayList<>();
    //     for (Object item : items) if (item instanceof T) result.add((T) item);
    //     return result;
    // }

    /**
     * c) Elementy podanego typu (także jego podtypów) – od razu jako List<T>.
     *    Podpowiedź: obiekt Class<T> ma metody isInstance i cast.
     */
    public static <T> List<T> onlyOfType(List<?> items, Class<T> type) {
        // TODO
        List<T> result = new ArrayList<>();
        for (Object item : items) {
            if (type.isInstance(item)) {
                result.add(type.cast(item));
            }
        }
        return result;
//        throw new UnsupportedOperationException("TODO: zadanie 5c – onlyOfType");
    }

    public static void main(String[] args) {
        List<StringBuilder> builders = filled(3, StringBuilder::new);
        builders.get(0).append("tylko w pierwszym");
        System.out.println("a) " + builders);

        String[] names = toArray(List.of("Anna", "Piotr", "Ewa"), String[]::new);
        System.out.println("b) " + Arrays.toString(names) + " – typ tablicy: " + names.getClass().getSimpleName());

        List<Object> mixed = List.of(1, "dwa", 3.0, "cztery", 5L);
        List<String> texts = onlyOfType(mixed, String.class);
        List<Number> numbers = onlyOfType(mixed, Number.class);
        System.out.println("c) teksty: " + texts + ", liczby: " + numbers);
    }
}
