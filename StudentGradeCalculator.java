import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter marks for subject 1: ");
        double mark1 = scanner.nextDouble();

        System.out.print("Enter marks for subject 2: ");
        double mark2 = scanner.nextDouble();

        System.out.print("Enter marks for subject 3: ");
        double mark3 = scanner.nextDouble();

        if (!isValidMark(mark1) || !isValidMark(mark2) || !isValidMark(mark3)) {
            System.out.println("Invalid marks. Enter values between 0 and 100.");
            scanner.close();
            return;
        }

        double average = (mark1 + mark2 + mark3) / 3.0;
        String grade;

        if (average >= 90) {
            grade = "A";
        } else if (average >= 80) {
            grade = "B";
        } else if (average >= 70) {
            grade = "C";
        } else if (average >= 60) {
            grade = "D";
        } else if (average >= 50) {
            grade = "E";
        } else {
            grade = "F";
        }

        System.out.println("\n--- Student Result ---");
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%%%n", average);
        System.out.println("Grade: " + grade);

        if (average >= 50) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }

        scanner.close();
    }

    private static boolean isValidMark(double mark) {
        return mark >= 0 && mark <= 100;
    }
}
