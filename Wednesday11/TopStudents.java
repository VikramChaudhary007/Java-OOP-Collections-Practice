package Wednesday11;

import java.util.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class TopStudents {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 85));
        students.add(new Student("Amit", 92));
        students.add(new Student("Neha", 78));
        students.add(new Student("Priya", 95));
        students.add(new Student("Karan", 88));

        // Sort students by marks (descending)
        students.sort((s1, s2) -> s2.marks - s1.marks);

        System.out.println("Top 3 Students:");

        for (int i = 0; i < 3 && i < students.size(); i++) {
            Student s = students.get(i);
            System.out.println(s.name + " - " + s.marks);
        }
    }
}