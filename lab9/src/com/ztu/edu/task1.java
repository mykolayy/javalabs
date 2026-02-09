package com.ztu.edu;
import java.util.regex.*;
public class task1 {
    public static void main(String[] args) {
        String employees = "\n  ПІБ: Голінський Микола Михайлович, Вік: 22, Посада: Програміст, Досвід: 3 роки, Адреса: вул. Шевченка, 42,\n  Емайл: kolya.glnsk@gmail.com, Телефон: +380-98-243-45-24;\n  ПІБ: Попов Андрій Олексійович, Вік: 25, Посада: SMM, Досвід: 5 років, Адреса: вул. Огієнка, 10,\n  Емайл: andrii.popov@mail.com, Телефон: +380-97-256-12-34; ";
        Pattern phonePattern = Pattern.compile("\\+380-\\d{2}-\\d{3}-\\d{2}-\\d{2}");
        Pattern emailPattern = Pattern.compile("\\b[\\w.%-]+@[\\w.-]+\\.[A-Za-z]{2,6}\\b");
        Matcher phoneMatcher = phonePattern.matcher(employees);
        Matcher emailMatcher = emailPattern.matcher(employees);
        System.out.println("Numbers:");
        while (phoneMatcher.find()) {
            System.out.println(phoneMatcher.group());
        }
        System.out.println("\nemail:");
        while (emailMatcher.find()) {
            System.out.println(emailMatcher.group());
        }
        String textWithDates = "Дата народження: 12.12.2003, 15.08.1999";
        String reformattedDates = textWithDates.replaceAll("(\\d{2})\\.(\\d{2})\\.(\\d{4})", "$3-$2-$1");
        System.out.println("\nДати:");
        System.out.println(reformattedDates);
        String updatedEmployees = employees.replaceAll("Програміст", "SMM").replaceAll("SMM", "Admin");
        System.out.println("\nОновлені дані співробітників:");
        System.out.println(updatedEmployees);
    }
}
