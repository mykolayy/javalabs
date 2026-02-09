package com.ztu.edu;

public abstract class Person implements Human {
    private int age;
    private String firstName;
    private String lastName;
    private Gender gender;
    private Location location;
    private static int counter = 0;
    public Person() {
        counter++;
    }
    public Person(String firstName, String lastName, int age, Gender gender, Location location) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.location = location;
        counter++;
    }
    public static void showCounter() {
        System.out.println("Number of instances: " + counter);
    }
    public abstract String getOccupation();
    public void sayFullName() {
        System.out.println("Full Name: " + firstName + " " + lastName);
    }
    public void sayAge() {
        System.out.println("Age: " + age);
    }
    public void sayLocation() {
        System.out.println("Location: " + location);
    }
    public void sayGender() {
        System.out.println("Gender: " + gender);
    }
    public String getFullInfo() {
        return "Name: " + firstName + " " + lastName + ", Age: " + age + ", Gender: " + gender + ", Location: " + location;
    }
}
