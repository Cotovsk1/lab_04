package task1;


/**
 * Represents a collection of students with methods to create
 * various types of iterators for traversing the students in different orders.
 *
 * This interface is designed to provide flexibility when iterating through
 * student data, allowing traversal based on:
 * - Sequential order (the order in which students were added to the collection)
 * - Alphabetical order (sorted by student names)
 * - Grades in ascending order
 * - Grades in descending order
 */
public interface StudentCollection {
    Iterator<Student> createSequentialIterator();
    Iterator<Student> createAlphabeticalIterator();
    Iterator<Student> createGradeAscendingIterator();
    Iterator<Student> createGradeDescendingIterator();
}
