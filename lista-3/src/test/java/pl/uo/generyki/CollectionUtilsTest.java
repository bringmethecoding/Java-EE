package pl.uo.generyki;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Zadanie 3 – metody generyczne i wildcardy")
class CollectionUtilsTest {

    // ── Krok 1: działanie metod ──

    @Test
    @DisplayName("filter zwraca pasujące elementy w kolejności i nie zmienia źródła")
    void filter() {
        List<Integer> source = new ArrayList<>(List.of(-3, 7, 12, -40, 105));

        List<Integer> result = CollectionUtils.filter(source, n -> n > 0);

        assertEquals(List.of(7, 12, 105), result);
        assertEquals(List.of(-3, 7, 12, -40, 105), source, "Lista źródłowa nie może się zmienić");
    }

    @Test
    @DisplayName("max zwraca największy element albo pusty Optional")
    void max() {
        List<String> words = List.of("kot", "hipopotam", "pies");

        assertEquals(Optional.of("hipopotam"), CollectionUtils.max(words, Comparator.comparingInt(String::length)));
        assertEquals(Optional.of("pies"), CollectionUtils.max(words, Comparator.naturalOrder()));
        assertEquals(Optional.empty(), CollectionUtils.max(List.<String>of(), Comparator.naturalOrder()));
    }

    @Test
    @DisplayName("copy dopisuje elementy na koniec listy docelowej")
    void copy() {
        List<String> dest = new ArrayList<>(List.of("a"));

        CollectionUtils.copy(dest, List.of("b", "c"));

        assertEquals(List.of("a", "b", "c"), dest);
    }

    // ── Krok 2: sygnatury z wildcardami (PECS) ──

    @Test
    @DisplayName("PECS: filter(Collection<? extends T>, Predicate<? super T>)")
    void filterSignature() {
        Method m = method("filter");
        assertWildcard(m, 0, "? extends T");
        assertWildcard(m, 1, "? super T");
    }

    @Test
    @DisplayName("PECS: max(Collection<? extends T>, Comparator<? super T>)")
    void maxSignature() {
        Method m = method("max");
        assertWildcard(m, 0, "? extends T");
        assertWildcard(m, 1, "? super T");
    }

    @Test
    @DisplayName("PECS: copy(List<? super T> dest, List<? extends T> src)")
    void copySignature() {
        Method m = method("copy");
        assertWildcard(m, 0, "? super T");
        assertWildcard(m, 1, "? extends T");
    }

    private static Method method(String name) {
        return Arrays.stream(CollectionUtils.class.getMethods())
                .filter(m -> m.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Brak publicznej metody " + name));
    }

    /** Sprawdza refleksją (temat tygodnia 5), jaki wildcard ma parametr typu w danym argumencie metody. */
    private static void assertWildcard(Method m, int index, String expected) {
        String where = m.getName() + ", parametr " + (index + 1) + ": oczekiwano <" + expected + ">";
        Type type = m.getGenericParameterTypes()[index];
        assertTrue(type instanceof ParameterizedType, where);
        Type arg = ((ParameterizedType) type).getActualTypeArguments()[0];
        assertTrue(arg instanceof WildcardType, where + ", a jest <" + arg.getTypeName() + ">");

        WildcardType wildcard = (WildcardType) arg;
        Type bound = expected.startsWith("? extends")
                ? wildcard.getUpperBounds()[0]
                : (wildcard.getLowerBounds().length > 0 ? wildcard.getLowerBounds()[0] : null);
        assertTrue(bound instanceof TypeVariable<?> variable && variable.getName().equals("T"),
                where + ", a jest <" + arg.getTypeName() + ">");
    }
}
