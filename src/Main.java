// package src; // Removed to fix IDE path mismatch

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        // Shutdown hook to close connection
        Runtime.getRuntime().addShutdownHook(new Thread(DBConnection::close));

        System.out.println("===============================");
        System.out.println(" Student Management System (MongoDB)");
        System.out.println("===============================");

        while (true) {
            printMenu();
            int choice = -1;
            try {
                System.out.print("Enter Choice: ");
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addNewStudent();
                    break;
                case 2:
                    dao.displayAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    filterStudents();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add New Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search by Name");
        System.out.println("4. Filter by Course");
        System.out.println("5. Delete by Email");
        System.out.println("6. Exit");
        System.out.println("------------");
    }

    private static void addNewStudent() {
        System.out.println("\n--- Add Student ---");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        double gpa = 0.0;
        while (true) {
            try {
                System.out.print("Enter GPA: ");
                gpa = Double.parseDouble(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid GPA. Please enter a number.");
            }
        }

        Student student = new Student(name, email, course, gpa);
        dao.addStudent(student);
    }

    private static void searchStudent() {
        System.out.print("Enter Name to Search: ");
        String query = scanner.nextLine();
        dao.searchByName(query);
    }

    private static void filterStudents() {
        System.out.print("Enter Course to Filter: ");
        String course = scanner.nextLine();
        dao.filterByCourse(course);
    }

    private static void deleteStudent() {
        System.out.print("Enter Email of Student to delete: ");
        String email = scanner.nextLine();
        dao.deleteByEmail(email);
    }
}
