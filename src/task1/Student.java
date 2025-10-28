package task1;

/**
 * Represents a student with a name and a grade.
 *
 * This record encapsulates student information in an immutable data structure.
 * It provides a custom string representation for displaying student details.
 *
 * @param name the name of the student
 * @param grade the grade of the student (0-100 scale)
 */
record Student(String name, double grade) {

    /**
     * Returns a formatted string representation of the student.
     *
     * @return a formatted string containing the student's name and grade
     */
    @Override
    public String toString() {
        return String.format("%-20s | Оцінка: %.2f", name, grade);
    }
}