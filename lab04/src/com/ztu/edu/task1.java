package com.ztu.edu;

public class task1 {
    public static void string(){
        String text = "I learn Java!!!";
        System.out.println("Останній символ: "+text.charAt(text.length()-1));
        System.out.println("Закінчується на '!!!': "+text.endsWith("!!!"));
        System.out.println("Починається з 'I learn ': "+text.startsWith("I learn "));
        System.out.println("Містить 'Java': "+text.contains("Java"));
        System.out.println("Позиція 'Java': "+text.indexOf("Java"));
        String replacedText = text.replace('a', 'o');
        System.out.println("Замінити 'а' на 'о': "+replacedText);
        System.out.println("Верхній регістр: "+text.toUpperCase());
        System.out.println("Нижній регістр: "+text.toLowerCase());
        String substring = text.substring(text.indexOf("Java"), text.indexOf("Java") + 4);
        System.out.println("Вирізати 'Java': "+substring);
    }
}
