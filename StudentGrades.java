import java.util.Scanner;

public class StudentGrades {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("How many students? ");
        int n = input.nextInt();

        while (n <= 0) {
            System.out.print("Wrong number. Enter again: ");
            n = input.nextInt();
        }
        input.nextLine(); // clear the line

        String[] name = new String[n];
        double[] m1 = new double[n];
        double[] m2 = new double[n];
        double[] m3 = new double[n];
        double[] total = new double[n];
        double[] avg = new double[n];
        String[] grade = new String[n];
        String[] result = new String[n];

        // read the students
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            name[i] = input.nextLine();

            System.out.print("Enter mark 1: ");
            m1[i] = input.nextDouble();
            while (m1[i] < 0 || m1[i] > 100) {
                System.out.print("Wrong mark. Enter mark 1 again: ");
                m1[i] = input.nextDouble();
            }

            System.out.print("Enter mark 2: ");
            m2[i] = input.nextDouble();
            while (m2[i] < 0 || m2[i] > 100) {
                System.out.print("Wrong mark. Enter mark 2 again: ");
                m2[i] = input.nextDouble();
            }

            System.out.print("Enter mark 3: ");
            m3[i] = input.nextDouble();
            while (m3[i] < 0 || m3[i] > 100) {
                System.out.print("Wrong mark. Enter mark 3 again: ");
                m3[i] = input.nextDouble();
            }
            input.nextLine(); // clear the line

            total[i] = m1[i] + m2[i] + m3[i];
            avg[i] = total[i] / 3;

            // find the grade
            if (avg[i] >= 90) {
                grade[i] = "A";
            } else if (avg[i] >= 80) {
                grade[i] = "B";
            } else if (avg[i] >= 70) {
                grade[i] = "C";
            } else if (avg[i] >= 50) {
                grade[i] = "D";
            } else {
                grade[i] = "F";
            }

            // pass or fail
            if (avg[i] >= 50) {
                result[i] = "Pass";
            } else {
                result[i] = "Fail";
            }
        }

        int choice = 0;

        // show the menu until the user exits
        while (choice != 6) {
            System.out.println();
            System.out.println("1. Show all students");
            System.out.println("2. Class average");
            System.out.println("3. Highest average");
            System.out.println("4. Count passed students");
            System.out.println("5. Search by name");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // clear the line

            switch (choice) {
                case 1:
                    for (int i = 0; i < n; i++) {
                        System.out.println("Name: " + name[i]);
                        System.out.println("Marks: " + m1[i] + ", " + m2[i] + ", " + m3[i]);
                        System.out.println("Total: " + total[i]);
                        System.out.println("Average: " + avg[i]);
                        System.out.println("Grade: " + grade[i]);
                        System.out.println("Result: " + result[i]);
                        System.out.println("-----------------");
                    }
                    break;

                case 2:
                    double sum = 0;
                    for (int i = 0; i < n; i++) {
                        sum = sum + avg[i];
                    }
                    System.out.println("Class average: " + sum / n);
                    break;

                case 3:
                    double max = avg[0];
                    for (int i = 0; i < n; i++) {
                        if (avg[i] > max) {
                            max = avg[i];
                        }
                    }
                    System.out.println("Highest average: " + max);
                    break;

                case 4:
                    int count = 0;
                    for (int i = 0; i < n; i++) {
                        if (avg[i] >= 50) {
                            count++;
                        }
                    }
                    System.out.println("Passed students: " + count);
                    break;

                case 5:
                    System.out.print("Enter name: ");
                    String search = input.nextLine();
                    boolean found = false;
                    for (int i = 0; i < n; i++) {
                        if (name[i].equals(search)) {
                            System.out.println("Average: " + avg[i]);
                            System.out.println("Grade: " + grade[i]);
                            System.out.println("Result: " + result[i]);
                            found = true;
                        }
                    }
                    if (found == false) {
                        System.out.println("Student not found");
                    }
                    break;

                case 6:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Wrong choice");
            }
        }
    }
}
