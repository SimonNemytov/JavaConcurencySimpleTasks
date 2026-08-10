package org.concurrency.executorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class BridgeControl {

    public static void main(String[] args) {

        ExecutorService taxiService = Executors.newFixedThreadPool(10);
        Semaphore bridge = new Semaphore(2);

        for (int i = 0; i < 10; i++) {
            int carId = i;
            taxiService.execute(() -> {
                try {
                    bridge.acquire();
                    System.out.println("🚕 Такси " + carId + " въехало на мост.");

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                try {
                    int random = (int) (Math.random() * 2000);
                    Thread.sleep(random);
                    System.out.println("✅ Такси " + carId + " съехало с моста.");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } finally {
                    bridge.release();
                }
            });
        }

        taxiService.shutdown();

    }
}
