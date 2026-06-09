import java.util.Scanner;

class Student {
    int id;
    String name;
    double cgpa;
    boolean placed;
}

public class PlacementManagement {

    static Student[] students = new Student[100];
    static int count = 0;

    public static void addStudent(Scanner sc) {
        Student s = new Student();

        System.out.print("Enter Student ID: ");
        s.id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        s.name = sc.nextLine();

        System.out.print("Enter CGPA: ");
        s.cgpa = sc.nextDouble();

        s.placed = false;

        students[count] = s;
        count++;

        System.out.println("Student Added Successfully!");
    }

    public static void displayStudents() {
        if (count == 0) {
            System.out.println("No Students Found!");
            return;
        }

        System.out.println("\n--- Student Details ---");
        for (int i = 0; i < count; i++) {
            System.out.println("ID: " + students[i].id);
            System.out.println("Name: " + students[i].name);
            System.out.println("CGPA: " + students[i].cgpa);
            System.out.println("Placed: " + (students[i].placed ? "Yes" : "No"));
            System.out.println("----------------------");
        }
    }

    public static void searchStudent(Scanner sc) {
        System.out.print("Enter Student ID to Search: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {
                System.out.println("Student Found!");
                System.out.println("Name: " + students[i].name);
                System.out.println("CGPA: " + students[i].cgpa);
                System.out.println("Placed: " + (students[i].placed ? "Yes" : "No"));
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    public static void markPlaced(Scanner sc) {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {
                students[i].placed = true;
                System.out.println("Student Marked as Placed!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    public static void eligibleStudents(Scanner sc) {
        System.out.print("Enter Minimum CGPA Required: ");
        double minCgpa = sc.nextDouble();

        boolean found = false;

        System.out.println("\nEligible Students:");
        for (int i = 0; i < count; i++) {
            if (students[i].cgpa >= minCgpa) {
                System.out.println(
                        students[i].id + " - " +
                        students[i].name + " - CGPA: " +
                        students[i].cgpa);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Eligible Students Found!");
        }
    }

    public static void deleteStudent(Scanner sc) {
        System.out.print("Enter Student ID to Delete: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                count--;
                System.out.println("Student Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Placement Drive Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Mark Student as Placed");
            System.out.println("5. Show Eligible Students");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent(sc);
                    break;

                case 4:
                    markPlaced(sc);
                    break;

                case 5:
                    eligibleStudents(sc);
                    break;

                case 6:
                    deleteStudent(sc);
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        // sc.close();
    }
}
