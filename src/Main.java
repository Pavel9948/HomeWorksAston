import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        students.add(new Student("Иван", "A-101", 1, Arrays.asList(5, 4, 4, 3)));
        students.add(new Student("Петр", "A-102", 1, Arrays.asList(2, 2, 3, 2)));
        students.add(new Student("Мария", "B-201", 2, Arrays.asList(5, 5, 4, 5)));
        students.add(new Student("Анна", "B-202", 2, Arrays.asList(3, 3, 3, 3)));
        students.add(new Student("Олег", "C-301", 3, Arrays.asList(2, 2, 2, 2)));

        System.out.println("Все студенты:");
        for (Student student : students) {
            System.out.println(student);
        }

        StudentUtils.removeLowPerformingStudents(students);

        System.out.println("\nПосле удаления студентов со средним баллом < 3:");
        for (Student student : students) {
            System.out.println(student);
        }

        StudentUtils.promoteStudents(students);

        System.out.println("\nПосле перевода на следующий курс:");
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\nСтуденты на 3 курсе:");
        StudentUtils.printStudents(students, 3);
    }
}