package com.airtribe.learntrack.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Course {
    private String id, courseName, description, durationInWeeks;
    private Boolean active;
    private List<Student> studentList;
    private Instructor instructor;

//    public Course(String id, String durationInWeeks, String description, String courseName,List<Student> students) {
//        this.id = id;
//        this.durationInWeeks = durationInWeeks;
//        this.description = description;
//        this.courseName = courseName;
//        this.studentList = new ArrayList<>(Objects.requireNonNullElseGet(students, ArrayList::new));
//        this.instructor = new Instructor();
//        this.active = false;
//    }
    public Course(String id, String durationInWeeks, String description, String courseName,Instructor instructor) {
        this.id = id;
        this.durationInWeeks = durationInWeeks;
        this.description = description;
        this.courseName = courseName;
        this.instructor = instructor == null ? new Instructor() : instructor;
        this.studentList = new ArrayList<>();
        this.active = false;
    }

//    public Course(String id, String durationInWeeks, String description, String courseName,Instructor instructor,List<Student> students ) {
//        this.id = id;
//        this.durationInWeeks = durationInWeeks;
//        this.description = description;
//        this.courseName = courseName;
//        this.instructor = instructor == null ? new Instructor() : instructor;
//        this.studentList = new ArrayList<>(Objects.requireNonNullElseGet(students, ArrayList::new));
//        this.active = false;
//    }

    public Course(String id, String durationInWeeks, String description, String courseName ) {
        this.id = id;
        this.durationInWeeks = durationInWeeks;
        this.description = description;
        this.courseName = courseName;
        this.active = false;
        this.studentList = new ArrayList<>();
        this.instructor = new Instructor();
    }

    public String getId() {
        return id;
    }

//    public void setId(String id) {
//        this.id = id;
//    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(String durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public void assignInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
    public void unassignInstructor() {
        instructor = null;
    }
    public void activateCourse() {
        this.active = true;
        System.out.println("Course " + this.courseName + " is now active");
    }
    public void deactivateCourse() {
        this.active = false;
        System.out.println("Course " + this.courseName + " has been deactivated");
    }

    public List<Student> getStudentList() {
        return studentList;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void displayCourseDetails() {
        System.out.println("Course Id: " + this.id);
        System.out.println("Course Name: " + this.courseName);
        System.out.println("Description: " + this.description);
        System.out.println("Duration in Weeks: " + this.durationInWeeks);
        System.out.println("Status: " + this.active);
        if (this.instructor.getFirstName() != null) {
            System.out.println("Instructor: " + this.instructor.getFirstName() + " " + this.instructor.getLastName());
        } else {
            System.out.println("Instructor: Not Assigned");
        }
        if (!this.studentList.isEmpty()) {
            System.out.println("Enrolled Students:");
            for (Student student : studentList) {
                System.out.println("- " + student.getFirstName() + " " + student.getLastName());
            }
        } else {
            System.out.println("Enrolled Students: None");
        }

    }
}
