package pl.uo.generyki;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Zadanie 4 – generyczne repozytorium: przechowuje obiekty typu T o identyfikatorach typu ID.
 *
 * Ograniczenie T extends Identifiable<ID> gwarantuje, że każdy obiekt T ma metodę id() zwracającą ID.
 * Ten sam interfejs obsłuży studentów (Repository<Student, Long>) i przedmioty (Repository<Course, String>).
 * Metody abstrakcyjne implementujesz w InMemoryRepository, a dwie metody default – tutaj.
 */
public interface Repository<T extends Identifiable<ID>, ID> {

    /** Zapisuje obiekt; obiekt o istniejącym już id zastępuje poprzedni. Zwraca zapisany obiekt. */
    T save(T entity);

    Optional<T> findById(ID id);

    /** Wszystkie obiekty w kolejności dodania. Zmiana zwróconej listy nie może zmienić repozytorium. */
    List<T> findAll();

    /** Usuwa obiekt o podanym id; zwraca true, jeśli taki obiekt istniał. */
    boolean deleteById(ID id);

    long count();

    /** d) Czy istnieje obiekt o podanym id. Skorzystaj z findById. */
    default boolean existsById(ID id) {
        // TODO
        return findById(id).isPresent();
//        throw new UnsupportedOperationException("TODO: zadanie 4d – existsById");
    }

    /**
     * e) Wszystkie obiekty spełniające warunek. Skorzystaj z findAll.
     *    Dzięki Predicate<? super T> warunek może dotyczyć także nadtypu, np. Predicate<Object>.
     */
    default List<T> findAllBy(Predicate<? super T> condition) {
        // TODO
        List<T> result = new ArrayList<>();
        for (T entity : findAll()) {
            if (condition.test(entity)) {
                result.add(entity);
            }
        }
        return result;
//        throw new UnsupportedOperationException("TODO: zadanie 4e – findAllBy");
    }
}
