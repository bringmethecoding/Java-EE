package pl.uo.generyki;

import java.time.LocalDate;

/**
 * Zadanie 1 – generyczny rekord pary.
 *
 * Para dwóch wartości, z których każda może być innego typu, np. Pair<String, Integer>
 * albo Pair<LocalDate, Double>. A i B to parametry typu – w miejscu użycia zastąpią je konkretne typy.
 */
public record Pair<A, B>(A first, B second) {

    /**
     * a) Fabryka pary. Metoda statyczna nie widzi parametrów A i B rekordu (należą do obiektu),
     *    dlatego deklaruje własne – w nawiasach ostrych przed typem wyniku.
     *    Typy wywnioskuje kompilator: Pair.of("Ala", 21) daje Pair<String, Integer>.
     */
    public static <A, B> Pair<A, B> of(A first, B second) {
        // TODO
        return new Pair<>(first, second);
//        throw new UnsupportedOperationException("TODO: zadanie 1a – of");
    }

    /** b) Nowa para z zamienionymi elementami: (a, b) → (b, a). Zwróć uwagę na typ wyniku. */
    public Pair<B, A> swap() {
        // TODO
        return new Pair<>(second, first);
//        throw new UnsupportedOperationException("TODO: zadanie 1b – swap");
    }

    /**
     * c) Nowa para z tym samym pierwszym elementem i nowym drugim – dowolnego typu C.
     *    To metoda generyczna w klasie generycznej: ma własny parametr typu C obok A i B rekordu.
     */
    public <C> Pair<A, C> withSecond(C newSecond) {
        // TODO
        return new Pair<>(first, newSecond);
//        throw new UnsupportedOperationException("TODO: zadanie 1c – withSecond");
    }

    public static void main(String[] args) {
        Pair<String, Integer> student = Pair.of("Anna Nowak", 3);
        Pair<Integer, String> swapped = student.swap();
        Pair<String, LocalDate> withDate = student.withSecond(LocalDate.of(2026, 10, 12));

        System.out.println(student);
        System.out.println(swapped);
        System.out.println(withDate);
    }
}
