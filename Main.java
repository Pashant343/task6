
import java.util.*;

// Generic Class
class Box<T> {
    T value;

    void setValue(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

// Student Class
class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + marks;
    }
}

public class Main {

    // Generic Method
    public static <T> void display(T data) {
        System.out.println(data);
    }

    public static void main(String[] args) {

        // 1. ArrayList vs LinkedList
        ArrayList<Integer> a = new ArrayList<>();
        LinkedList<Integer> l = new LinkedList<>();

        a.add(10);
        a.add(20);
        a.add(30);

        l.add(10);
        l.add(20);
        l.add(30);

        System.out.println("ArrayList: " + a);
        System.out.println("LinkedList: " + l);

        // 2. HashSet - Remove Duplicates
        ArrayList<Integer> numbers =
                new ArrayList<>(Arrays.asList(10, 20, 10, 30, 20));

        HashSet<Integer> set = new HashSet<>(numbers);

        System.out.println("\nOriginal List: " + numbers);
        System.out.println("Unique Elements: " + set);

        // 3. Stack - Undo Functionality
        Stack<String> stack = new Stack<>();

        stack.push("Open File");
        stack.push("Write Code");
        stack.push("Save File");

        System.out.println("\nStack: " + stack);
        System.out.println("Undo: " + stack.pop());
        System.out.println("After Undo: " + stack);

        // 4. Queue - Order Processing
        Queue<String> queue = new LinkedList<>();

        queue.offer("Order 101");
        queue.offer("Order 102");
        queue.offer("Order 103");

        System.out.println("\nOrder Processing:");

        while (!queue.isEmpty()) {
            System.out.println("Processing: " + queue.poll());
        }

        // 5. Comparator - Sort Students
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Rahul", 80));
        students.add(new Student(2, "Amit", 90));
        students.add(new Student(3, "Sneha", 75));

        Collections.sort(students,
                (s1, s2) -> s1.name.compareTo(s2.name));

        System.out.println("\nSort By Name:");

        for (Student s : students) {
            System.out.println(s);
        }

        Collections.sort(students,
                (s1, s2) -> Integer.compare(s2.marks, s1.marks));

        System.out.println("\nSort By Marks:");

        for (Student s : students) {
            System.out.println(s);
        }

        // 6. Generic Class
        Box<Integer> b1 = new Box<>();
        b1.setValue(100);

        Box<String> b2 = new Box<>();
        b2.setValue("Java Programming");

        System.out.println("\nGeneric Class:");
        System.out.println(b1.getValue());
        System.out.println(b2.getValue());

        // Generic Method
        System.out.println("\nGeneric Method:");
        display("Hello Java");
        display(500);
        display(45.50);
    }
}
