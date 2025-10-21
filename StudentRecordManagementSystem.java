import java.util.ArrayList;
import java.util.Scanner;

// Student class to represent individual student records
class Student {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Name: %-20s | Marks: %.2f", id, name, marks);
    }
}

// Main class for Student Record Management System
public class StudentRecordManagementSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        System.out.println("\n===  STUDENT RECORD MANAGEMENT SYSTEM  ===");
        int ch = 0;
        do {
            displayMenu();
            ch = getIntInput("\nEnter your choice: ");

            switch (ch) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    viewStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 0:
                    System.out.println("Thank you for using Student Record Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            System.out.println("-------------------------------");
        }while (ch != 0);
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\nPress 1 to Add New Student");
        System.out.println("Press 2 to View All Students");
        System.out.println("Press 3 to View Student by ID");
        System.out.println("Press 4 to Update Student");
        System.out.println("Press 5 to Delete Student");
        System.out.println("Press 0 to Exit");
    }

    // Add a new student
    private static void addStudent() {
        String name = getStringInput("Enter student name: ");
        double marks = getDoubleInput("Enter marks (0-100): ");

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Marks should be between 0 and 100.");
            return;
        }

        Student student = new Student(nextId++, name, marks);
        students.add(student);
        System.out.println("Student added successfully with ID: " + student.getId());
    }

    // View all students
    private static void viewAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found in the system.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("\nTotal Students: " + students.size());
    }

    // View student by ID
    private static void viewStudentById() {
        int id = getIntInput("Enter student ID: ");
        Student student = findStudentById(id);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student with ID " + id + " not found!");
        }
    }

    // Update student information
    private static void updateStudent() {
        int id = getIntInput("Enter student ID to update: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }

        System.out.println("Current Details: " + student);
        System.out.println("What do you want to update?");
        System.out.println("Press 1 for Name");
        System.out.println("Press 2 for Marks");
        System.out.println("Press 3 for Both");
        int ch = getIntInput("Enter choice: ");

        switch (ch) {
            case 1:
                String newName = getStringInput("Enter new name: ");
                student.setName(newName);
                System.out.println("Name updated successfully!");
                break;
            case 2:
                double newMarks = getDoubleInput("Enter new marks: ");
                if (newMarks < 0 || newMarks > 100) {
                    System.out.println("Invalid marks! Marks should be between 0 and 100.");
                    return;
                }
                student.setMarks(newMarks);
                System.out.println("Marks updated successfully!");
                break;
            case 3:
                newName = getStringInput("Enter new name: ");
                newMarks = getDoubleInput("Enter new marks: ");
                if (newMarks < 0 || newMarks > 100) {
                    System.out.println("Invalid marks! Marks should be between 0 and 100.");
                    return;
                }
                student.setName(newName);
                student.setMarks(newMarks);
                System.out.println("Student details updated successfully!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    // Remove a student
    private static void deleteStudent() {
        int id = getIntInput("Enter student ID to delete: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }

        System.out.println("Student to delete: " + student);
        String confirm = getStringInput("Are you sure you want to delete? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes")) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    // Find student by ID
    private static Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    // Integer input
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Double input
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
    // String input
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}