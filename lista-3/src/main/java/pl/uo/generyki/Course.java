package pl.uo.generyki;

/** Przedmiot identyfikowany kodem typu String, np. "JEE". Nie zmieniaj tego pliku. */
public record Course(String id, String name, int ects) implements Identifiable<String> {
}
