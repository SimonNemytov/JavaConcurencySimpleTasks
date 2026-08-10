package org.concurrency.callableAndFutureAndComplitableFurture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service = Executors.newSingleThreadExecutor();

        CompletableFuture<Integer> integerCompletableFuture = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Получили 1000");
            return 1000;
        }, service)
                .thenApply(it -> {
            try {
                Thread.sleep(600);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("добавили 500");
            return it + 500;
        });
        System.out.println("Ждем ответа от банка...");
        System.out.println("И того " + integerCompletableFuture.get());
        service.shutdown();
    }
}
