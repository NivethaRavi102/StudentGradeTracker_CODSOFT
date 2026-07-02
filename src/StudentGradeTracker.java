import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("======================================");
        System.out.println("      STUDENT GRADE TRACKER");
        System.out.println("======================================");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        String highestStudent = "";
        String lowestStudent = "";

        for (int i = 1; i <= n; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter Name : ");
            String name = sc.nextLine();

            int grade;

            while (true) {
                System.out.print("Enter Grade (0-100): ");
                grade = sc.nextInt();
                sc.nextLine();

                if (grade >= 0 && grade <= 100) {
                    break;
                } else {
                    System.out.println("Invalid grade! Enter between 0 and 100.");
                }
            }

            students.add(new Student(name, grade));

            total += grade;

            if (grade > highest) {
                highest = grade;
                highestStudent = name;
            }

            if (grade < lowest) {
                lowest = grade;
                lowestStudent = name;
            }
        }

        double average = (double) total / n;

        System.out.println("\n======================================");
        System.out.println("          SUMMARY REPORT");
        System.out.println("======================================");

        System.out.printf("%-20s %-10s%n", "Student Name", "Grade");
        System.out.println("--------------------------------------");

        for (Student s : students) {
            System.out.printf("%-20s %-10d%n", s.name, s.grade);
        }

        System.out.println("--------------------------------------");

        System.out.println("Total Students : " + n);
        System.out.println("Average Grade  : " + String.format("%.2f", average));
        System.out.println("Highest Grade  : " + highest + " (" + highestStudent + ")");
        System.out.println("Lowest Grade   : " + lowest + " (" + lowestStudent + ")");

        System.out.println("======================================");

        sc.close();
    }
}