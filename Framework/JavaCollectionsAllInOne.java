import java.util.*;

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class JavaCollectionsAllInOne {

    public static void main(String[] args) {

        kthSmallestElement();
        wordFrequency();
        queueAndStack();
        studentDetails();
        linkedListEquality();
        employeeDepartment();
    }

    static void kthSmallestElement() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(4);
        list.add(7);
        list.add(1);
        list.add(9);

        int k = 3;
        Collections.sort(list);
        System.out.println(list.get(k - 1));
    }

    static void wordFrequency() {
        String text = "java is easy and java is powerful";
        String[] words = text.split(" ");

        TreeMap<String, Integer> map = new TreeMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }

    static void queueAndStack() {

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);

        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }
        System.out.println();

        PriorityQueue<Integer> stack =
                new PriorityQueue<>(Collections.reverseOrder());

        stack.add(10);
        stack.add(20);
        stack.add(30);

        while (!stack.isEmpty()) {
            System.out.print(stack.poll() + " ");
        }
        System.out.println();
    }

    static void studentDetails() {
        TreeMap<Integer, Student> students = new TreeMap<>();

        students.put(101, new Student("Rahim", 20));
        students.put(102, new Student("Karim", 21));
        students.put(103, new Student("Shawon", 22));

        for (Map.Entry<Integer, Student> e : students.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue().name + " " + e.getValue().age);
        }
    }

    static void linkedListEquality() {
        LinkedList<Integer> list1 = new LinkedList<>();
        LinkedList<Integer> list2 = new LinkedList<>();

        list1.add(1);
        list1.add(2);
        list1.add(3);

        list2.add(1);
        list2.add(2);
        list2.add(3);

        System.out.println(list1.equals(list2));
    }

    static void employeeDepartment() {
        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(201, "HR");
        employees.put(202, "IT");
        employees.put(203, "Finance");

        for (Map.Entry<Integer, String> e : employees.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
