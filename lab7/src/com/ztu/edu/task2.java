package com.ztu.edu;

public class task2 implements Runnable {
    @Override
    public void run() {
        try {
            for (int i = 0; i <= 10000; i++) {
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println(Thread.currentThread().getName() + ": Розрахунок завершено!!!");
                    return;
                }
                if (i % 10 == 0) {
                    System.out.println(Thread.currentThread().getName() + ": " + i);
                }
            }
        } catch (Exception e) {
            System.out.println("Exception in thread " + Thread.currentThread().getName() + ": " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        task2 task = new task2();
        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task, "Thread-2");
        Thread thread3 = new Thread(task, "Thread-3");
        thread1.start();
        thread2.start();
        thread3.start();
        try {
            Thread.sleep(2000);
            thread1.interrupt();
            thread2.interrupt();
            thread3.interrupt();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted: " + e.getMessage());
        }
        System.out.println("Головний потік завершено.");
    }
}
