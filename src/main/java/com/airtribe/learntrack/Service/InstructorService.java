package com.airtribe.learntrack.Service;

import com.airtribe.learntrack.Repository.Instructor;

import java.util.ArrayList;
import java.util.List;

public class InstructorService
{
    private final List<Instructor> instructorList;
    //private List<Instructor> instructorList = new List<Instructor>();
    public InstructorService()
    {
        this.instructorList = new ArrayList<>();
    }
//    public InstructorService(List<Instructor> instructors)
//    {
//        this.instructorList = instructors;
//    }
    public List<Instructor> getInstructorList()
    {
        return instructorList;
    }
    public Instructor findInstructorByID(String id)
    {
        return(instructorList.stream().filter(instructor -> instructor.getId().equals(String.valueOf(id))).findFirst().orElse(null));
    }
    public void addInstructor(Instructor instructor)
    {
        instructorList.add(instructor);
    }
    public void removeInstructor(String id)
    {
        instructorList.removeIf(instructor -> instructor.getId().equals(String.valueOf(id)));
    }
    public void displayAllInstructors()
    {
        instructorList.forEach(Instructor::displayDetails);
    }
    public void updateInstructor(Instructor instructor,String newFirstName,String newLastName,String newEmail,String newExpertise)
    {
        instructor.setFirstName(newFirstName);
        instructor.setLastName(newLastName);
        instructor.setEmail(newEmail);
        instructor.setExpertise(newExpertise);
        System.out.println("Instructor " + instructor.getId()  + " has been updated");
    }
}
