package com.airtribe.learntrack.Repository;

public class Instructor extends Person {
    private String id;
    private String expertise;

    public Instructor (String firstName, String lastName, String email, String expertise) {
        super(firstName, lastName, email);
        this.expertise = expertise;
    }
    public Instructor () {
        super();
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public void displayDetails(){
        System.out.println("Instructor: " + getFirstName() + " " + getLastName());
        System.out.println("Instructor ID: " + getId());
        System.out.println("Instructor Email: " + getEmail());
        System.out.println("Expertise: " + getExpertise());
    }
}
