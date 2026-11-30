package pl.uo.generyki;

/**
 * Obiekt, który ma identyfikator typu ID (Long, String, UUID…). Nie zmieniaj tego pliku.
 *
 * Rekord z komponentem o nazwie id automatycznie implementuje metodę id() – zobacz Student i Course.
 */
public interface Identifiable<ID> {

    ID id();
}
