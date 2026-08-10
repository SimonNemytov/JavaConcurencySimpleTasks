package org.concurrency.threadLocal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SecretTask {

    static ThreadLocal<String> secret = new ThreadLocal<>();

    public static void main(String[] args) throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(1);

        executor.execute(() -> {
            secret.set("Секрет Боба 🤐");
            System.out.println("Боб записал секрет в потоке: " + Thread.currentThread().getName());
//             МЫ НЕ ДЕЛАЕМ
            secret.remove();
        });

        Thread.sleep(500); // Дадим Бобу время

        executor.execute(() -> {
            System.out.println("Алиса зашла в тот же поток: " + Thread.currentThread().getName());
            System.out.println("Алиса видит: " + secret.get());
        });

        executor.shutdown();
    }
}
