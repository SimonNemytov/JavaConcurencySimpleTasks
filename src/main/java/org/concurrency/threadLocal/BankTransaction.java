package org.concurrency.threadLocal;

import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankTransaction {

    static ThreadLocal<UUID> transactionId = new ThreadLocal<>();

    public static void main(String[] args) {

        ExecutorService service = Executors.newFixedThreadPool(2);

        MethodChain chain1 = new MethodChain();
        MethodChain chain2 = new MethodChain();

        service.execute(chain1);
        service.execute(chain2);

        service.shutdown();

    }


    static class MethodChain implements Runnable {

        @Override
        public void run() {
            String name = Thread.currentThread().getName();

            if (transactionId.get() == null) {
                transactionId.set(UUID.randomUUID());
            }

            System.out.println(name + " passes id: " + transactionId.get() + " to method 1");

            try {
                Thread.sleep(getRandomTime());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(name + " passes id: " + transactionId.get() + " to method 1");

            try {
                Thread.sleep(getRandomTime());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(name + " passes id: " + transactionId.get() + " to method 2");

            try {
                Thread.sleep(getRandomTime());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(name + " passes id: " + transactionId.get() + " to method 3");

            try {
                Thread.sleep(getRandomTime());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(name + " passes id: " + transactionId.get() + " to method 4");

            try {
                Thread.sleep(getRandomTime());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        private int getRandomTime(){
            return (int) (Math.random() * 2000);
        }
    }
}
