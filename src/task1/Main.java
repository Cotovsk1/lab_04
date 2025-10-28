package task1;

/**
 * Demonstrates the Iterator design pattern using a student management system.
 *
 * This class shows how different iterators can traverse the same collection
 * in various orders without exposing the internal structure of the collection.
 */
public class Main {
    /**
     * The main method serves as the entry point for the application. 
     * It demonstrates the functionality of managing a list of students 
     * and iterates through the list in various orders:
     * <ul>
     *   <li>Sequential (insertion order)</li>
     *   <li>Alphabetical (by name)</li>
     *   <li>Ascending grades</li>
     *   <li>Descending grades</li>
     * </ul>
     *
     * @param args the command-line arguments passed to the application
     */
    public static void main(String[] args) {

        StudentList studentList = new StudentList();

        studentList.addStudent(new Student("Іванов Іван", 85.5));
        studentList.addStudent(new Student("Петренко Марія", 92.0));
        studentList.addStudent(new Student("Сидоренко Олег", 78.3));
        studentList.addStudent(new Student("Коваленко Анна", 95.7));
        studentList.addStudent(new Student("Бондаренко Петро", 88.9));
        studentList.addStudent(new Student("Мельник Олена", 91.2));

        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("  СИСТЕМА УПРАВЛІННЯ СТУДЕНТАМИ");
        System.out.println("  Всього студентів: " + studentList.size());
        System.out.println("═══════════════════════════════════════════════════\n");

        System.out.println(" 1. ПОСЛІДОВНИЙ ОБХІД (у порядку додавання):");
        System.out.println("───────────────────────────────────────────────────");
        Iterator<Student> sequentialIterator = studentList.createSequentialIterator();
        int count = 1;
        while (sequentialIterator.hasNext()) {
            System.out.println(count++ + ". " + sequentialIterator.next());
        }

        System.out.println("\n 2. ОБХІД ЗА АЛФАВІТОМ:");
        System.out.println("───────────────────────────────────────────────────");
        Iterator<Student> alphabeticalIterator = studentList.createAlphabeticalIterator();
        count = 1;
        while (alphabeticalIterator.hasNext()) {
            System.out.println(count++ + ". " + alphabeticalIterator.next());
        }

        System.out.println("\n 3. ОБХІД ЗА ОЦІНКАМИ (зростання):");
        System.out.println("───────────────────────────────────────────────────");
        Iterator<Student> gradeAscIterator = studentList.createGradeAscendingIterator();
        count = 1;
        while (gradeAscIterator.hasNext()) {
            System.out.println(count++ + ". " + gradeAscIterator.next());
        }

        System.out.println("\n 4. ОБХІД ЗА ОЦІНКАМИ (спадання):");
        System.out.println("───────────────────────────────────────────────────");
        Iterator<Student> gradeDescIterator = studentList.createGradeDescendingIterator();
        count = 1;
        while (gradeDescIterator.hasNext()) {
            System.out.println(count++ + ". " + gradeDescIterator.next());
        }

        System.out.println("\n═══════════════════════════════════════════════════");
        System.out.println("  Демонстрацію завершено!");
        System.out.println("═══════════════════════════════════════════════════");
    }
}