package org.concurrency.basics;

import java.util.ArrayList;
import java.util.List;

public class BankExample {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            Thread thread = new Thread(() -> {
                for (int j = 0; j < 100; j++) {
                    //add some pause to break counter
                    Thread.yield();
                    bank.transfer(10);
                }
            });

            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Bank result " + bank.money);
    }
}

class Bank {
    public int money = 10000;

    //delete synchronized and see that result always different
    synchronized public void transfer(int amount) {
        money = money - amount;
    }
}


