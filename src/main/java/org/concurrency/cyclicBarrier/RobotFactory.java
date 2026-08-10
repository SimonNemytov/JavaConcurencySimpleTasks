package org.concurrency.cyclicBarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class RobotFactory {

    /**
     * Представь, что ты пишешь систему для автомобильного завода.
     *     У тебя есть 4 потока-робота.
     *     Каждый робот устанавливает одну деталь: «Колесо 1», «Колесо 2», «Колесо 3» и «Колесо 4».
     *     Роботы работают с разной скоростью (используй Thread.sleep с рандомным временем).
     *     Машина может ехать дальше по конвейеру только тогда, когда все 4 колеса установлены.
     *     Завод работает в цикле: нужно собрать таким образом 3 машины подряд.
     *
     */

    public static void main(String[] args) throws BrokenBarrierException, InterruptedException {
        int carCount = 3;

        CyclicBarrier barrier = new CyclicBarrier(4,
                () -> System.out.println("Машина готова"));

        Runnable robot = () -> {
            for (int car = 0; car < carCount; car++) {
                String name = Thread.currentThread().getName();
                double time = Math.random() * 200;
                try {
                    Thread.sleep((long) time);
                    System.out.println(name + " установлено на машину " + (car + 1));
                    barrier.await();
                } catch (InterruptedException | BrokenBarrierException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        new Thread(robot, "Колесо 1").start();
        new Thread(robot, "Колесо 2").start();
        new Thread(robot, "Колесо 3").start();
        new Thread(robot, "Колесо 4").start();
    }
}
