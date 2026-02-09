package com.ztu.edu;

import java.util.Formatter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class task3 {
    public static void taskstring3(){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String date = now.format(formatter);
        String[] items = {
                "Джинси", "Жіночий одяг", "1500,78 ₴",
                "Спідниця", "Жіночий одяг", "1000,56 ₴",
                "Краватка", "Чоловічий одяг", "500,78 ₴",
                "Майка", "Чоловічий одяг", "234,54 ₴",
                "Шорти", "Жіночий одяг", "256,54 ₴",
                "Поло", "Чоловічий одяг", "634,24 ₴",
                "Худі", "Чоловічий одяг", "841,22 ₴",
                "Рюкзак", "Жіночий одяг", "564,10 ₴",
                "Спортивні штани", "Чоловічий одяг", "2343,11 ₴",
                "Капелюх", "Жіночий одяг", "111,10 ₴",
        };
        String total = "7987,19 ₴";
        Formatter form = new Formatter();
        form.format("Дата та час покупки: %s%n", formatter);
        form.format("=========================================%n");
        form.format("%-3s %-15s %-15s %-10s%n", "№", "Товар", "Категорія", "Ціна");
        form.format("=========================================%n");
        for (int i = 0; i < items.length; i += 3) {
            form.format("%-3d %-15s %-15s %-10s%n", (i / 3) + 1, items[i], items[i + 1], items[i + 2]);
        }
        form.format("=========================================%n");
        form.format("Разом: %33s%n", total);
        form.format("=========================================%n");
        System.out.println(form);
        form.close();
    }
}