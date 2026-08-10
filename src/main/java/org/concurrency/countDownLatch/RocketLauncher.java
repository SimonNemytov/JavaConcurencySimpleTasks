package org.concurrency.countDownLatch;

import java.util.concurrent.CountDownLatch;

public class RocketLauncher {

    public static void main(String[] args) throws InterruptedException {
        //единоразовый каунтер который пока не пройдет весь не разблокирует основной поток
        CountDownLatch latch = new CountDownLatch(3);

        Thread engineer = new Thread(()->{
            try {
                System.out.println("Проверка топлива");
                Thread.sleep(100);
                latch.countDown();

                System.out.println("Проверка электроники");
                Thread.sleep(100);
                latch.countDown();

                System.out.println("Проверка связи");
                Thread.sleep(100);
                latch.countDown();

                System.out.println("Инженер закончил проверки.");
                Thread.sleep(100);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        engineer.start();
        System.out.println("Главный компьютер ждет готовности...");
        latch.await();
        System.out.println("Ракета запущена! 🚀");
    }
}
