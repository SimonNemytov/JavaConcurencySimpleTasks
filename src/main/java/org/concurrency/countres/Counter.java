package org.concurrency.countres;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Counter {

    public static void main(String[] args) throws InterruptedException {
        Count count = new Count();

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 100000; i++) {
            Thread thread = new Thread(count::increment);
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }


        System.out.println(count.get());

    }

    static class Count {
        AtomicInteger count = new AtomicInteger(0);

        public void increment() {
            count.incrementAndGet();
        }

        public int get() {
            return count.get();
        }
    }

}
