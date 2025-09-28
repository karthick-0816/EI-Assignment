package virtualclassroommanager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClassroomManager manager = ClassroomManager.getInstance();

        System.out.println("=== Virtual Classroom Manager ===");

        boolean running = true;

        while (running) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Add Classroom");
            System.out.println("2. Add Student");
            System.out.println("3. Schedule Assignment");
            System.out.println("4. Submit Assignment");
            System.out.println("5. Mark Attendance");
            System.out.println("6. List Classrooms");
            System.out.println("7. List Students in Classroom");
            System.out.println("8. List Assignments in Classroom");
            System.out.println("9. Exit");
            System.out.print("Enter choice (1-9): ");

            String input = scanner.nextLine().trim();

            try {
                switch (input) {
                    case "1":
                        System.out.print("Enter classroom name: ");
                        String className = scanner.nextLine().trim();
                        manager.addClassroom(className);
                        break;

                    case "2":
                        System.out.print("Enter student ID: ");
                        String studentId = scanner.nextLine().trim();
                        System.out.print("Enter classroom name: ");
                        className = scanner.nextLine().trim();
                        manager.getClassroom(className).addStudent(new Student(studentId));
                        break;

                    case "3":
                        System.out.print("Enter classroom name: ");
                        className = scanner.nextLine().trim();
                        System.out.print("Enter assignment details: ");
                        String assignmentDetails = scanner.nextLine().trim();
                        manager.getClassroom(className).scheduleAssignment(assignmentDetails);
                        break;

                    case "4":
                        System.out.print("Enter student ID: ");
                        studentId = scanner.nextLine().trim();
                        System.out.print("Enter classroom name: ");
                        className = scanner.nextLine().trim();
                        System.out.print("Enter assignment details: ");
                        assignmentDetails = scanner.nextLine().trim();
                        manager.getClassroom(className).submitAssignment(studentId, assignmentDetails);
                        break;

                    case "5":
                        System.out.print("Enter student ID: ");
                        studentId = scanner.nextLine().trim();
                        System.out.print("Enter classroom name: ");
                        className = scanner.nextLine().trim();
                        manager.getClassroom(className).markAttendance(studentId);
                        break;

                    case "6":
                        manager.listClassrooms();
                        break;

                    case "7":
                        System.out.print("Enter classroom name: ");
                        className = scanner.nextLine().trim();
                        manager.getClassroom(className).listStudents();
                        break;

                    case "8":
                        System.out.print("Enter classroom name: ");
                        className = scanner.nextLine().trim();
                        manager.getClassroom(className).listAssignments();
                        break;

                    case "9":
                        Logger.log("Exiting Virtual Classroom Manager...");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option. Please enter a number from 1 to 9.");
                        break;
                }
            } catch (Exception e) {
                Logger.error(e.getMessage());
            }
        }

        scanner.close();
    }
}
