package com.ztu.edu;

import java.io.IOException;
import java.io.RandomAccessFile;
public class task3 {
    public static void appendTextAtPosition(String filePath, long position, String text) {
        try (RandomAccessFile raf = new RandomAccessFile(filePath, "rw")) {
            raf.seek(position);
            byte[] remainingBytes = new byte[(int) (raf.length() - position)];
            raf.readFully(remainingBytes);
            raf.seek(position);
            raf.write(text.getBytes());
            raf.write(remainingBytes);
            System.out.println("Текст додано успішно " + position);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        String filePath = "directory_for_files/products.txt";
        appendTextAtPosition(filePath, 0, "Одяг 1: Кофта\n");
        appendTextAtPosition(filePath, 4, "Одяг 2: Штани\n");

    }
}