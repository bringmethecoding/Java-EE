package pl.uo.generyki;

import java.util.*;

/**
 * Zadanie 4 – repozytorium przechowujące obiekty w pamięci.
 *
 * Klasa ma te same parametry typu co interfejs Repository i przekazuje je dalej: implements Repository<T, ID>.
 * Jedna implementacja obsłuży każdy typ – Student, Course i każdy przyszły.
 */
public class InMemoryRepository<T extends Identifiable<ID>, ID> implements Repository<T, ID> {

    // TODO a) pole przechowujące obiekty: mapa id → obiekt.
    //         Użyj LinkedHashMap, żeby findAll zwracało obiekty w kolejności dodania.
    private final Map<ID, T> storage = new LinkedHashMap<>();

    /** b) Obiekt z id równym null → IllegalArgumentException. */
    @Override
    public T save(T entity) {
        // TODO
        ID id = entity.id();
        if (id == null) {
            throw new IllegalArgumentException("Identyfikator nie może być null");
        }
        storage.put(id, entity);
        return entity;
//        throw new UnsupportedOperationException("TODO: zadanie 4b – save");
    }

    @Override
    public Optional<T> findById(ID id) {
        // TODO
        return Optional.ofNullable(storage.get(id));
//        throw new UnsupportedOperationException("TODO: zadanie 4c – findById");
    }

    @Override
    public List<T> findAll() {
        // TODO
        return new ArrayList<>(storage.values());
//        throw new UnsupportedOperationException("TODO: zadanie 4c – findAll");
    }

    @Override
    public boolean deleteById(ID id) {
        // TODO
        return storage.remove(id) != null;
//        throw new UnsupportedOperationException("TODO: zadanie 4c – deleteById");
    }

    @Override
    public long count() {
        // TODO
        return storage.size();
//        throw new UnsupportedOperationException("TODO: zadanie 4c – count");
    }
}
