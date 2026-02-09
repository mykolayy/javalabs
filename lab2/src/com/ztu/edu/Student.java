package com.ztu.edu;

public class Student extends Person{
    private String course;
    private String speciality;

    public Student(String firstName, String lastName, int age, Gender gender, Location location, String course, String speciality) {
        super(firstName, lastName, age, gender, location);
        this.course = course;
        this.speciality = speciality;
    }

    @Override
    public String getOccupation() {
        return "Student";
    }

    public void showDetails() {
        System.out.println("Course: " + course + ", Speciality: " + speciality);
    }
}
