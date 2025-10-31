import java.util.Scanner;

public class AdmissionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student student = new Student();
        Admin admin = new Admin();

        while (true) {
            System.out.println("\n College Admission System ");
            System.out.println("1. Student Menu");
            System.out.println("2. Admin Menu");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int mainChoice = sc.nextInt();

            switch (mainChoice) {
                case 1:
                    System.out.println("\n Student Menu ");
                    System.out.println("1. Register");
                    System.out.println("2. View Status");
                    System.out.print("Enter your choice: ");
                    int stuChoice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    if (stuChoice == 1) {
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();
                        student.registerStudent(name, marks, course);
                    } else if (stuChoice == 2) {
                        student.viewStatus();
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;

                case 2:
                    System.out.println("\n Admin Menu ");
                    System.out.println("1. View All Students");
                    System.out.println("2. View Courses");
                    System.out.println("3. Allocate Courses");
                    System.out.print("Enter your choice: ");
                    int adminChoice = sc.nextInt();

                    switch (adminChoice) {
                        case 1:
                            admin.viewAllStudents();
                            break;
                        case 2:
                            admin.viewCourses();
                            break;
                        case 3:
                            admin.allocateCourses();
                            break;
                        default:
                            System.out.println("Invalid choice!");
                    }
                    break;

                case 3:
                    System.out.println(" Exiting... Thanks!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}