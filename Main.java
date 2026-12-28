
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = readNumber(sc, 1, 100);

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Student Details:");

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter roll number: ");
            int roll = readNumber(sc, 1, 100000);

            boolean duplicate = false;

            for (Student s : students) {
                if (s.rollNumber == roll) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("Duplicate roll number!");
                i--;
                continue;
            }

            int[] marks = new int[5];

            for (int j = 0; j < 5; j++) {
                System.out.print("Enter subject " + (j + 1) + " marks: ");
                marks[j] = readNumber(sc, 0, 100);
            }

            students.add(new Student(name, roll, marks));
        }

        // Display student report
        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.printf("%-15s %-10s %-10s %-12s %-8s%n",
                "Name", "Roll No", "Total", "Percentage", "Grade");

        for (Student s : students) {
            System.out.printf("%-15s %-10d %-10d %-12.2f %-8s%n",
                    s.name, s.rollNumber,
                    s.calculateTotal(),
                    s.calculatePercentage(),
                    s.calculateGrade());
        }

        // Find class topper
        Student topper = students.get(0);

        for (Student s : students) {
            if (s.calculateTotal() > topper.calculateTotal()) {
                topper = s;
            }
        }

        System.out.println("\nClass Topper: " + topper.name);
        System.out.println("Topper Total: " + topper.calculateTotal());

        // Search student by roll number
        System.out.print("\nEnter roll number to search: ");
        int searchRoll = readNumber(sc, 1, 100000);

        boolean found = false;

        for (Student s : students) {
            if (s.rollNumber == searchRoll) {
                System.out.println("Student Found!");
                System.out.println("Name: " + s.name);
                System.out.println("Roll Number: " + s.rollNumber);
                System.out.println("Total: " + s.calculateTotal());
                System.out.println("Percentage: " + s.calculatePercentage());
                System.out.println("Grade: " + s.calculateGrade());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }

        sc.close();
    }

    // Validate integer input
    static int readNumber(Scanner sc, int min, int max) {

        while (true) {
            try {
                int number = Integer.parseInt(sc.nextLine());

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println("Enter a number between "
                        + min + " and " + max);

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter numbers only:");
            }
        }
    }
}
