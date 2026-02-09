package com.ztu.edu;

public class task1 extends Thread{
    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("Я люблю програмувати!!! " + i);
        }
    }
    public static void main(String[] args) {
        task1 Thread = new task1();
        System.out.println("New: " + Thread.getState());
        Thread.start();
        System.out.println("State after start: " + Thread.getState());
        System.out.println("Ім'я потоку: " + Thread.getName());
        System.out.println("Приорітет: " + Thread.getPriority());
        System.out.println("Alive: " + Thread.isAlive());
        System.out.println("Daemon: " + Thread.isDaemon());
        Thread.setName("NewThread");
        Thread.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Нове ім'я: " + Thread.getName());
        System.out.println("Новий приорітет: " + Thread.getPriority());
        try {
            Thread.join();
            System.out.println("State after completion: " + Thread.getState());
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted: " + e.getMessage());
        }
        Thread mainThread = Thread.currentThread();
        System.out.println("Головний потік: " + mainThread.getName());
        System.out.println("Приорітет головного потоку: " + mainThread.getPriority());
    }
}
