package com.ztu.edu;

public class task2 {
    public static void stringtask2() {
        int num1 = 1;
        int num2 = 38;
        StringBuilder sb = new StringBuilder();
        sb.append(num1).append(" + ").append(num2).append(" = ").append(num1 + num2).append("\n");
        sb.append(num1).append(" - ").append(num2).append(" = ").append(num1 - num2).append("\n");
        sb.append(num1).append(" * ").append(num2).append(" = ").append(num1 * num2);
        System.out.println(sb.toString());
        StringBuilder sbCopy1 = new StringBuilder(sb.toString());
        int index = sbCopy1.indexOf("=");
        while (index != -1) {
            sbCopy1.deleteCharAt(index);
            sbCopy1.insert(index, "рівно");
            index = sbCopy1.indexOf("=", index + 4);
        }
        System.out.println(sbCopy1.toString());
        StringBuilder sbCopy2 = new StringBuilder(sb.toString());
        index = sbCopy2.indexOf("=");
        while (index != -1) {
            sbCopy2.replace(index, index + 1, "рівно");
            index = sbCopy2.indexOf("=", index + 4);
        }
        System.out.println(sbCopy2.toString());
        sb.reverse();
        System.out.println(sb.toString());
        System.out.println("\nДовжина: " + sb.length());
        System.out.println("місткість: " + sb.capacity());
    }
}
