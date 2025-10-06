import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    double marks;
    Student(String n, double m) {
        name = n;
        marks = m;
    }
    public String toString() {
        return name + " " + marks;
    }
}

public class StreamStudents {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Tamanna", 89),
            new Student("Aarav", 72),
            new Student("Meera", 94),
            new Student("Rohan", 67),
            new Student("Isha", 82)
        );

        System.out.println("Students scoring above 75% (sorted by marks):");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted((s1, s2) -> Double.compare(s2.marks, s1.marks))
                .map(s -> s.name)
                .forEach(System.out::println);
    }
}

