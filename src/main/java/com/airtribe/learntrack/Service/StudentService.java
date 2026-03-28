package com.airtribe.learntrack.Service;
import com.airtribe.learntrack.Repository.Student;
import com.airtribe.learntrack.Repository.Course;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final List<Student> studentList;
//    CourseService courseService;
//    public StudentService(CourseService courseService){
//        this.courseService = courseService;
//    }
    public StudentService(){
        this.studentList = new ArrayList<>();
    }

    public void addStudent(Student student) {
        studentList.add(student);
        System.out.println("Student " + student.getFirstName() + " " + student.getLastName() + " has been added");
    }

    public void deactivateStudent(Student student) {
       student.setActive(false);
       System.out.println("Student " + student.getFirstName() + " " + student.getLastName() + " has been deactivated");
    }

    public List<Student> getStudentList() {
        return studentList;
    }

    public void displayStudentsCourse(Student student, CourseService courseService) {
        System.out.println("Student Id: " + student.getId() + "Student Name: " +student.getFirstName() + " " + student.getLastName() + " is enrolled in the following courses:");
        List<Course> enrolledCourses = courseService.getCoursesForStudent(student);
        if (enrolledCourses.isEmpty()) {
            System.out.println("No enrollments found for learner " + student.getId());
            return;
        }
        enrolledCourses.forEach(course -> {
            System.out.println("#####################################");
            courseService.displayCourseDetails(course);
            System.out.println("#####################################");
        });
    }

    public void displayAllStudents(){
        studentList.forEach(Student::displayDetails);
    }

    public Student findStudentById(String id){
        return(studentList.stream().filter(student -> student.getId().equals(id))
                .findFirst().orElse(null));
    }

    public void updateStudent(Student student,String newFirstName,String newLastName,String newEmail) {
        student.setFirstName(newFirstName);
        student.setLastName(newLastName);
        student.setEmail(newEmail);
        System.out.println("Student " + student.getId() + " has been updated");
    }
}
