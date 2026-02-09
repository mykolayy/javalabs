package com.ztu.edu;

import java.time.LocalDateTime;
import java.time.DayOfWeek;
import java.time.Month;
import java.time.Year;
import java.time.format.DateTimeFormatter;
public class task5 {
    public static void tasks5() {
        LocalDateTime labStart = LocalDateTime.of(2024, Month.NOVEMBER, 10, 10, 0, 0);
        System.out.println("День тижня: " + labStart.getDayOfWeek());
        System.out.println("День у році: " + labStart.getDayOfYear());
        System.out.println("Місяць: " + labStart.getMonth());
        System.out.println("Рік: " + labStart.getYear());
        System.out.println("Години: " + labStart.getHour());
        System.out.println("Хвилини: " + labStart.getMinute());
        System.out.println("Секунди: " + labStart.getSecond());
        int year = labStart.getYear();
        boolean isLeap = Year.isLeap(year);
        System.out.println("Чи є рік високосним: " + (isLeap ? "Так" : "Ні"));
        LocalDateTime currentTime = LocalDateTime.now();
        System.out.println("\nПоточний час: " + currentTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        if (currentTime.isAfter(labStart)) {
            System.out.println("Поточний час пізніше за час початку лабораторної.");
        } else if (currentTime.isBefore(labStart)) {
            System.out.println("Поточний час раніше за час початку лабораторної.");
        } else {
            System.out.println("Поточний час співпадає з часом початку лабораторної.");
        }
        LocalDateTime modifiedDateTime = labStart.plusDays(5).minusHours(2).plusMinutes(30);
        System.out.println("\nЗмінена дата і час: " + modifiedDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    }
}