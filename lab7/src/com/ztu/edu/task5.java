package com.ztu.edu;

import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
public class task5 {
    private static final int ARRAY_SIZE = 1_000_000;
    private static final int THREAD_COUNT = 5;
    public static void main(String[] args) throws Exception {
        int[] array = new int[ARRAY_SIZE];
        Random random = new Random();
        for (int i = 0; i < ARRAY_SIZE; i++) {
            array[i] = random.nextInt(10);
        }
        long singleThreadStart = System.currentTimeMillis();
        long singleThreadSum = Sum(array);
        long singleThreadEnd = System.currentTimeMillis();
        System.out.println("Сума в однопоточному середовищі: " + singleThreadSum);
        System.out.println("Час виконання (однопотоковий): " + (singleThreadEnd - singleThreadStart) + " мс");
        long multiThreadStart = System.currentTimeMillis();
        long multiThreadSum = Multi(array);
        long multiThreadEnd = System.currentTimeMillis();
        System.out.println("Сума в багатопоточному середовищі: " + multiThreadSum);
        System.out.println("Час виконання (багатопотоковий): " + (multiThreadEnd - multiThreadStart) + " мс");
    }
    private static long Sum(int[] array) {
        long sum = 0;
        for (int value : array) {
            sum += value;
        }
        return sum;
    }
    private static long Multi(int[] array) throws Exception {
        ExecutorService executorService = Executors.newFixedThreadPool(THREAD_COUNT);
        int partSize = array.length / THREAD_COUNT;
        Future<Long>[] futures = new Future[THREAD_COUNT];
        for (int i = 0; i < THREAD_COUNT; i++) {
            int start = i * partSize;
            int end = (i == THREAD_COUNT - 1) ? array.length : start + partSize;
            futures[i] = executorService.submit(new Callable<Long>() {
                @Override
                public Long call() {
                    long sum = 0;
                    for (int j = start; j < end; j++) {
                        sum += array[j];
                    }
                    return sum;
                }
            });
        }
        long totalSum = 0;
        for (Future<Long> future : futures) {
            totalSum += future.get();
        }
        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.MINUTES);
        return totalSum;
    }
}
