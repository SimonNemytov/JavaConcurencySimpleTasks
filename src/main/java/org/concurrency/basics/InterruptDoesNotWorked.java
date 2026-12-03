package org.concurrency.basics;

public class InterruptDoesNotWorked {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("worker: начинаю итерацию");
                try {
                    Thread.sleep(1_000);
                } catch (InterruptedException e) {
                    System.out.println("catch: флаг = "
                            + Thread.currentThread().isInterrupted());
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("worker: завершён");
        });

        worker.start();
        Thread.sleep(200);
        worker.interrupt();

        System.out.println("main: прерывание запрошено, жду worker");
        worker.join();
        System.out.println("main: завершён");
    }
}
