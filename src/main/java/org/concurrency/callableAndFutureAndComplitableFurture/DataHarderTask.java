package org.concurrency.callableAndFutureAndComplitableFurture;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DataHarderTask {

    /*
    Давай попробуем объединить знания.
    Представь, что тебе нужно собрать данные из двух разных сервисов
    одновременно, чтобы выдать пользователю отчет.

    Сервис А возвращает цену товара (100$).

    Сервис Б возвращает стоимость доставки (20$).

    А так же обработать возможную ошибку на этапе формирования цены.

    Нужно сложить их и вывести итог.
     */

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(2);

        CompletableFuture<Integer> deliveryFuture = CompletableFuture.supplyAsync(() -> {
            String name = Thread.currentThread().getName();
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(name + " закончил");
            return 100;
        }, service);

        CompletableFuture<Integer> priceFuture = CompletableFuture.supplyAsync(() -> {
            String name = Thread.currentThread().getName();
            if (new Random().nextBoolean()) {
                throw new RuntimeException();
            }
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(name + " закончил");
            return 2;
        }, service).exceptionally((throwable) -> {
            System.out.println("Выброшена ошибка на этапе цена");
            return 0;
        });

        CompletableFuture<Integer> result = deliveryFuture
                .thenCombine(priceFuture, (price, delivery) -> price + delivery);

        System.out.println("Результат : " + result.get());
        service.shutdown();
    }
}
