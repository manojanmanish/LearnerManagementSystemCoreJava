package com.airtribe.learntrack.Service;

import com.airtribe.learntrack.Repository.Course;
import com.airtribe.learntrack.Repository.Enrollment;
import com.airtribe.learntrack.Repository.Instructor;
import com.airtribe.learntrack.Repository.Student;
import com.airtribe.learntrack.enums.EnrollStatus;
import com.airtribe.learntrack.enums.Expertise;
import com.airtribe.learntrack.util.idGenerator;

import java.util.Scanner;
import java.util.List;

public class LtsService {
    Scanner scanner = new Scanner(System.in);
    idGenerator idgen = new idGenerator();
    StudentService studentService = new StudentService();
    EnrollmentService enrollmentService = new EnrollmentService();
    CourseService courseService = new CourseService(enrollmentService);
    InstructorService instructorService = new InstructorService();
    int option;
    public void start() {
        System.out.println("Starting with the application...");
        //int option = 0;
        while(true){
          System.out.println("Select one of the following options to get started: ");
          System.out.println("1. Manage Learners");
          System.out.println("2. Manage Courses");
          System.out.println("3. Enrollment");
          System.out.println("4. Manage Instructors");
          System.out.println("5. Exit");
          try {
                option = Integer.parseInt(scanner.nextLine());
          } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please try again.");
                continue;
          }
          switch (option) {
              case 1:
                  manageLearner();
                  break;
              case 2:
                  manageCourses();
                  break;
              case 3:
                  enrollmentBL();
                  break;
              case 4:
                  manageInstructors();
                  break;
              case 5:
                  System.out.println("Bye! Exiting the application...");
                  return;
              default:
                  System.out.println("Invalid input. Please try again.");
          }
        }
    }

    private void manageInstructors() {
        while (true) {
            System.out.println("Instructor Module: Select one of the following options to get started: ");
            System.out.println("0. Return to Main Menu");
            System.out.println("1. Add Instructors");
            boolean hasInstructors = instructorService != null
                    && instructorService.getInstructorList() != null
                    && !instructorService.getInstructorList().isEmpty();
            if (hasInstructors) {
                System.out.println("2. View all Instructors ");
                System.out.println("3. View Instructor by ID");
                System.out.println("4. Remove Instructors");
                System.out.println("5. Update Instructors");
            }
            //int option = -1;

            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please try again.");
                continue;
            }
            switch (option) {
                case 0:
                    System.out.println("Returning to Main Menu...");
                    return;
                case 1:
                    System.out.println("Enter Instructor Info: First Name, Last Name, Email, Expertise (Enter QUIT to return to the Instructor Module)");
                    String firstName = readNonEmpty("First Name: ");
                    String lastName = readNonEmpty("Last Name: ");
                    String expertise = readEnumValue("Expertise (JAVA/NODE/DSA/SD): ", Expertise.class);
                    String email = readEmail("Email: ");
                    if (firstName.equals("QUIT") || lastName.equals("QUIT") || email.equals("QUIT") || expertise.equals("QUIT")) {
                        System.out.println("Returning to Instructor Module...");
                        break;
                    }
                    System.out.println("Adding a new Instructor...");
                    Instructor instructor = new Instructor(firstName, lastName, email, expertise);
                    instructor.setId("INS" + idgen.nextinstructorId());
                    instructorService.addInstructor(instructor);
                    System.out.println("Added Instructor with ID: " + instructor.getId());
                    break;
                case 2:
                    if (!hasInstructors) {
                        System.out.println("No instructors available.");
                        break;
                    }
                    System.out.println("Viewing all Instructors...:");
                    instructorService.displayAllInstructors();
                    break;
                case 3:
                    if (!hasInstructors) {
                        System.out.println("No instructors available.");
                        break;
                    }
                    String id = readNonEmpty("Enter Instructor ID to view details: ");
                    Instructor foundInstructor = instructorService.findInstructorByID(id);
                    if (foundInstructor != null) {
                        foundInstructor.displayDetails();
                    } else {
                        System.out.println("Instructor with ID " + id + " not found.");
                    }
                    break;
                case 4:
                    if (!hasInstructors) {
                        System.out.println("No instructors available.");
                        break;
                    }
                    String removeId = readNonEmpty("Enter Instructor ID to remove: ");
                    Instructor removeInstructor = instructorService.findInstructorByID(removeId);
                    if (removeInstructor != null) {
                        instructorService.removeInstructor(removeId);
                        System.out.println("Instructor with ID " + removeId + " has been removed.");
                    } else {
                        System.out.println("Instructor with ID " + removeId + " not found.");
                    }
                    break;
                case 5:
                    if (!hasInstructors) {
                        System.out.println("No instructors available.");
                        break;
                    }
                    String updateId = readNonEmpty("Enter Instructor ID to update: ");
                    Instructor updateInstructor = instructorService.findInstructorByID(updateId);
                    if (updateInstructor != null) {
                        String newFirstName = readNonEmpty("New First Name: ");
                        String newLastName = readNonEmpty("New Last Name: ");
                        String newEmail = readEmail("New Email: ");
                        String newExpertise = readEnumValue("New Expertise (JAVA/NODE/DSA/SD): ", Expertise.class);
                        if (newFirstName.equals("QUIT") || newLastName.equals("QUIT") || newEmail.equals("QUIT") || newExpertise.equals("QUIT")) {
                            System.out.println("Returning to Instructor Module...");
                            break;
                        }
                        instructorService.updateInstructor(updateInstructor,newFirstName,newLastName, newEmail, newExpertise);
                    } else {
                        System.out.println("Learner with ID " + updateId + " not found.");
                    }
                    break;
                case 6:
                    if (!hasInstructors) {
                        System.out.println("No instructors available.");
                        break;
                    }
                    String deactivateId = readNonEmpty("Enter Instructor ID to remove: ");
                    Instructor deactivateinstructor = instructorService.findInstructorByID(deactivateId);
                    if (deactivateinstructor != null) {
                        instructorService.removeInstructor(deactivateId);
                    } else {
                        System.out.println("Instructor with ID " + deactivateId + " not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid input. Please try again.");
                 } 
            }
        }

    private void enrollmentBL() {
        while (true) {
            System.out.println("Enrollment Module: Select one of the following options to get started: ");
            System.out.println("0. Return to Main Menu");
            System.out.println("1. Enroll a student in a course");
            System.out.println("2. View enrollments for a student");
            System.out.println("3. Mark enrollment as completed/cancelled");

            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please try again.");
                continue;
            }

            switch (option) {
                case 0:
                    System.out.println("Returning to Main Menu...");
                    return;
                case 1:
                    if (courseService == null || courseService.getCourseList() == null || courseService.getCourseList().isEmpty()) {
                        System.out.println("No courses available.");
                        break;
                    }
                    if (studentService == null || studentService.getStudentList() == null || studentService.getStudentList().isEmpty()) {
                        System.out.println("No students available.");
                        break;
                    }

                    String enrollCourseId = readNonEmpty("Enter Course ID: ");
                    Course courseToEnroll = courseService.findCourseById(enrollCourseId);
                    if (courseToEnroll == null) {
                        System.out.println("Course with ID " + enrollCourseId + " not found.");
                        break;
                    }

                    String enrollStudentId = readNonEmpty("Enter Student ID: ");
                    Student studentToEnroll = studentService.findStudentById(enrollStudentId);
                    if (studentToEnroll == null) {
                        System.out.println("Student with ID " + enrollStudentId + " not found.");
                        break;
                    }

                    try {
                        enrollmentService.enrollStudent(courseToEnroll, studentToEnroll);
                        System.out.println("Student " + enrollStudentId + " enrolled in course " + enrollCourseId);
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    if (studentService == null || studentService.getStudentList() == null || studentService.getStudentList().isEmpty()) {
                        System.out.println("No students available.");
                        break;
                    }

                    String studentId = readNonEmpty("Enter Student ID: ");
                    Student foundStudent = studentService.findStudentById(studentId);
                    if (foundStudent == null) {
                        System.out.println("Student with ID " + studentId + " not found.");
                        break;
                    }

                    try {
                        List<Enrollment> studentEnrollments = enrollmentService.getEnrollmentsForStudent(studentId);
                        if (studentEnrollments.isEmpty()) {
                            System.out.println("No enrollments found for student " + studentId);
                            break;
                        }
                        System.out.println("Enrollments for student " + studentId + ":");
                        studentEnrollments.forEach(enrollment -> {
                            Course enrolledCourse = courseService.findCourseById(enrollment.getCourseId());
                            String courseName = enrolledCourse == null ? "Unknown Course" : enrolledCourse.getCourseName();
                            System.out.println("Course ID: " + enrollment.getCourseId() + " | Course Name: " + courseName + " | Status: " + enrollment.getStatus());
                        });
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    if (courseService == null || courseService.getCourseList() == null || courseService.getCourseList().isEmpty()) {
                        System.out.println("No courses available.");
                        break;
                    }
                    if (studentService == null || studentService.getStudentList() == null || studentService.getStudentList().isEmpty()) {
                        System.out.println("No students available.");
                        break;
                    }

                    String statusCourseId = readNonEmpty("Enter Course ID: ");
                    Course statusCourse = courseService.findCourseById(statusCourseId);
                    if (statusCourse == null) {
                        System.out.println("Course with ID " + statusCourseId + " not found.");
                        break;
                    }

                    String statusStudentId = readNonEmpty("Enter Student ID: ");
                    Student statusStudent = studentService.findStudentById(statusStudentId);
                    if (statusStudent == null) {
                        System.out.println("Student with ID " + statusStudentId + " not found.");
                        break;
                    }

                    String statusValue = readEnumValue("Enter new status (COMPLETED/CANCELLED or QUIT): ", EnrollStatus.class);
                    if ("QUIT".equals(statusValue)) {
                        System.out.println("Returning to Enrollment Module...");
                        break;
                    }

                    EnrollStatus newStatus = EnrollStatus.valueOf(statusValue);
                    if (newStatus == EnrollStatus.ACTIVE) {
                        System.out.println("Only COMPLETED or CANCELLED are allowed here.");
                        break;
                    }

                    try {
                        enrollmentService.updateEnrollmentStatus(statusCourseId, statusStudentId, newStatus, statusCourse, statusStudent);
                        System.out.println("Enrollment status updated to " + newStatus + " for student " + statusStudentId + " in course " + statusCourseId);
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                default:
                    System.out.println("Invalid input. Please try again.");
            }
        }
    }

    private void manageCourses() {
        while (true) {
            System.out.println("Course Module: Select one of the following options to get started: ");
            System.out.println("0. Return to Main Menu");
            System.out.println("1. Add Course");

            boolean hasCourses = courseService != null
                    && courseService.getCourseList() != null
                    && !courseService.getCourseList().isEmpty();
            boolean hasInstructors = instructorService != null
                    && instructorService.getInstructorList() != null
                    && !instructorService.getInstructorList().isEmpty();

            if (hasCourses) {
                System.out.println("2. View all Courses");
                System.out.println("3. View Course by ID");
                System.out.println("4. Update Course");
                System.out.println("5. Deactivate Course");
                if (hasInstructors) {
                    System.out.println("6. Assign Instructor to Course");
                    System.out.println("7. Unassign Instructor from Course");
                }
                System.out.println("8. View Enrolled Learners for a Course");
            }

            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please try again.");
                continue;
            }

            switch (option) {
                case 0:
                    System.out.println("Returning to Main Menu...");
                    return;
                case 1:
                    if (courseService == null || courseService.getCourseList() == null) {
                        System.out.println("Course list is not initialized. Initialize it in CourseService first.");
                        break;
                    }

                    System.out.println("Enter Course Info: Name, Description, Duration in Weeks (Enter QUIT to return to the Course Module)");
                    String courseName = readNonEmpty("Course Name: ");
                    String description = readNonEmpty("Description: ");
                    String durationInWeeks = readNonEmpty("Duration in Weeks: ");
                    if (courseName.equals("QUIT") || description.equals("QUIT") || durationInWeeks.equals("QUIT")) {
                        System.out.println("Returning to Course Module...");
                        break;
                    }
                    System.out.println("Do you want to assign an instructor to the course?");
                    if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                        if (instructorService == null || instructorService.getInstructorList() == null || instructorService.getInstructorList().isEmpty()) {
                            System.out.println("No instructors available to assign.");
                            break;
                        }
                        String instructorId = readNonEmpty("Enter Instructor ID to assign: ");
                        Instructor instructorToAssign = instructorService.findInstructorByID(instructorId);
                        if (instructorToAssign != null) {
                            Course newCourse = new Course("CRS" + idgen.nextcourseId(), durationInWeeks, description, courseName, instructorToAssign);
                            System.out.println("Would you like to set course to active? yes/no");
                            if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                                newCourse.activateCourse();
                            }
                            break;
                        }
                        else{
                            System.out.println("Instructor with ID " + instructorId + " not found.");
                        }
                    } else {
                        System.out.println("No instructor has been assigned to this course for now.");
                    }
                    Course newCourse = new Course("CRS" + idgen.nextcourseId(), durationInWeeks, description, courseName);
                    System.out.println("Would you like to set course to active? yes/no");
                    if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                        newCourse.activateCourse();
                    }

                    courseService.getCourseList().add(newCourse);
                    System.out.println("Added course with ID: " + newCourse.getId());
                    break;
                case 2:
                    if (!hasCourses) {
                        System.out.println("No courses available.");
                        break;
                    }
                    System.out.println("Viewing all Courses:");
                    courseService.displayAllCourses();
                    break;
                case 3:
                    if (!hasCourses) {
                        System.out.println("No courses available.");
                        break;
                    }
                    String viewCourseId = readNonEmpty("Enter Course ID to view details: ");
                    Course foundCourse = courseService.findCourseById(viewCourseId);
                    if (foundCourse != null) {
                        courseService.displayCourseDetails(foundCourse);
                    } else {
                        System.out.println("Course with ID " + viewCourseId + " not found.");
                    }
                    break;
                case 4:
                    if (!hasCourses) {
                        System.out.println("No courses available.");
                        break;
                    }
                    String updateCourseId = readNonEmpty("Enter Course ID to update: ");
                    Course updateCourse = courseService.findCourseById(updateCourseId);
                    if (updateCourse != null) {
                        String newCourseName = readNonEmpty("New Course Name: ");
                        String newDescription = readNonEmpty("New Description: ");
                        String newDuration = readNonEmpty("New Duration in Weeks: ");
                        courseService.updateCourse(updateCourse, newDuration, newDescription, newCourseName);
                    } else {
                        System.out.println("Course with ID " + updateCourseId + " not found.");
                    }
                    break;
                case 5:
                    if (!hasCourses) {
                        System.out.println("No courses available.");
                        break;
                    }
                    String deactivateCourseId = readNonEmpty("Enter Course ID to deactivate: ");
                    Course deactivateCourse = courseService.findCourseById(deactivateCourseId);
                    if (deactivateCourse != null) {
                        courseService.deactivateCourse(deactivateCourse);
                    } else {
                        System.out.println("Course with ID " + deactivateCourseId + " not found.");
                    }
                    break;
                case 6:
                    if (!hasCourses) {
                        System.out.println("No courses available.");
                        break;
                    }
                    if (instructorService == null || instructorService.getInstructorList() == null || instructorService.getInstructorList().isEmpty()) {
                        System.out.println("No instructors available to assign.");
                        break;
                    }

                    String assignCourseId = readNonEmpty("Enter Course ID: ");
                    Course courseToAssign = courseService.findCourseById(assignCourseId);
                    if (courseToAssign == null) {
                        System.out.println("Course with ID " + assignCourseId + " not found.");
                        break;
                    }

                    String assignInstructorId = readNonEmpty("Enter Instructor ID to assign: ");
                    Instructor instructorToAssign = instructorService.findInstructorByID(assignInstructorId);
                    if (instructorToAssign == null) {
                        System.out.println("Instructor with ID " + assignInstructorId + " not found.");
                        break;
                    }

                    courseService.assignInstructor(courseToAssign, instructorToAssign);
                    System.out.println("Instructor assigned successfully.");
                    break;
                case 7:
                    if (!hasCourses) {
                        System.out.println("No courses available.");
                        break;
                    }
                    String unassignCourseId = readNonEmpty("Enter Course ID to unassign instructor: ");
                    Course courseToUnassign = courseService.findCourseById(unassignCourseId);
                    if (courseToUnassign != null) {
                        courseService.unassignInstructor(courseToUnassign);
                        System.out.println("Instructor unassigned successfully.");
                    } else {
                        System.out.println("Course with ID " + unassignCourseId + " not found.");
                    }
                    break;
                case 8:
                    if (!hasCourses) {
                        System.out.println("No courses available.");
                        break;
                    }
                    String learnersCourseId = readNonEmpty("Enter Course ID to view enrolled learners: ");
                    Course learnersCourse = courseService.findCourseById(learnersCourseId);
                    if (learnersCourse != null) {
                        courseService.displayStudentsCourse(learnersCourse);
                    } else {
                        System.out.println("Course with ID " + learnersCourseId + " not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid input. Please try again.");
            }
        }
    }

    private void manageLearner() {
        while(true){
            System.out.println("Learner Module: Select one of the following options to get started: ");
            System.out.println("0. Return to Main Menu");
            System.out.println("1. Add Learner");
            boolean hasStudents = studentService != null
                    && studentService.getStudentList() != null
                    && !studentService.getStudentList().isEmpty();
            if (hasStudents){
            System.out.println("2. View all Learners");
            System.out.println("3. View Learner by ID");
            System.out.println("4. View Courses that Learner/Learners are enrolled in");
            System.out.println("5. Update Learner");
            System.out.println("6. Deactivate Learner");
            }
            //int option = -1;

            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please try again.");
                continue;
            }
            switch (option) {
                case 0:
                    System.out.println("Returning to Main Menu...");
                    return;
                case 1:
                    System.out.println("Enter Learner Info: First Name, Last Name, Email (Enter QUIT to return to the Learner Module)");
                    String firstName = readNonEmpty("First Name: ");
                    String lastName = readNonEmpty("Last Name: ");
                    String email = readEmail("Email: ");
                    if (firstName.equals("QUIT") || lastName.equals("QUIT") || email.equals("QUIT")) {
                        System.out.println("Returning to Learner Module...");
                        break;
                    }
                    System.out.println("Adding a new learner...");
                    Student student = new Student(firstName, lastName, email);
                    student.setId("STU" + idgen.nextstudentId());
                    System.out.println("Would you like to set learner to active? yes/no");
                    if(scanner.nextLine().equalsIgnoreCase("yes")) {
                      student.setActive(true);
                      System.out.println("Learner is set to active");
                    }
                    studentService.addStudent(student);
                    System.out.println("Added learner with ID: " + student.getId());
                    break;
                case 2:
                    if (!hasStudents) {
                        System.out.println("No learners available.");
                        break;
                    }
                    System.out.println("Viewing all Learners:");
                    studentService.displayAllStudents();
                    break;
                case 3:
                    if (!hasStudents) {
                        System.out.println("No learners available.");
                        break;
                    }
                    String id = readNonEmpty("Enter Learner ID to view details: ");
                    Student foundstudent = studentService.findStudentById(id);
                    if (foundstudent != null) {
                        foundstudent.displayDetails();
                    } else {
                        System.out.println("Learner with ID " + id + " not found.");
                    }
                    break;
                case 4:
                    if (!hasStudents) {
                        System.out.println("No learners available.");
                        break;
                    }
                    if (courseService == null || courseService.getCourseList() == null) {
                        System.out.println("Course service/list is not initialized.");
                        break;
                    }
                    String learnerId = readNonEmpty("Enter Learner ID to view enrolled courses: ");
                    Student enrolledStudent = studentService.findStudentById(learnerId);
                    if (enrolledStudent == null) {
                        System.out.println("Learner with ID " + learnerId + " not found.");
                        break;
                    }
                    studentService.displayStudentsCourse(enrolledStudent,courseService);
                    break;
                case 5:
                    if (!hasStudents) {
                        System.out.println("No learners available.");
                        break;
                    }
                    String updateId = readNonEmpty("Enter Learner ID to update: ");
                    Student updatestudent = studentService.findStudentById(updateId);
                    if (updatestudent != null) {
                        String newFirstName = readNonEmpty("New First Name: ");
                        String newLastName = readNonEmpty("New Last Name: ");
                        String newEmail = readEmail("New Email: ");
                        studentService.updateStudent(updatestudent, newFirstName, newLastName, newEmail);
                    } else {
                        System.out.println("Learner with ID " + updateId + " not found.");
                    }
                    break;
                case 6:
                    if (!hasStudents) {
                        System.out.println("No learners available.");
                        break;
                    }
                    String deactivateId = readNonEmpty("Enter Learner ID to deactivate: ");
                    Student deactivatestudent = studentService.findStudentById(deactivateId);
                    if (deactivatestudent != null) {
                        studentService.deactivateStudent(deactivatestudent);
                    } else {
                        System.out.println("Learner with ID " + deactivateId + " not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid input. Please try again.");
            }
        }
    }

    private String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Value cannot be empty. Try again.");
        }
    }

    private String readEmail(String prompt) {
        while (true) {
            System.out.print(prompt);
            String email = scanner.nextLine().trim();
            // Simple email check for console app
            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) return email;
            System.out.println("Invalid email format. Try again.");
        }
    }

    private <E extends Enum<E>> String readEnumValue(String prompt, Class<E> enumClass) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (value.equalsIgnoreCase("QUIT")) {
                return "QUIT";
            }
            try {
                return Enum.valueOf(enumClass, value.toUpperCase()).name();
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid value. Returning to module. Please try again.");
                return "QUIT";
            }
        }
    }
}

