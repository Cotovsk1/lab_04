package task1;

/**
 * Represents a student with a name and a grade.
 *
 * This class is a record that encapsulates the student's information
 * in an immutable data structure. It is primarily used to manage
 * student details such as their name and grade.
 *
 * The record provides a custom implementation of the {@code toString} method
 * for formatted string representation of a student.
 *
 * Fields:
 * - {@code name}: The name of the student.
 * - {@code grade}: The grade of the student.
 */
record Student(String name, double grade) {

    @Override
    public String toString() {
        return String.format("%-20s | Оцінка: %.2f", name, grade);
    }
}