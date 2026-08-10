package org.concurrency.cyclicBarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class GameLoading {
    public static void main(String[] args) throws InterruptedException, BrokenBarrierException {
        CyclicBarrier barrier = new CyclicBarrier(3,
                () -> System.out.println("Все системы готовы! Начинаем игру..."));

        Runnable task = () -> {
            String name = Thread.currentThread().getName();
            System.out.println(name + " загружает ресурсы");

            double time = Math.random() * 2000;
            try {
                Thread.sleep((long) time);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(name + " готов и ждет у барьера");

            try {
                barrier.await();
            } catch (InterruptedException | BrokenBarrierException e) {
                throw new RuntimeException(e);
            }
        };

        new Thread(task, "Поток-Рендер").start();
        new Thread(task, "Поток-Звук").start();
        new Thread(task, "Поток-Звук").start();
    }
}
