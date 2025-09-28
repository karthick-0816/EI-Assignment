package virtualclassroommanager;

import java.util.HashSet;
import java.util.Set;

public class Assignment {
    private String details;
    private Set<String> submittedStudents;

    public Assignment(String details) {
        this.details = details;
        this.submittedStudents = new HashSet<>();
    }

    public String getDetails() {
        return details;
    }

    public void submit(String studentId) throws Exception {
        if (submittedStudents.contains(studentId)) {
            throw new Exception("Student " + studentId + " already submitted this assignment.");
        }
        submittedStudents.add(studentId);
        Logger.log("Assignment submitted by Student [" + studentId + "].");
    }

    public boolean isSubmittedBy(String studentId) {
        return submittedStudents.contains(studentId);
    }
}
