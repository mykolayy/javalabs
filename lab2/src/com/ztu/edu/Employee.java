package com.ztu.edu;

public class Employee extends Person{
    private String company;
    private String position;
    private Car car;
    public Employee(String firstName, String lastName, int age, Gender gender, Location location, String company, String position, Car car) {
        super(firstName, lastName, age, gender, location);
        this.company = company;
        this.position = position;
        this.car = car;
    }
    @Override
    public String getOccupation() {
        return "Employee";
    }
    public void showDetails() {
        System.out.println("Company: " + company + ", Position: " + position);
    }
}
