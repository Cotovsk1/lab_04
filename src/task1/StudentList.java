package task1;

import java.util.Comparator;

/**
 * Represents a concrete aggregate that stores students and provides
 * various iterator implementations to traverse them based on different criteria.
 *
 * This class implements the Iterator design pattern by providing multiple
 * iterator factories that create different concrete iterator implementations.
 * Each iterator type provides a specific traversal strategy without exposing
 * the internal list structure.
 */
public class StudentList implements StudentCollection {
    private final java.util.List<Student> students;

    /**
     * Constructs an empty student list.
     */
    public StudentList() {
        this.students = new java.util.ArrayList<>();
    }

    /**
     * Adds a student to the collection.
     *
     * @param student the student to add
     */
    public void addStudent(Student student) {
        students.add(student);
    }

    /**
     * Returns the number of students in the collection.
     *
     * @return the size of the student list
     */
    public int size() {
        return students.size();
    }

    @Override
    public Iterator<Student> createSequentialIterator() {
        return new SequentialIterator(students);
    }

    @Override
    public Iterator<Student> createAlphabeticalIterator() {
        return new AlphabeticalIterator(students);
    }

    @Override
    public Iterator<Student> createGradeAscendingIterator() {
        return new GradeAscendingIterator(students);
    }

    @Override
    public Iterator<Student> createGradeDescendingIterator() {
        return new GradeDescendingIterator(students);
    }

    /**
     * A concrete iterator that traverses students in their insertion order.
     */
    private static class SequentialIterator implements Iterator<Student> {
        private final java.util.List<Student> items;
        private int position = 0;

        /**
         * Constructs a sequential iterator with a copy of the student list.
         *
         * @param students the list of students to iterate
         */
        public SequentialIterator(java.util.List<Student> students) {
            this.items = new java.util.ArrayList<>(students);
        }

        @Override
        public boolean hasNext() {
            return position < items.size();
        }

        @Override
        public Student next() {
            return items.get(position++);
        }
    }

    /**
     * A concrete iterator that traverses students in alphabetical order by name.
     */
    private static class AlphabeticalIterator implements Iterator<Student> {
        private final java.util.List<Student> sortedItems;
        private int position = 0;

        /**
         * Constructs an alphabetical iterator with a sorted copy of the student list.
         *
         * @param students the list of students to iterate
         */
        public AlphabeticalIterator(java.util.List<Student> students) {
            this.sortedItems = new java.util.ArrayList<>(students);
            this.sortedItems.sort((s1, s2) -> s1.name().compareToIgnoreCase(s2.name()));
        }

        @Override
        public boolean hasNext() {
            return position < sortedItems.size();
        }

        @Override
        public Student next() {
            return sortedItems.get(position++);
        }
    }

    /**
     * A concrete iterator that traverses students in ascending grade order.
     */
    private static class GradeAscendingIterator implements Iterator<Student> {
        private final java.util.List<Student> sortedItems;
        private int position = 0;

        /**
         * Constructs an ascending grade iterator with a sorted copy of the student list.
         *
         * @param students the list of students to iterate
         */
        public GradeAscendingIterator(java.util.List<Student> students) {
            this.sortedItems = new java.util.ArrayList<>(students);
            this.sortedItems.sort(Comparator.comparingDouble(Student::grade));
        }

        @Override
        public boolean hasNext() {
            return position < sortedItems.size();
        }

        @Override
        public Student next() {
            return sortedItems.get(position++);
        }
    }

    /**
     * A concrete iterator that traverses students in descending grade order.
     */
    private static class GradeDescendingIterator implements Iterator<Student> {
        private final java.util.List<Student> sortedItems;
        private int position = 0;

        /**
         * Constructs a descending grade iterator with a sorted copy of the student list.
         *
         * @param students the list of students to iterate
         */
        public GradeDescendingIterator(java.util.List<Student> students) {
            this.sortedItems = new java.util.ArrayList<>(students);
            this.sortedItems.sort((s1, s2) -> Double.compare(s2.grade(), s1.grade()));
        }

        @Override
        public boolean hasNext() {
            return position < sortedItems.size();
        }

        @Override
        public Student next() {
            return sortedItems.get(position++);
        }
    }
}