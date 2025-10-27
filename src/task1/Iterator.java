package task1;

/**
 * An interface that provides a way to traverse elements in a collection.
 *
 * This interface defines the methods required for sequentially accessing
 * elements in a collection without exposing its underlying representation.
 * It is typically implemented by custom or built-in collections to offer
 * iteration capabilities.
 *
 * @param <T> the type of elements being iterated over
 */
public interface Iterator<T> {
    boolean hasNext();
    T next();
}