package org.concurrency.callableAndFutureAndComplitableFurture;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThenComposeTaskExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(2);

        CompletableFuture<String> getUserId = CompletableFuture
                .supplyAsync(() -> {
                    System.out.println("Шаг 1: Получаем ID...");
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return UUID.randomUUID();
                }, service)
                .thenCompose((uuid -> {
                    System.out.println("Шаг 2: Получили ID " + uuid + ". Ищем email...");
                            try {
                                Thread.sleep(200);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            return CompletableFuture.supplyAsync(() -> "yura@mail.ru", service);
                        })
                );

        getUserId.get();
        service.shutdown();

    }

}
