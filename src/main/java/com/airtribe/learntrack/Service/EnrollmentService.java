package com.airtribe.learntrack.Service;

import com.airtribe.learntrack.Repository.Course;
import com.airtribe.learntrack.Repository.Enrollment;
import com.airtribe.learntrack.Repository.Student;
import com.airtribe.learntrack.enums.EnrollStatus;
import com.airtribe.learntrack.util.idGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnrollmentService {
	private final Map<String, List<Enrollment>> enrollmentsByCourseId = new HashMap<>();
	private final idGenerator idGen = new idGenerator();

	public void enrollStudent(Course course, Student student) {
		validateEnrollmentRequest(course, student);

		List<Enrollment> courseEnrollments = enrollmentsByCourseId.computeIfAbsent(course.getId(), id -> new ArrayList<>());
		Enrollment existing = findEnrollment(courseEnrollments, student.getId());
		if (existing != null) {
			if (existing.getStatus() == EnrollStatus.ACTIVE) {
				throw new IllegalStateException("Student is already enrolled in this course");
			}
			existing.setStatus(EnrollStatus.ACTIVE);
		} else {
			Enrollment newEnrollment = new Enrollment(course.getId(), student.getId(), EnrollStatus.ACTIVE);
			newEnrollment.setId("ENR" + idGen.nextenrollmentId());
			courseEnrollments.add(newEnrollment);
		}

		if (!course.getStudentList().contains(student)) {
			course.getStudentList().add(student);
		}
	}

	public void unenrollStudent(Course course, Student student) {
		validateCourseAndStudent(course, student);
		updateEnrollmentStatus(course.getId(), student.getId(), EnrollStatus.CANCELLED, course, student);
	}

	public boolean isStudentEnrolled(Course course, Student student) {
		validateCourseAndStudent(course, student);
		List<Enrollment> courseEnrollments = enrollmentsByCourseId.getOrDefault(course.getId(), Collections.emptyList());
		Enrollment enrollment = findEnrollment(courseEnrollments, student.getId());
		return enrollment != null && enrollment.getStatus() == EnrollStatus.ACTIVE;
	}

	public List<Student> getEnrolledStudents(Course course) {
		if (course == null) {
			throw new IllegalArgumentException("Course cannot be null");
		}
		return Collections.unmodifiableList(course.getStudentList());
	}

	public List<Course> getCoursesForStudent(List<Course> courses, Student student) {
		if (courses == null) {
			throw new IllegalArgumentException("Course list cannot be null");
		}
		if (student == null) {
			throw new IllegalArgumentException("Student cannot be null");
		}

		List<Course> enrolledCourses = new ArrayList<>();
		for (Course course : courses) {
			if (course == null) {
				continue;
			}
			List<Enrollment> courseEnrollments = enrollmentsByCourseId.getOrDefault(course.getId(), Collections.emptyList());
			Enrollment enrollment = findEnrollment(courseEnrollments, student.getId());
			if (enrollment != null && enrollment.getStatus() == EnrollStatus.ACTIVE) {
				enrolledCourses.add(course);
			}
		}
		return enrolledCourses;
	}

	public List<Enrollment> getEnrollmentsForStudent(String studentId) {
		if (studentId == null || studentId.trim().isEmpty()) {
			throw new IllegalArgumentException("Student id cannot be null or empty");
		}

		List<Enrollment> studentEnrollments = new ArrayList<>();
		for (List<Enrollment> courseEnrollments : enrollmentsByCourseId.values()) {
			for (Enrollment enrollment : courseEnrollments) {
				if (studentId.equals(enrollment.getStudentId())) {
					studentEnrollments.add(enrollment);
				}
			}
		}
		return Collections.unmodifiableList(studentEnrollments);
	}

	public void updateEnrollmentStatus(String courseId, String studentId, EnrollStatus status) {
		updateEnrollmentStatus(courseId, studentId, status, null, null);
	}

	public void updateEnrollmentStatus(String courseId, String studentId, EnrollStatus status, Course course, Student student) {
		if (courseId == null || courseId.trim().isEmpty()) {
			throw new IllegalArgumentException("Course id cannot be null or empty");
		}
		if (studentId == null || studentId.trim().isEmpty()) {
			throw new IllegalArgumentException("Student id cannot be null or empty");
		}
		if (status == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}

		List<Enrollment> courseEnrollments = enrollmentsByCourseId.get(courseId);
		if (courseEnrollments == null) {
			throw new IllegalStateException("No enrollments found for course " + courseId);
		}

		Enrollment enrollment = findEnrollment(courseEnrollments, studentId);
		if (enrollment == null) {
			throw new IllegalStateException("Student is not enrolled in course " + courseId);
		}

		enrollment.setStatus(status);

		if (course != null && student != null) {
			if (status == EnrollStatus.ACTIVE) {
				if (!course.getStudentList().contains(student)) {
					course.getStudentList().add(student);
				}
			} else {
				course.getStudentList().removeIf(s -> studentId.equals(s.getId()));
			}
		}
	}

	private void validateEnrollmentRequest(Course course, Student student) {
		validateCourseAndStudent(course, student);

		if (!Boolean.TRUE.equals(course.getActive())) {
			throw new IllegalStateException("Cannot enroll into an inactive course");
		}
		if (!Boolean.TRUE.equals(student.getActive())) {
			throw new IllegalStateException("Cannot enroll an inactive student");
		}
	}

	private void validateCourseAndStudent(Course course, Student student) {
		if (course == null) {
			throw new IllegalArgumentException("Course cannot be null");
		}
		if (student == null) {
			throw new IllegalArgumentException("Student cannot be null");
		}
		if (course.getStudentList() == null) {
			throw new IllegalStateException("Course student list is not initialized");
		}
	}

	private Enrollment findEnrollment(List<Enrollment> enrollments, String studentId) {
		for (Enrollment enrollment : enrollments) {
			if (studentId.equals(enrollment.getStudentId())) {
				return enrollment;
			}
		}
		return null;
	}
}
