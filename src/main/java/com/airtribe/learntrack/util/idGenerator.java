package com.airtribe.learntrack.util;

public class idGenerator {
    private static int studentId = 1;
    private static int courseId = 1;
    private static int instructorId = 1;
    private static int enrollmentId = 1;
    public int nextstudentId(){
        return studentId++;
    }
    public int nextcourseId(){
        return courseId++;
    }
    public int nextinstructorId(){
        return instructorId++;
    }

    public int nextenrollmentId(){
        return enrollmentId++;
    }
}
