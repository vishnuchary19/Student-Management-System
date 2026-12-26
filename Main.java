import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\nStudent Management System");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("7. Calculate Average Marks");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
    case 1:
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(id, name, marks);
        students.add(s);

        System.out.println("Student added successfully!");
        break;

    case 2:
    if (students.isEmpty()) {
        System.out.println("No students found!");
    } else {
        System.out.println("ID  Name  Marks");

        for (Student student : students) {
            student.display();
        }
    }
    break;

    case 3:
    System.out.print("Enter Student ID: ");
    int searchId = sc.nextInt();

    boolean found = false;

    for (Student student : students) {
        if (student.id == searchId) {
            student.display();
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student not found!");
    }
    break;
    case 4:
    System.out.print("Enter Student ID: ");
    int updateId = sc.nextInt();
    sc.nextLine();

    boolean updated = false;

    for (Student student : students) {
        if (student.id == updateId) {

            System.out.print("Enter New Name: ");
            student.name = sc.nextLine();

            System.out.print("Enter New Marks: ");
            student.marks = sc.nextDouble();

            updated = true;
            System.out.println("Updated successfully!");
            break;
        }
    }

    if (!updated) {
        System.out.println("Student not found!");
    }
    break;

    case 5:
    System.out.print("Enter Student ID: ");
    int deleteId = sc.nextInt();

    boolean deleted = false;

    for (int i = 0; i < students.size(); i++) {
        if (students.get(i).id == deleteId) {
            students.remove(i);
            deleted = true;
            System.out.println("Student deleted successfully!");
            break;
        }
    }

    if (!deleted) {
        System.out.println("Student not found!");
    }
    break;

    case 6:
        System.out.println("Exiting...");
        sc.close();
        return;
        case 7:
    if (students.isEmpty()) {
        System.out.println("No students available!");
    } else {
        double total = 0;

        for (Student student : students) {
            total += student.marks;
        }

        double average = total / students.size();
        System.out.println("Average Marks: " + average);
    }
    break;
    

    default:
        System.out.println("Invalid choice!");
}
        }
    }
}
