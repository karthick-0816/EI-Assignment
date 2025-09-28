package virtualclassroommanager;

import java.util.*;

public class Classroom {
    private String name;
    private Map<String, Student> students;
    private List<Assignment> assignments;

    public Classroom(String name) {
        this.name = name;
        this.students = new HashMap<>();
        this.assignments = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addStudent(Student student) throws Exception {
        if (students.containsKey(student.getId())) {
            throw new Exception("Student [" + student.getId() + "] already enrolled in " + name);
        }
        students.put(student.getId(), student);
        Logger.log("Student [" + student.getId() + "] has been enrolled in [" + name + "].");
    }

    public void markAttendance(String studentId) throws Exception {
        Student student = students.get(studentId);
        if (student == null) throw new Exception("Student [" + studentId + "] not found in " + name);
        student.markAttendance();
    }

    public void scheduleAssignment(String details) {
        Assignment assignment = new Assignment(details);
        assignments.add(assignment);
        Logger.log("Assignment for [" + name + "] scheduled: " + details);
    }

    public void submitAssignment(String studentId, String assignmentDetails) throws Exception {
        Student student = students.get(studentId);
        if (student == null) throw new Exception("Student [" + studentId + "] not enrolled in " + name);

        Assignment assignment = assignments.stream()
                .filter(a -> a.getDetails().equalsIgnoreCase(assignmentDetails))
                .findFirst()
                .orElseThrow(() -> new Exception("Assignment not found in " + name));

        student.submitAssignment(assignment);
        Logger.log("Assignment submitted by Student [" + studentId + "] in [" + name + "].");
    }

    public void listStudents() {
        if (students.isEmpty()) {
            Logger.log("No students in [" + name + "]");
            return;
        }
        Logger.log("Students in [" + name + "]:");
        students.values().forEach(s -> System.out.println("- " + s.getId() + " | Attendance: " + s.getAttendanceCount()));
    }

    public void listAssignments() {
        if (assignments.isEmpty()) {
            Logger.log("No assignments in [" + name + "]");
            return;
        }
        Logger.log("Assignments for [" + name + "]:");
        for (Assignment a : assignments) {
            System.out.print("- " + a.getDetails() + " | Submitted: ");
            boolean any = false;
            for (Student s : students.values()) {
                if (a.isSubmittedBy(s.getId())) {
                    System.out.print(s.getId() + " ");
                    any = true;
                }
            }
            if (!any) System.out.print("None");
            System.out.println();
        }
    }
}
