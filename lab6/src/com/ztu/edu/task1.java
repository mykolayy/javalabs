package com.ztu.edu;

import java.util.Scanner;
public class task1 {
    public static class WrongLoginException extends Exception {
        public WrongLoginException() {
            super("Логін не правильний");
        }
        public WrongLoginException(String message) {
            super(message);
        }
    }
    public static class WrongPasswordException extends Exception {
        public WrongPasswordException() {
            super("Пароль не правильний");
        }
        public WrongPasswordException(String message) {
            super(message);
        }
    }
    public static boolean check(String login, String password, String confirmPassword) {
        try {
            if (!login.matches("[a-zA-Z0-9_]+") || login.length() >= 20) {
                throw new WrongLoginException("Логін повинен містити лише латинські літери, цифри та знак підкреслення, а також довжина має бути меншою за 20 символів");
            }
            if (!password.matches("[a-zA-Z0-9_]+") || password.length() >= 20) {
                throw new WrongPasswordException("Пароль повинен містити лише латинські літери, цифри та знак підкреслення, а також довжина має бути меншою за 20 символів");
            }
            if (!password.equals(confirmPassword)) {
                throw new WrongPasswordException("Паролі не збігаються");
            }
            return true;
        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть логін: ");
        String login = scanner.nextLine();
        System.out.print("Введіть пароль: ");
        String password = scanner.nextLine();
        System.out.print("Підтвердіть пароль: ");
        String confirmPassword = scanner.nextLine();
        boolean isValid = check(login, password, confirmPassword);
        if (isValid) {
            System.out.println("Логін і пароль правльні");
        } else {
            System.out.println("Логін або пароль не правильні");
        }
        scanner.close();

    }
}

