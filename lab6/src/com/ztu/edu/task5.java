package com.ztu.edu;

import java.io.*;
import java.util.zip.*;
public class task5 {
    public static void create(String folderPath, String zipFilePath) {
        File folder = new File(folderPath);
        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("Неправильний шлях");
            return;
        }
        try (FileOutputStream fos = new FileOutputStream(zipFilePath);
             ZipOutputStream zos = new ZipOutputStream(fos)) {
            File[] files = folder.listFiles();
            if (files == null || files.length == 0) {
                System.out.println("Відсутні файли до архівації.");
                return;
            }
            for (File file : files) {
                if (file.isFile()) {
                    try (FileInputStream fis = new FileInputStream(file)) {
                        ZipEntry zipEntry = new ZipEntry(file.getName());
                        zos.putNextEntry(zipEntry);
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = fis.read(buffer)) > 0) {
                            zos.write(buffer, 0, length);
                        }
                        zos.closeEntry();
                        System.out.println("Додано до архіву: " + file.getName());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
    public static void read(String zipFilePath) {
        try (FileInputStream fis = new FileInputStream(zipFilePath);
             ZipInputStream zis = new ZipInputStream(fis)) {
            System.out.println("\nContents of archive:");
            ZipEntry zipEntry;
            while ((zipEntry = zis.getNextEntry()) != null) {
                System.out.println("- " + zipEntry.getName());
                zis.closeEntry();
            }
        } catch (IOException e) {
            System.out.println("Error reading archive: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        String folderPath = "directory_for_files";
        String zipFilePath = "archive.zip";
        create(folderPath, zipFilePath);
        read(zipFilePath);
    }
}
