package org.concurrency.basics;

public class TwoThreadsExample {
    public static void main(String[] args) throws InterruptedException {

        System.out.println(Thread.currentThread().getName() + " начал!");

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try {
                    Thread.sleep(500);
                    System.out.println(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread t2 = new Thread(() -> {
            String alphabet = "ABCDE";

            for (int i = 0; i < 5; i++) {
                try {
                    var c = alphabet.charAt(i);
                    System.out.println(c);
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        });

        t1.start();
        t2.start();

        // comment this and main will not wait t1 and t2
        t1.join();
        t2.join();

        System.out.println(Thread.currentThread().getName() + " закончил!");
    }
}
