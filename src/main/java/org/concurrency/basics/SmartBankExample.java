package org.concurrency.basics;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class SmartBankExample {

    public static void main(String[] args) throws InterruptedException {
        SmartBank bank = new SmartBank();
        int threadsCount = 50;
        int iterations = 100;

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < threadsCount; i++) {
            Thread t = new Thread(() -> {
                for (int j = 0; j < iterations; j++) {
                    bank.transferAtomic();
                    bank.transferSync();
                }
            });
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) t.join();

        System.out.println("Результат Atomic: " + bank.getBalance());
        System.out.println("Результат Sync: " + bank.getSyncBalance());
    }

}

class SmartBank {
    private final AtomicInteger balance = new AtomicInteger(10000);

    private int syncBalance = 1000;
    // Способ 1: Через AtomicInteger (CAS-цикл)

    public void transferAtomic() {
        balance.updateAndGet(current -> {
            if (current >= 100) {
                return current - 50 + 5;
            }
            return current;
        });
    }
    // Способ 2: Через Synchronized (Блокировка)

    public synchronized void transferSync() {
        if (syncBalance >= 100) {
            syncBalance = syncBalance - 50 + 5;
        }
    }

    public AtomicInteger getBalance() {
        return balance;
    }

    public int getSyncBalance() {
        return syncBalance;
    }
}
