package pl.uo.generyki;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Zadanie dodatkowe – TypedEventBus")
class TypedEventBusTest {

    @Test
    @DisplayName("zdarzenie trafia do obsług swojego typu i nadtypów, w kolejności subskrypcji")
    void deliversToMatchingTypes() {
        TypedEventBus bus = new TypedEventBus();
        List<String> log = new ArrayList<>();
        bus.subscribe(String.class, s -> log.add("String:" + s.toUpperCase()));
        bus.subscribe(Object.class, o -> log.add("Object:" + o));
        bus.subscribe(Integer.class, i -> log.add("Integer:" + (i + 1)));

        assertEquals(2, bus.publish("ala"));
        assertEquals(2, bus.publish(41));
        assertEquals(1, bus.publish(2.5));

        assertEquals(List.of("String:ALA", "Object:ala", "Object:41", "Integer:42", "Object:2.5"), log);
    }

    @Test
    @DisplayName("obsługa nadtypu (Consumer<Object>) może subskrybować konkretny typ")
    void acceptsSupertypeHandler() {
        TypedEventBus bus = new TypedEventBus();
        List<Object> received = new ArrayList<>();
        Consumer<Object> collector = received::add;

        bus.subscribe(Number.class, collector);

        assertEquals(0, bus.publish("tekst"));
        assertEquals(1, bus.publish(7));
        assertEquals(List.of(7), received);
    }
}
