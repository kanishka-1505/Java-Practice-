import java.util.*;
public class day4 {
    /*
     * Kept changes:
     * - Replaced Student class with a record and marks validation (0-100).
     * - Kept the Student display format and map update/lookup example.
     * - Kept deterministic map output and the captured run output.
     * - Added and kept Asha's JSON output using a formatted text block.
     */
    record Student(String name, int marks) {
        Student {
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks must be between 0 and 100");
            }
        }

        @Override
        public String toString() {
            return name + " (" + marks + ")";
        }
    }

    /*
    100
    3
    {Asha=82, Rahul=79, Meera=100}
    79
    Asha (82)
    {
      "name": "Asha",
      "marks": 82
    }
    */

    public static void main(String args[]) {
        Map<String, Student> students = new LinkedHashMap<>();
        students.put("Asha", new Student("Asha", 82));
        students.put("Rahul", new Student("Rahul", 75));
        students.put("Meera", new Student("Meera", 91));
        students.put("Rahul", new Student("Rahul", 79));
        students.replace("Meera", new Student("Meera", 100));


        System.out.println(students.get("Meera").marks());
        System.out.println(students.size());
        System.out.println(students.entrySet().stream()
                .map(entry -> entry.getKey() + "=" + entry.getValue().marks())
                .collect(java.util.stream.Collectors.joining(", ", "{", "}")));
        System.out.println(students.get("Rahul").marks());
        System.out.println(students.get("Asha"));

        String studentJson = """
                {
                  "name": "%s",
                  "marks": %d
                }
                """.formatted(students.get("Asha").name(), students.get("Asha").marks());
        System.out.print(studentJson);

    }
}