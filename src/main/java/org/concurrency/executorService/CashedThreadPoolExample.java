package org.concurrency.executorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CashedThreadPoolExample {
    /**
     * Давай увидим, как CachedThreadPool умеет создавать потоки.
     * Попробуем запустить 100 очень коротких задач.
     * Задание:
     *     Создай ExecutorService через Executors.newCachedThreadPool().
     *     Запусти цикл на 100 итераций.
     *     В каждой задаче выведи имя текущего потока и
     *     сделай небольшую паузу Thread.sleep(100).
     *     В конце не забудь shutdown().
     */

    public static void main(String[] args) {

        ExecutorService service = Executors.newCachedThreadPool();

        for (int i = 0; i < 1000; i++) {
            service.execute(() -> {
                String name = Thread.currentThread().getName();
                System.out.println(name + " starts");
                System.out.println(name + " ends");
            });
        }

        service.shutdown();
    }
}
