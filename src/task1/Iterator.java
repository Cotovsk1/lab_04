package task1;

/**
 * An interface that provides a way to traverse elements in a collection.
 *
 * This interface defines the standard Iterator pattern methods required for
 * sequentially accessing elements in a collection without exposing its 
 * underlying representation.
 *
 * @param <T> the type of elements being iterated over
 */
public interface Iterator<T> {
    /**
     * Checks if there are more elements to iterate.
     *
     * @return {@code true} if the iteration has more elements, {@code false} otherwise
     */
    boolean hasNext();
    
    /**
     * Returns the next element in the iteration.
     *
     * @return the next element in the collection
     */
    T next();
}