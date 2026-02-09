package com.ztu.edu;

public class Teacher extends Person {
    private String subject;
    private String university;
    private Car car;

    public Teacher(String firstName, String lastName, int age, Gender gender, Location location, String subject, String university, Car car) {
        super(firstName, lastName, age, gender, location);
        this.subject = subject;
        this.university = university;
        this.car = car;
    }
    @Override
    public String getOccupation() {
        return "Teacher";
    }

    public void showDetails() {
        System.out.println("Subject: " + subject + ", University: " + university);
    }
}