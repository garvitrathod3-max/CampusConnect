/** One student's registration for one event. */
public class Student {
    private final String name;
    private final String studentId;
    private final String branch;
    private final String semester;
    private final Event event;

    public Student(String name, String studentId, String branch,
                   String semester, Event event) {
        this.name = name;
        this.studentId = studentId;
        this.branch = branch;
        this.semester = semester;
        this.event = event;
    }

    public String getName() { return name; }
    public String getStudentId() { return studentId; }
    public String getBranch() { return branch; }
    public String getSemester() { return semester; }
    public Event getEvent() { return event; }
}