package com.ztu.edu;

import java.lang.reflect.*;
public class task2 {
    public static void main(String[] args) throws Exception {
        Class<Employee> employeeClass1 = Employee.class;
        Class<?> employee2 = Class.forName("com.education.ztu.Employee");
        Employee employeeInstance = new Employee();
        Class<?> employee3 = employeeInstance.getClass();
        System.out.println("Поля:");
        for (Field field : employeeClass1.getDeclaredFields()) {
            System.out.println(field.getName() + " (" + field.getType() + ")");
        }
        System.out.println("\nМетоди:");
        for (Method method : employeeClass1.getDeclaredMethods()) {
            System.out.println(method.getName() + " (Return: " + method.getReturnType() + ")");
        }
        System.out.println("\nКонструктори:");
        for (Constructor<?> constructor : employeeClass1.getDeclaredConstructors()) {
            System.out.println(constructor);
        }
        Employee newEmployee = employeeClass1.getConstructor(String.class, int.class).newInstance("Олексій", 35);
        Method printInfoMethod = employeeClass1.getMethod("printInfo");
        printInfoMethod.invoke(newEmployee);
        Field ageField = employeeClass1.getDeclaredField("age");
        ageField.setAccessible(true);
        ageField.set(newEmployee, 40);
        System.out.println("\nЗмінений вік: " + ageField.get(newEmployee));
    }
}
