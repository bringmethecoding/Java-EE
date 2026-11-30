package pl.uo.generyki;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Zadanie 2 – przedział domknięty [from, to] dla DOWOLNEGO typu, który da się porównywać.
 *
 * Ograniczenie T extends Comparable<? super T> czytamy: „T musi umieć porównać się z T
 * (albo z którymś ze swoich nadtypów)”. Dzięki temu w metodach możemy wywołać compareTo.
 */
public record Range<T extends Comparable<? super T>>(T from, T to) {

    /**
     * a) Konstruktor kompaktowy – walidacja:
     *    - from lub to równe null → NullPointerException (podpowiedź: Objects.requireNonNull),
     *    - from większe od to → IllegalArgumentException.
     *    Przedział jednopunktowy (from równe to) jest poprawny.
     */
    public Range {
        // TODO
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        if (from.compareTo(to) > 0) {
            throw new IllegalArgumentException("from (" + from + ") jest większe od to (" + to + ")");
        }
    }

    /** b) Czy value należy do przedziału (końce należą do przedziału). */
    public boolean contains(T value) {
        // TODO
        return from.compareTo(value) <= 0 && to.compareTo(value) >= 0;
//        throw new UnsupportedOperationException("TODO: zadanie 2b – contains");
    }

    /**
     * c) Czy przedziały mają co najmniej jeden wspólny punkt.
     *    [1, 5] i [5, 9] – tak (wspólny punkt 5); [1, 4] i [5, 9] – nie.
     */
    public boolean overlaps(Range<T> other) {
        // TODO
        return from.compareTo(other.to) <= 0 && other.from.compareTo(to) <= 0;
//        throw new UnsupportedOperationException("TODO: zadanie 2c – overlaps");
    }

    public static void main(String[] args) {
        Range<Integer> grades = new Range<>(2, 5);
        System.out.println("4 w " + grades + "? " + grades.contains(4));

        Range<LocalDate> winterSemester = new Range<>(LocalDate.of(2026, 10, 1), LocalDate.of(2027, 2, 28));
        Range<LocalDate> holidays = new Range<>(LocalDate.of(2026, 12, 22), LocalDate.of(2027, 1, 6));
        System.out.println("Ferie w trakcie semestru? " + winterSemester.overlaps(holidays));

        Range<String> catalog = new Range<>("K", "M");
        System.out.println("„Kowalski” w katalogu K–M? " + catalog.contains("Kowalski"));
    }
}
