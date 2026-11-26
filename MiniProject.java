import java.util.Scanner;

class Student {
    private int studentId;
    private String name;
    private String department;
    private int[] marks = new int[3];
    private boolean marksEntered = false;

    Student(int studentId, String name, String department) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
    }

    public void enterMarks(int m1, int m2, int m3) {
        marks[0] = m1;
        marks[1] = m2;
        marks[2] = m3;
        marksEntered = true;
    }

    public int calculateTotal() {
        return marks[0] + marks[1] + marks[2];
    }

    public double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    public String calculateGrade() {
        double average = calculateAverage();

        if (average >= 90) {
            return "A+";
        } else if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else {
            return "Fail";
        }
    }

    public String calculateResult() {
        if (marks[0] >= 35 && marks[1] >= 35
                && marks[2] >= 35) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public void displayStudent() {
        System.out.println("\n===== STUDENT DETAILS =====");
        System.out.println("Student ID   : " + studentId);
        System.out.println("Name         : " + name);
        System.out.println("Department   : " + department);
    }

    public void displayReport() {
        if (!marksEntered) {
            System.out.println("Please enter marks first.");
            return;
        }

        displayStudent();

        System.out.println("Subject 1    : " + marks[0]);
        System.out.println("Subject 2    : " + marks[1]);
        System.out.println("Subject 3    : " + marks[2]);
        System.out.println("Total Marks  : " + calculateTotal());
        System.out.println("Average      : " + calculateAverage());
        System.out.println("Grade        : " + calculateGrade());
        System.out.println("Result       : " + calculateResult());
    }

    public boolean isMarksEntered() {
        return marksEntered;
    }
}

public class MiniProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student student = null;

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student");
            System.out.println("3. Enter Marks");
            System.out.println("4. Calculate Total");
            System.out.println("5. Calculate Average");
            System.out.println("6. Calculate Grade");
            System.out.println("7. Pass/Fail");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    student = new Student(id, name, department);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (student == null) {
                        System.out.println("Please add a student first.");
                    } else {
                        student.displayStudent();
                    }
                    break;

                case 3:
                    if (student == null) {
                        System.out.println("Please add a student first.");
                        break;
                    }

                    int m1, m2, m3;

                    do {
                        System.out.print("Enter Subject 1 Marks (0-100): ");
                        m1 = sc.nextInt();

                        if (m1 < 0 || m1 > 100) {
                            System.out.println("Invalid marks. Try again.");
                        }
                    } while (m1 < 0 || m1 > 100);

                    do {
                        System.out.print("Enter Subject 2 Marks (0-100): ");
                        m2 = sc.nextInt();

                        if (m2 < 0 || m2 > 100) {
                            System.out.println("Invalid marks. Try again.");
                        }
                    } while (m2 < 0 || m2 > 100);

                    do {
                        System.out.print("Enter Subject 3 Marks (0-100): ");
                        m3 = sc.nextInt();

                        if (m3 < 0 || m3 > 100) {
                            System.out.println("Invalid marks. Try again.");
                        }
                    } while (m3 < 0 || m3 > 100);

                    student.enterMarks(m1, m2, m3);

                    System.out.println("Marks entered successfully!");
                    break;

                case 4:
                    if (student == null || !student.isMarksEntered()) {
                        System.out.println("Please add a student and enter marks.");
                    } else {
                        System.out.println("Total Marks: " + student.calculateTotal());
                    }
                    break;

                case 5:
                    if (student == null || !student.isMarksEntered()) {
                        System.out.println("Please add a student and enter marks.");
                    } else {
                        System.out.println("Average: " + student.calculateAverage());
                    }
                    break;

                case 6:
                    if (student == null || !student.isMarksEntered()) {
                        System.out.println("Please add a student and enter marks.");
                    } else {
                        System.out.println("Grade: " + student.calculateGrade());
                    }
                    break;

                case 7:
                    if (student == null || !student.isMarksEntered()) {
                        System.out.println("Please add a student and enter marks.");
                    } else {
                        System.out.println("Result: " + student.calculateResult());
                    }
                    break;

                case 8:
                    System.out.println("Exiting Student Management System...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
