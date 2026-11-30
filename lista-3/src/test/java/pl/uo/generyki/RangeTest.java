package pl.uo.generyki;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Zadanie 2 – Range<T>")
class RangeTest {

    @Test
    @DisplayName("a) walidacja: null i from > to są odrzucane, przedział jednopunktowy jest poprawny")
    void validation() {
        assertThrows(NullPointerException.class, () -> new Range<Integer>(null, 5));
        assertThrows(NullPointerException.class, () -> new Range<Integer>(1, null));
        assertThrows(IllegalArgumentException.class, () -> new Range<>(9, 1));
        assertDoesNotThrow(() -> new Range<>(4, 4), "Przedział [4, 4] jest poprawny");
    }

    @Test
    @DisplayName("b) contains – końce należą do przedziału")
    void contains() {
        Range<Integer> range = new Range<>(2, 5);

        assertTrue(range.contains(2));
        assertTrue(range.contains(4));
        assertTrue(range.contains(5));
        assertFalse(range.contains(1));
        assertFalse(range.contains(6));
    }

    @Test
    @DisplayName("c) overlaps – wspólny punkt na końcu też się liczy")
    void overlaps() {
        Range<Integer> a = new Range<>(1, 5);

        assertTrue(a.overlaps(new Range<>(5, 9)), "[1, 5] i [5, 9] mają wspólny punkt 5");
        assertTrue(a.overlaps(new Range<>(2, 3)), "Przedział zawarty w środku");
        assertTrue(a.overlaps(new Range<>(-10, 20)), "Przedział obejmujący cały a");
        assertTrue(new Range<>(-10, 20).overlaps(a), "overlaps działa w obie strony");
        assertFalse(a.overlaps(new Range<>(6, 9)));
        assertFalse(new Range<>(6, 9).overlaps(a));
    }

    @Test
    @DisplayName("ten sam kod działa dla dat i napisów")
    void worksForOtherTypes() {
        Range<LocalDate> semester = new Range<>(LocalDate.of(2026, 10, 1), LocalDate.of(2027, 2, 28));
        assertTrue(semester.contains(LocalDate.of(2026, 12, 24)));
        assertFalse(semester.contains(LocalDate.of(2027, 3, 1)));
        assertTrue(semester.overlaps(new Range<>(LocalDate.of(2027, 2, 28), LocalDate.of(2027, 3, 31))));

        Range<String> catalog = new Range<>("K", "M");
        assertTrue(catalog.contains("Kowalski"));
        assertFalse(catalog.contains("Nowak"));
    }
}
