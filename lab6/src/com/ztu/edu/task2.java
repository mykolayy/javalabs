package com.ztu.edu;

import java.io.*;
public class task2 {
    public static void copyTextFile(String sourceFile, String targetFile) {
        try (BufferedReader reader = new BufferedReader(new FileReader(sourceFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(targetFile))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Текст з файлу успішно скопійовано");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void copyBinaryFile(String sourceFile, String targetFile) {
        try (
                FileInputStream inputStream = new FileInputStream(sourceFile);
                FileOutputStream outputStream = new FileOutputStream(targetFile)
        ) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            System.out.println("Файл успішно скопійовано");
        } catch (IOException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        String sourceFile = "directory_for_files/text.txt";
        String copyFile = "directory_for_files/copy.txt";
        copyTextFile(sourceFile, copyFile);
        String ImageFile = "directory_for_files/_1774.jpeg";
        String CopyFile = "directory_for_files/_102697600_gettyimages-103131833.jpg";
        copyBinaryFile(ImageFile, CopyFile);

    }
}
