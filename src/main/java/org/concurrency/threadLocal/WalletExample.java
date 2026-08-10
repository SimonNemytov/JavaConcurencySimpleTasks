package org.concurrency.threadLocal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WalletExample {

    static ThreadLocal<Integer> wallet = new ThreadLocal<>();

    public static void main(String[] args) {
        ExecutorService service = Executors.newFixedThreadPool(2);
        Runnable transaction = () -> {
            wallet.set(1000);
            System.out.println(Thread.currentThread().getName()
                    + " имел до " + wallet.get());
            int diff = (int) (Math.random() * 100);
            if (wallet.get() - diff > 0) {
                wallet.set(wallet.get() - diff);
            } else {
                System.out.println(Thread.currentThread().getName() +
                        " не имеет досаточно денег");
            }
            System.out.println(Thread.currentThread().getName()
                    + " имеет после " + wallet.get());
        };

        for (int i = 0; i < 3; i++) {
            new Thread(transaction, "Боб").start();
            new Thread(transaction, "Алиса").start();
            new Thread(transaction, "Софья").start();
        }

    }
}
