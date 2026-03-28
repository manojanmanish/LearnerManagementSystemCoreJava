package com.airtribe.learntrack.Repository;

public abstract class Person {
    private String id;
    private String firstName;
    private String lastName;
    private String email;

    public Person (String firstName, String lastName, String email) {
        this.id = "";
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Person() {
    }

    public String getId() {
        return id;
    }

    abstract public void setId(String id);

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public abstract void displayDetails();
}
