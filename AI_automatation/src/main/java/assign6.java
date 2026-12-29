import java.util.List;

import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.Predicate;

public class assign6 {
    // Calculates the final price after applying a discount.
    @FunctionalInterface
    interface Discount {
        /** Returns the price after discounting the given amount. */
        double apply(double price);
    }

    // Stores a student's name, marks, and gender flag for the examples below.
    static class Student {
        private final String name;
        private final int marks;
        private final boolean female;

        /** Creates a student with the supplied details. */
        Student(String name, int marks, boolean female) {
            this.name = name;
            this.marks = marks;
            this.female = female;
        }

        /** Formats the student's details for console output. */
        @Override
        public String toString() {
            return "Student{name='" + name + "', marks=" + marks + '}';
        }
    }

    /** Demonstrates collections, predicates, functions, and custom discount lambdas. */
    public static void main(String[] args) {
        // Create a mutable list of six sample students.
        List<Student> students = new ArrayList<>(List.of(
                new Student("Aarav", 85, false),
                new Student("Meera", 92, true),
                new Student("Kabir", 78, false),
                new Student("Ananya", 88, true),
                new Student("Rohan", 95, false),
                new Student("Isha", 81, true)
        ));

        // Remove students below 40 marks, sort highest marks first, and print them.
        students.removeIf(student -> student.marks < 40);
        students.sort((first, second) -> Integer.compare(second.marks, first.marks));
        students.forEach(System.out::println);

        // Combine predicates to find female students who scored at least 85.
        Predicate<Student> isTopper = student -> student.marks >= 85;
        Predicate<Student> isFemale = student -> student.female;
        Predicate<Student> femaleTopper = isTopper.and(isFemale);

        System.out.println("\nFemale toppers:");
        students.stream().filter(femaleTopper).forEach(System.out::println);

        // Convert each student into a "name - grade" string based on their marks.
        Function<Student, String> nameAndGrade = student -> {
            String grade;
            if (student.marks >= 90) {
                grade = "A";
            } else if (student.marks >= 80) {
                grade = "B";
            } else if (student.marks >= 70) {
                grade = "C";
            } else {
                grade = "D";
            }
            return student.name + " - " + grade;
        };

        System.out.println("\nNames and grades:");
        students.stream().map(nameAndGrade).forEach(System.out::println);

        // Define three discount strategies as lambdas.
        Discount tenPercentOff = price -> price * 0.90;
        Discount twentyPercentOff = price -> price * 0.80;
        Discount hundredOff = price -> price - 100;

        // Apply each strategy to the same sample price and display the results.
        double price = 1000;
        System.out.println("\nPrices after discounts:");
        System.out.println("10% off: " + tenPercentOff.apply(price));
        System.out.println("20% off: " + twentyPercentOff.apply(price));
        System.out.println("100 off: " + hundredOff.apply(price));
    }
}
