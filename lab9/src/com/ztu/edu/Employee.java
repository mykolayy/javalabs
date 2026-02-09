package com.ztu.edu;

class Employee {
    public String name;
    private int age;
    public Employee() {}
    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void printInfo() {
        System.out.println("Співробітник: " + name + ", Вік: " + age);
    }
    private void setAge(int age) {
        this.age = age;
    }
}
