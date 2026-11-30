package pl.uo.generyki;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Zadanie 5 – obejścia type erasure")
class Zadanie5Test {

    @Test
    @DisplayName("a) filled tworzy n różnych obiektów")
    void filled() {
        List<List<String>> lists = Zadanie5.filled(3, ArrayList::new);

        assertEquals(3, lists.size());
        lists.get(0).add("x");
        assertEquals(List.of(), lists.get(1), "Każdy element musi być osobnym obiektem z fabryki");
        assertEquals(List.of(), Zadanie5.filled(0, ArrayList::new));
    }

    @Test
    @DisplayName("b) toArray zwraca tablicę właściwego typu")
    void toArray() {
        String[] names = Zadanie5.toArray(List.of("Anna", "Piotr"), String[]::new);

        assertArrayEquals(new String[]{"Anna", "Piotr"}, names);
        assertEquals(String[].class, names.getClass());
    }

    @Test
    @DisplayName("c) onlyOfType wybiera elementy typu i podtypów")
    void onlyOfType() {
        List<Object> mixed = List.of(1, "dwa", 3.0, "cztery", 5L);

        assertEquals(List.of("dwa", "cztery"), Zadanie5.onlyOfType(mixed, String.class));
        assertEquals(List.of(1, 3.0, 5L), Zadanie5.onlyOfType(mixed, Number.class));
        assertEquals(List.of(), Zadanie5.onlyOfType(mixed, Character.class));
    }
}
