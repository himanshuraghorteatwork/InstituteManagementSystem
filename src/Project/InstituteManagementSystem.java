package Project;

import java.util.List;
import java.util.Scanner;

public class InstituteManagementSystem {

    private static final Scanner scanner = new Scanner(System.in);
    private static final FileManager fileManager = new FileManager("students.csv");

    public static void main(String[] args) {

        System.out.println("=== Institute Management System ===");
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addStudent();
                    break;

                case "2":
                    viewStudents();
                    break;

                case "3":
                    searchStudent();
                    break;

                case "4":
                    updateStudent();
                    break;

                case "5":
                    deleteStudent();
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        System.out.println("Exiting system...");
    }

    private static void printMenu() {
        System.out.println("\n1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("0. Exit");
        System.out.print("Enter Choice: ");
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();

        List<Student> list = fileManager.readAll();
        for (Student s : list) {
            if (s.getId().equals(id)) {
                System.out.println("Student with this ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        Student s = new Student(id, name, dept, age);
        fileManager.append(s);

        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {
        List<Student> list = fileManager.readAll();

        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("--- Student List ---");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    private static void searchStudent() {
        System.out.print("Enter ID to search: ");
        String id = scanner.nextLine();

        List<Student> list = fileManager.readAll();

        for (Student s : list) {
            if (s.getId().equals(id)) {
                System.out.println("Found: " + s);
                return;
            }
        }

        System.out.println("Student not found!");
    }

    private static void updateStudent() {
        System.out.print("Enter ID to update: ");
        String id = scanner.nextLine();

        List<Student> list = fileManager.readAll();
        boolean found = false;

        for (Student s : list) {
            if (s.getId().equals(id)) {
                found = true;

                System.out.println("Current: " + s);

                System.out.print("New Name (leave blank to keep): ");
                String newName = scanner.nextLine();
                if (!newName.isEmpty()) s.setName(newName);

                System.out.print("New Department (leave blank to keep): ");
                String newDept = scanner.nextLine();
                if (!newDept.isEmpty()) s.setDepartment(newDept);

                System.out.print("New Age (leave blank to keep): ");
                String newAge = scanner.nextLine();
                if (!newAge.isEmpty()) s.setAge(Integer.parseInt(newAge));

                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
            return;
        }

        fileManager.saveAll(list);
        System.out.println("Student updated.");
    }

    private static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        String id = scanner.nextLine();

        List<Student> list = fileManager.readAll();
        boolean removed = list.removeIf(s -> s.getId().equals(id));

        if (removed) {
            fileManager.saveAll(list);
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }
}
