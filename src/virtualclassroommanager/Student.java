package virtualclassroommanager;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String id;
    private List<Assignment> submittedAssignments;
    private int attendanceCount;

    public Student(String id) {
        this.id = id;
        this.submittedAssignments = new ArrayList<>();
        this.attendanceCount = 0;
    }

    public String getId() {
        return id;
    }

    public void markAttendance() {
        attendanceCount++;
        Logger.log("Attendance marked for Student [" + id + "]. Total classes attended: " + attendanceCount);
    }

    public int getAttendanceCount() {
        return attendanceCount;
    }

    public void submitAssignment(Assignment assignment) throws Exception {
        assignment.submit(id);
        submittedAssignments.add(assignment);
    }

    public boolean hasSubmitted(Assignment assignment) {
        return submittedAssignments.contains(assignment);
    }
}
