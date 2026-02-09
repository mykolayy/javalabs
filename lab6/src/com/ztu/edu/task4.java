package com.ztu.edu;

import java.io.File;
import java.io.IOException;
public class task4 {
    public static void main(String[] args) {
        String baseDir = "directory_for_files";
        File baseDirectory = new File(baseDir);
        File innerDir = new File(baseDirectory, "inner_directory");
        if (innerDir.mkdir()) {
            System.out.println("Папку створено: " + innerDir.getAbsolutePath());
        } else {
            System.out.println("Помилка");
        }
        System.out.println("Батьківська папка: " + innerDir.getParent());
        File file1 = new File(innerDir, "file1.txt");
        File file2 = new File(innerDir, "file2.txt");
        try {
            if (file1.createNewFile() && file2.createNewFile()) {
                System.out.println("Файли: " + file1.getName() + ", " + file2.getName());
            } else {
                System.out.println("Помилка");
            }
        } catch (IOException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
        if (file1.delete()) {
            System.out.println("Видалено файл: " + file1.getName());
        } else {
            System.out.println("Помилка: " + file1.getName());
        }
        File renamedDir = new File(baseDirectory, "renamed_inner_directory");
        if (innerDir.renameTo(renamedDir)) {
            System.out.println("Перейменовано: " + renamedDir.getAbsolutePath());
        } else {
            System.out.println("Помилка.");
        }
        System.out.println("\nContents of " + baseDir + ":");
        File[] files = baseDirectory.listFiles();
        if (files != null) {
            for (File file : files) {
                String type = file.isDirectory() ? "Папка" : "Файл";
                long size = file.isFile() ? file.length() : 0;
                System.out.printf("Name: %s, Type: %s, Size: %d bytes%n", file.getName(), type, size);
            }
        } else {
            System.out.println("Не знайдено");
        }
    }
}