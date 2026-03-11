package Wednesday11;

import java.util.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name;  // Only print the name
    }
}

public class GroupStudentsByMarks {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        students.add(new Student("Rahul", 85));
        students.add(new Student("Neha", 92));
        students.add(new Student("Amit", 85));
        students.add(new Student("Priya", 92));
        students.add(new Student("Karan", 78));

        // Create HashMap to group students by marks
        Map<Integer, List<Student>> grouped = new HashMap<>();

        for (Student s : students) {
            grouped.computeIfAbsent(s.marks, k -> new ArrayList<>()).add(s);
        }

        // Print grouped students
        for (Map.Entry<Integer, List<Student>> entry : grouped.entrySet()) {
            System.out.print("Marks: " + entry.getKey() + " > Students: ");

            // Convert list to string manually to avoid default object printing
            List<Student> list = entry.getValue();
            List<String> names = new ArrayList<>();
            for (Student st : list) {
                names.add(st.name);  // Use name field directly
            }
            System.out.println(names);
        }
    }
}