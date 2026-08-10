package org.concurrency.basics;


public class HowToRunThreads {
    public static void main(String[] args) {

        System.out.println("Main Thread Start");

        // Запуск
        new MyThread().start();
    }

    /**
     * create Runnable
     * pass Runnable into Thread
     * Thread .start()
     */
    private void runnableVariant(){

        Runnable task = () -> {
            System.out.println("Runnable started...");

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Runnable finished...");
        };

        var t = new Thread(task);

        t.start();

        System.out.println( Thread.currentThread().getName() + " run");
    }

}

class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Поток запущен через Thread");
    }
}