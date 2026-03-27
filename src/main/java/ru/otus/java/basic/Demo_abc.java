package ru.otus.java.basic;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Demo_abc {
    private static volatile char currentSymbol = 'A';
    private static final Object monitor = new Object();

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(3);

        Runnable taskA = () -> {
            for (int i = 0; i < 5; i++) {
                synchronized (monitor) {
                    while (currentSymbol != 'A') {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print("A");
                    safeSleep(100);
                    currentSymbol = 'B';
                    monitor.notifyAll();
                }
            }
        };

        Runnable taskB = () -> {
            for (int i = 0; i < 5; i++) {
                synchronized (monitor) {
                    while (currentSymbol != 'B') {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print("B");
                    safeSleep(100);
                    currentSymbol = 'C';
                    monitor.notifyAll();
                }
            }
        };

        Runnable taskC = () -> {
            for (int i = 0; i < 5; i++) {
                synchronized (monitor) {
                    while (currentSymbol != 'C') {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print("C");
                    safeSleep(100);
                    currentSymbol = 'A';
                    monitor.notifyAll();
                }
            }
        };

        pool.submit(taskA);
        pool.submit(taskB);
        pool.submit(taskC);

        pool.shutdown();
    }

    private static void safeSleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}