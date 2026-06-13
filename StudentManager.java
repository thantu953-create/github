import java.util.*;

public class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void add(Student s) { students.add(s); }

    public void sortByScore() { Collections.sort(students); }

    public void printAll() { for (Student s : students) System.out.println(s); }

    public static void main(String[] args) {
        StudentManager mgr = new StudentManager();

        mgr.add(new Student("S001", "Nguyen Van A", 7.5));
        mgr.add(new Student("S002", "Tran Thi B", 8.9));
        mgr.add(new Student("S003", "Le Van C", 6.2));

        System.out.println("Before sorting:");
        mgr.printAll();

        mgr.sortByScore();
        System.out.println("\nAfter sorting by ascending score:");
        mgr.printAll();

        Scanner sc = new Scanner(System.in);
        System.out.println("\nAdd a student? (y/n)");
        String ans = sc.nextLine().trim();
        if (ans.equalsIgnoreCase("y")) {
            System.out.print("ID: ");
            String id = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Score: ");
            double score = Double.parseDouble(sc.nextLine());
            mgr.add(new Student(id, name, score));
            System.out.println("\nAfter adding and sorting:");
            mgr.sortByScore();
            mgr.printAll();
        }
        sc.close();
    }
}
