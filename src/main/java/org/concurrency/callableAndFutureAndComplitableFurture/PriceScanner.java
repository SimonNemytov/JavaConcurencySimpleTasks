package org.concurrency.callableAndFutureAndComplitableFurture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PriceScanner {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(3);

        System.out.println("Начало получения цен...");

        CompletableFuture<Integer> m1 = CompletableFuture.supplyAsync(() -> {
            sleep(200);
            return 100;
        }, service);
        CompletableFuture<Integer> m2 = CompletableFuture.supplyAsync(() -> {
            sleep(500);
            return 110;
        }, service);
        CompletableFuture<Integer> m3 = CompletableFuture.supplyAsync(() -> {
            sleep(100);
            return 105;
        }, service);

        // Используй CompletableFuture.allOf(...), чтобы дождаться всех
        CompletableFuture<Void> allTasks = CompletableFuture.allOf(m1, m2, m3);

        // Чтобы main не завершился раньше времени, вызови .join() или .get() у allTasks
        allTasks.join();

        System.out.println("Все цены получены!");
        service.shutdown();
    }

    // Вспомогательный метод для сна
    private static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
        }
    }
}
