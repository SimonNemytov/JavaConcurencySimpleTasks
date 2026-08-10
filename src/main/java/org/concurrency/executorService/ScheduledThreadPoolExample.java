package org.concurrency.executorService;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPoolExample {

    public static void main(String[] args) {
        ScheduledExecutorService service = Executors.newScheduledThreadPool(1);

        Runnable checkDatabase = ()-> {
            System.out.println("🔍 Проверка базы данных в: " + System.currentTimeMillis() / 1000);
            try {
                // Имитируем долгий запрос к базе
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("✅ Проверка завершена");
        };

        service.scheduleWithFixedDelay(checkDatabase, 0, 3, TimeUnit.SECONDS);

    }
}
