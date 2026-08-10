package org.concurrency.semaphore;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class CloudStorage {

    /**
     * Представь, что у твоего приложения есть доступ к API, которое разрешает только
     * 2 одновременных соединения.
     * Если 5 пользователей одновременно нажмут «Загрузить файл»,
     * мы должны пропустить только двоих, а остальные должны подождать.
     */

    public static void main(String[] args) {
        Semaphore semaphore = new Semaphore(2);

        Runnable uploadTask = () -> {
            double time = Math.random() * 2000;
            String name = Thread.currentThread().getName();
            boolean randomException = new Random().nextBoolean();
            try {
                semaphore.acquire();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            try {
                if (randomException) throw new RuntimeException();

                Thread.sleep((long) time);
                System.out.println(name + " загрузился");
            } catch (InterruptedException | RuntimeException e) {
                System.out.println("Внезапная ошибка при загрузке " + name);
            } finally {
                semaphore.release();
            }
        };

        new Thread(uploadTask,"Фото").start();
        new Thread(uploadTask,"Документ").start();
        new Thread(uploadTask,"Паспорт").start();
        new Thread(uploadTask,"Музыка").start();
        new Thread(uploadTask,"Мусор").start();
        new Thread(uploadTask,"Курсач").start();
    }
}
