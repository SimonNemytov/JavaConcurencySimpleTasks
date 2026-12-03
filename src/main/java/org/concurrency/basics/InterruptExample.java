package org.concurrency.basics;

public class InterruptExample {

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            long counter = 0;
            try {
                Thread.sleep(60000);
            } catch (InterruptedException e) {
                System.out.println("Сон прерван");
                return;
            }
            System.out.println("worker is interrupted");
        });

        worker.start();
        worker.interrupt();
        worker.join();
        System.out.println("main finished");
    }
}
