import java.util.ArrayList;
import java.util.Scanner;

public class Task_5 {

    // Student class
    static class Student {
        String name;
        int rollNumber;
        String grade;

        Student(String name, int rollNumber, String grade) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return "Roll No: " + rollNumber + " | Name: " + name + " | Grade: " + grade;
        }
    }

    // Main list of students
    static ArrayList<Student> students = new ArrayList<>();

    // Add student
    public static void addStudent(Scanner sc) {
        System.out.print("Enter Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        System.out.print("Enter Grade: ");
        sc.nextLine();
        String grade = sc.nextLine();

        students.add(new Student(name, roll, grade));
        System.out.println("Student added successfully!");
    }

    // Remove student
    public static void removeStudent(Scanner sc) {
        System.out.print("Enter Roll Number to remove: ");
        int roll = sc.nextInt();

        Student s = searchStudent(roll);
        if (s != null) {
            students.remove(s);
            System.out.println("Student removed.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Search student
    public static Student searchStudent(int roll) {
        for (Student s : students) {
            if (s.rollNumber == roll) {
                return s;
            }
        }
        return null;
    }

    // Display all students
    public static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Update student details
    public static void updateStudent(Scanner sc) {
        System.out.print("Enter Roll Number of student to update: ");
        int roll = sc.nextInt();
        sc.nextLine();

        Student s = searchStudent(roll);

        if (s != null) {
            System.out.print("Enter new name: ");
            s.name = sc.nextLine();

            System.out.print("Enter new grade: ");
            s.grade = sc.nextLine();

            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Main Program
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Update Student");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent(sc);
                case 2 -> removeStudent(sc);
                case 3 -> {
                    System.out.print("Enter Roll Number to search: ");
                    Student s = searchStudent(sc.nextInt());
                    if (s != null) System.out.println("Found: " + s);
                    else System.out.println("Student not found.");
                }
                case 4 -> displayStudents();
                case 5 -> updateStudent(sc);
                case 0 -> System.out.println("Exiting system...");
                default -> System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
