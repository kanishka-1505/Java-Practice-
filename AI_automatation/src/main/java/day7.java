import java.util.List;
import java.util.Comparator;

public class day7 {
    // A record stores each student's name, department, and mark and provides accessors for them.
    record Student(String name, String department, int mark) {
    }

    // The program entry point creates sample students and demonstrates one stream for each question.
    public static void main(String[] args) {
        // List.of creates a fixed, unmodifiable list of sample student records.
        List<Student> students = List.of(
                new Student("Aarav", "CSE", 85),
                new Student("Meera", "ECE", 72),
                new Student("Kabir", "CSE", 78),
                new Student("Ananya", "ME", 68),
                new Student("Divya", "IT", 45),
                new Student("Rahul", "IT", 92)
        );

        System.out.println("CSE students:");
        students.stream()
                // Keep only students in the CSE department.
                .filter(student -> "CSE".equals(student.department()))
                // Convert each remaining student to their name.
                .map(Student::name)
                // Print each name.
                .forEach(System.out::println);

        // Filter for marks below 50, then count the matching students.
        long below50 = students.stream()
                .filter(student -> student.mark() < 50)
                .count();
        System.out.println("Students below 50: " + below50);

        System.out.println("Names in upper case:");
        students.stream()
                // Extract names, convert them to uppercase, sort A to Z, and print them.
                .map(Student::name)
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);

        // Extract marks, find the smallest one, and print it if the list has a result.
        students.stream()
                .map(Student::mark)
                .min(Integer::compareTo)
                .ifPresent(mark -> System.out.println("Lowest mark: " + mark));

        // Check whether every student has a mark greater than 30.
        boolean allAbove30 = students.stream()
                .allMatch(student -> student.mark() > 30);
        System.out.println("All marks above 30: " + allAbove30);

        // Keep IT students, convert their marks to integers, and add them together.
        int itMarksTotal = students.stream()
                .filter(student -> "IT".equals(student.department()))
                .mapToInt(Student::mark)
                .sum();
        System.out.println("Total IT marks: " + itMarksTotal);

        // Sort by mark from highest to lowest, skip the top scorer, then print the next student's name.
        students.stream()
                .sorted(Comparator.comparingInt(Student::mark).reversed())
                .skip(1)
                .map(Student::name)
                .findFirst()
                .ifPresent(name -> System.out.println("Second-highest scorer: " + name));
    }
}
