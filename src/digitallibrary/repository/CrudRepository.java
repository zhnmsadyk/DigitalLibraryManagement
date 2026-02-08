package digitallibrary.repository;

import java.util.List;

public interface CrudRepository<T, ID> {
    void add(T item);
    T findById(ID id);
    List<T> findAll();
    void update(T item);

    default boolean isEmpty() {
        return findAll().isEmpty();
    }
}
