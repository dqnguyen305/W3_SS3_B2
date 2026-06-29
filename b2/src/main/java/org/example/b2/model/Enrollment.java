package org.example.b2.model;

public class Enrollment {
    private Long id;
    private Long courseId;
    private Long instructorId;
    private String studentName;

    public Enrollment() {}

    public Enrollment(Long id, Long courseId, Long instructorId, String studentName) {
        this.id = id;
        this.courseId = courseId;
        this.instructorId = instructorId;
        this.studentName = studentName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public Long getInstructorId() { return instructorId; }
    public void setInstructorId(Long instructorId) { this.instructorId = instructorId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
}