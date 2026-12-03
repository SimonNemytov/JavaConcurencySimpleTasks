package org.concurrency.basics;

public class TwoSums {

    public static void main(String[] args) throws InterruptedException {
        long[] partial = new long[2];

        Thread worker1 = new Thread(() -> {
            int result = 0;
            for (int i = 0; i <= 500; i++) {
                result += i;
            }
            partial[0] = result;
            System.out.println(Thread.currentThread().getName() + "\t" + result);
        }, "worker1");

        Thread worker2 = new Thread(() -> {
            int result = 0;
            for (int i = 501; i <= 1000; i++) {
                result+= i;
            }
            partial[1] = result;
            System.out.println(Thread.currentThread().getName() + "\t" + result);
        }, "worker2");


        worker1.start();
        worker2.start();

        int etalon = etalon();
        worker1.join();
        worker2.join();

        long l = partial[0] + partial[1];

        System.out.println("etalon result: " + etalon);
        System.out.println("threads: " + l);

        boolean b = (partial[0] + partial[1]) == etalon;

        System.out.println("Assert: " + b);
    }

    private static int etalon() {
        int result = 0;
        for (int i = 0; i <= 1000; i++) {
            result+= i;
        }

        return result;
    }

}
