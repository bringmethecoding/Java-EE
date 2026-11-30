package pl.uo.generyki;

/** Student identyfikowany numerem typu Long. Nie zmieniaj tego pliku. */
public record Student(Long id, String firstName, String lastName, int year) implements Identifiable<Long> {
}
