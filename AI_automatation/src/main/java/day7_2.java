import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class day7_2 {
    // Store each student's name, branch, and mark in one record.
    record Student(String name, String branch, int mark) {
    }

    public static void main(String[] args) {
        // Ten sample students across four branches.
        List<Student> students = List.of(
                new Student("Aarav", "CSE", 85),
                new Student("Meera", "ECE", 72),
                new Student("Kabir", "CSE", 78),
                new Student("Ananya", "ME", 68),
                new Student("Divya", "IT", 45),
                new Student("Rahul", "IT", 92),
                new Student("Nisha", "CSE", 88),
                new Student("Omar", "ECE", 39),
                new Student("Priya", "IT", 95),
                new Student("Vivek", "ME", 76)
        );

        // Print the report title with today's date.
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        System.out.println("Result report · " + today);

        // Join every name into one comma-separated line.
        String allNames = students.stream()
                .map(Student::name)
                .collect(Collectors.joining(", "));
        System.out.println("Students: " + allNames);

        // Group students by branch and count each group's members.
        Map<String, Long> studentsPerBranch = students.stream()
                .collect(Collectors.groupingBy(Student::branch, Collectors.counting()));
        System.out.println("Students per branch: " + studentsPerBranch);

        // Group by branch and calculate each group's average mark.
        Map<String, Double> averagePerBranch = students.stream()
                .collect(Collectors.groupingBy(Student::branch, Collectors.averagingInt(Student::mark)));
        averagePerBranch.forEach((branch, average) ->
                System.out.println(branch + " average: " + String.format(Locale.ROOT, "%.1f", average)));

        // Partition students into pass and fail name lists; 40 marks or higher is a pass.
        Map<Boolean, List<String>> resultLists = students.stream()
                .collect(Collectors.partitioningBy(
                        student -> student.mark() >= 40,
                        Collectors.mapping(Student::name, Collectors.toList())
                ));
        System.out.println("Pass: " + resultLists.get(true));
        System.out.println("Fail: " + resultLists.get(false));

        // Find a student with exactly 100 marks, or display "None" when no student matches.
        String perfectScoreStudent = students.stream()
                .filter(student -> student.mark() == 100)
                .map(Student::name)
                .findFirst()
                .orElse("None");
        System.out.println("Scored 100: " + perfectScoreStudent);
    }
}
