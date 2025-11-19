import java.util.*;

class Student {
    private String name;
    private String rollNumber;
    private String grade;

    // Constructor
    public Student(String name, String rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getGrade() {
        return grade;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    // Display student details
    public String toString() {
        return "Name: " + name + ", Roll No: " + rollNumber + ", Grade: " + grade;
    }
}

// Student Management System
class StudentManagementSystem {
    private ArrayList<Student> students = new ArrayList<>();

    // Add new student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println(" Student added successfully!");
    }

    // Remove student by roll number
    public void removeStudent(String rollNumber) {
        boolean found = false;
        for (Student s : students) {
            if (s.getRollNumber().equals(rollNumber)) {
                students.remove(s);
                System.out.println(" Student removed successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println(" Student not found!");
        }
    }

    // Search student by roll number
    public void searchStudent(String rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber().equals(rollNumber)) {
                System.out.println(" Student Found: " + s);
                return;
            }
        }
        System.out.println(" Student not found!");
    }

    // Display all students
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println(" No students found!");
        } else {
            System.out.println("\n List of Students:");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }
}

// Main class
public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();
        int choice;

        do {
            System.out.println("\n===== 🎓 STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Roll Number: ");
                    String roll = sc.nextLine();
                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();
                    sms.addStudent(new Student(name, roll, grade));
                    break;

                case 2:
                    System.out.print("Enter Roll Number to remove: ");
                    String rollRemove = sc.nextLine();
                    sms.removeStudent(rollRemove);
                    break;

                case 3:
                    System.out.print("Enter Roll Number to search: ");
                    String rollSearch = sc.nextLine();
                    sms.searchStudent(rollSearch);
                    break;

                case 4:
                    sms.displayAllStudents();
                    break;

                case 5:
                    System.out.println(" Exiting... Thank you!");
                    break;

                default:
                    System.out.println(" Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}