package pl.uo.generyki;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Zadanie 1 – Pair<A, B>")
class PairTest {

    @Test
    @DisplayName("a) of tworzy parę z podanych wartości")
    void of() {
        Pair<String, Integer> pair = Pair.of("Anna", 21);

        assertEquals("Anna", pair.first());
        assertEquals(Integer.valueOf(21), pair.second());
        assertEquals(new Pair<>("Anna", 21), pair);
    }

    @Test
    @DisplayName("b) swap zamienia elementy i ich typy")
    void swap() {
        Pair<String, Integer> pair = Pair.of("Anna", 21);

        Pair<Integer, String> swapped = pair.swap();

        assertEquals(Pair.of(21, "Anna"), swapped);
        assertEquals(pair, swapped.swap(), "Podwójna zamiana daje parę wyjściową");
    }

    @Test
    @DisplayName("c) withSecond zmienia drugi element na wartość innego typu")
    void withSecond() {
        Pair<String, Integer> pair = Pair.of("Anna", 21);

        Pair<String, LocalDate> withDate = pair.withSecond(LocalDate.of(2026, 10, 12));

        assertEquals("Anna", withDate.first());
        assertEquals(LocalDate.of(2026, 10, 12), withDate.second());
        assertEquals(Pair.of("Anna", 21), pair, "Oryginalna para nie może się zmienić");
    }
}
