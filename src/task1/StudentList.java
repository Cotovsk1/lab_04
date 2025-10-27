package task1;

import java.util.Comparator;

/**
 * Represents a list of students and provides various iterator implementations
 * to traverse or sort the students based on different criteria. This class
 * is designed to manage a collection of Student objects and supports
 * multiple ways of iteration.
 *
 * This implementation uses inner static iterator classes to allow traversal of
 * the Student list in specific orders: sequential, alphabetical by name,
 * ascending by grade, and descending by grade.
 */
public class StudentList implements StudentCollection {
    private final java.util.List<Student> students;

    public StudentList() {
        this.students = new java.util.ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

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


    private static class SequentialIterator implements Iterator<Student> {
        private final java.util.List<Student> items;
        private int position = 0;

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


    private static class AlphabeticalIterator implements Iterator<Student> {
        private final java.util.List<Student> sortedItems;
        private int position = 0;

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

    private static class GradeAscendingIterator implements Iterator<Student> {
        private final java.util.List<Student> sortedItems;
        private int position = 0;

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

    private static class GradeDescendingIterator implements Iterator<Student> {
        private final java.util.List<Student> sortedItems;
        private int position = 0;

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