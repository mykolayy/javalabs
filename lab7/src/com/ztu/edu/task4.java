package com.ztu.edu;

public class task4 implements Runnable {
    private static int result = 1;
    private static final int LIMIT = 100;
    private static final Object lock = new Object();
    @Override
    public void run() {
        while (true) {
            synchronized (lock) {
                if (result > LIMIT) {
                    break;
                }
                System.out.print(Thread.currentThread().getName() + ": " + result + " ");
                result++;
            }
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " перервано.");
                return;
            }
        }
    }
    public static void main(String[] args) {
        task4 task = new task4();
        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task, "Thread-2");
        Thread thread3 = new Thread(task, "Thread-3");
        thread1.start();
        thread2.start();
        thread3.start();
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted: " + e.getMessage());
        }
        System.out.println("\nАрифметична прогресія завершена.");
    }
}
