package com.airtribe.learntrack.Repository;

public class Student extends Person {

   private Boolean active;
    private String id;
    private String batch;

    public Student (String firstName, String lastName, String email) {
        super(firstName, lastName, email);
        this.active = false;
    }
    Student () {
        super();
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public void displayDetails(){
        System.out.println("Student: " + getFirstName() + " " + getLastName());
        System.out.println("Student ID: " + getId());
        System.out.println("Student Email: " + getEmail());
        System.out.println("Status: " + getActive());
    }
    public void activatePerson()
    {
        this.active = true;
    }
}
