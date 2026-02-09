package com.ztu.edu;
import java.lang.annotation.*;
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Role {
    String name();
    String level() default "Junior";
}
@Role(name = "Manager", level = "Senior")
class Manager {
    public void manage() {
        System.out.println("Managing the team");
    }
}
public class task3 {
    public static void main(String[] args) {
        Class<Manager> managerClass = Manager.class;
        if (managerClass.isAnnotationPresent(Role.class)) {
            Role role = managerClass.getAnnotation(Role.class);
            System.out.println("Роль: " + role.name());
            System.out.println("Рівень: " + role.level());
        }
    }
}