package com.airtribe.learntrack.Repository;

import com.airtribe.learntrack.enums.EnrollStatus;

import java.time.LocalDate;

public class Enrollment {
    private String id;
    private String courseId;
    private String studentId;
    private String enrollmentDate;
    private EnrollStatus status;

    public Enrollment(String courseId, String studentId) {
        this(courseId, studentId, EnrollStatus.ACTIVE);
    }

    public Enrollment(String courseId, String studentId, EnrollStatus status) {
        this.courseId = courseId;
        this.studentId = studentId;
        this.id = "";
        this.enrollmentDate = LocalDate.now().toString();
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCourseId() {
        return courseId;
    }
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
    public String getStudentId() {
        return studentId;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public EnrollStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollStatus status) {
        this.status = status;
    }
}
