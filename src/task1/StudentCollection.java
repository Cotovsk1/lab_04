package task1;


/**
 * Represents a collection of students with methods to create
 * various types of iterators for traversing the students in different orders.
 *
 * This interface implements the Aggregate pattern, providing multiple
 * iterator factories for different traversal strategies:
 * <ul>
 *   <li>Sequential order (insertion order)</li>
 *   <li>Alphabetical order (sorted by name)</li>
 *   <li>Ascending grade order</li>
 *   <li>Descending grade order</li>
 * </ul>
 */
public interface StudentCollection {
    /**
     * Creates an iterator that traverses students in their insertion order.
     *
     * @return an iterator for sequential traversal
     */
    Iterator<Student> createSequentialIterator();
    
    /**
     * Creates an iterator that traverses students in alphabetical order by name.
     *
     * @return an iterator for alphabetical traversal
     */
    Iterator<Student> createAlphabeticalIterator();
    
    /**
     * Creates an iterator that traverses students in ascending grade order.
     *
     * @return an iterator for ascending grade traversal
     */
    Iterator<Student> createGradeAscendingIterator();
    
    /**
     * Creates an iterator that traverses students in descending grade order.
     *
     * @return an iterator for descending grade traversal
     */
    Iterator<Student> createGradeDescendingIterator();
}
