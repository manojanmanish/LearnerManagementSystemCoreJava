package com.airtribe.learntrack.Service;

import com.airtribe.learntrack.Repository.Course;
import com.airtribe.learntrack.Repository.Enrollment;
import com.airtribe.learntrack.Repository.Instructor;
import com.airtribe.learntrack.Repository.Student;
import com.airtribe.learntrack.enums.EnrollStatus;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private final List<Course> courseList;
    private final EnrollmentService enrollmentService;

//    public CourseService(List<Course> courseList, EnrollmentService enrollmentService) {
//        this.courseList = courseList;
//        this.enrollmentService = enrollmentService;
//    }
    public CourseService() {
        this.courseList = new ArrayList<>();
        this.enrollmentService = new EnrollmentService();
    }

    public CourseService(EnrollmentService enrollmentService) {
        this.courseList = new ArrayList<>();
        this.enrollmentService = enrollmentService == null ? new EnrollmentService() : enrollmentService;
    }

    public List<Course> getCourseList() {
        return courseList;
    }

    public List<Course> getCoursesForStudent(Student student) {
        return this.enrollmentService.getCoursesForStudent(this.courseList, student);
    }

    public List<Enrollment> getEnrollmentsForStudent(String studentId) {
        return this.enrollmentService.getEnrollmentsForStudent(studentId);
    }

    public void updateEnrollmentStatus(String courseId, String studentId, EnrollStatus status, Course course, Student student) {
        this.enrollmentService.updateEnrollmentStatus(courseId, studentId, status, course, student);
    }

    public void assignInstructor(Course course, Instructor instructor) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        course.assignInstructor(instructor);
    }

    public void unassignInstructor(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        course.unassignInstructor();
    }

//    public void activateCourse(Course course) {
//        course.setActive(true);
//        System.out.println("Course " + course.getCourseName() + " is now active");
//    }
    public void deactivateCourse(Course course) {
        course.setActive(false);
        System.out.println("Course " + course.getCourseName() + " has been deactivated");
    }
    public void displayCourseDetails(Course course) {
        System.out.println("Course Id: " + course.getId());
        System.out.println("Course Name: " + course.getCourseName());
        System.out.println("Description: " + course.getDescription());
        System.out.println("Duration in Weeks: " + course.getDurationInWeeks());
        System.out.println("Status: " + course.getActive());
        Instructor courseInstructor = course.getInstructor();
        boolean hasInstructor = courseInstructor != null && (
                (courseInstructor.getId() != null && !courseInstructor.getId().trim().isEmpty()) ||
                (courseInstructor.getFirstName() != null && !courseInstructor.getFirstName().trim().isEmpty())
        );
        if (hasInstructor) {
            String instructorName = (courseInstructor.getFirstName() == null ? "" : courseInstructor.getFirstName())
                    + " " + (courseInstructor.getLastName() == null ? "" : courseInstructor.getLastName());
            System.out.println("Instructor Assigned: " + instructorName.trim());
            if (courseInstructor.getId() != null && !courseInstructor.getId().trim().isEmpty()) {
                System.out.println("Instructor ID: " + courseInstructor.getId());
            }
        } else {
            System.out.println("Instructor Assigned: Not Assigned");
        }
    }
    public void displayAllCourses() {
        this.courseList.forEach(course -> {
            System.out.println("Course Id: " + course.getId());
            System.out.println("Course Name: " + course.getCourseName());
        });
    }
    public void displayStudentsCourse(Course course){
        List<Student> enrolledStudents = this.enrollmentService.getEnrolledStudents(course);
        if (enrolledStudents.isEmpty()) {
            System.out.println("No learners are assigned to course " + course.getId());
            return;
        }
        enrolledStudents.forEach(student -> {
            System.out.println("Student Id: " + student.getId());
            System.out.println("Student Name: " + student.getFirstName() + " " + student.getLastName());
        });
    }
    public Course findCourseById(String id){
        return(courseList.stream().filter(course -> course.getId().equals(id))
                .findFirst().orElse(null));
    }
    public void updateCourse(Course course, String durationInWeeks, String description, String courseName) {
        course.setDurationInWeeks(durationInWeeks);
        course.setDescription(description);
        course.setCourseName(courseName);
        System.out.println("Course " + course.getId() + " has been updated");
    }
}
