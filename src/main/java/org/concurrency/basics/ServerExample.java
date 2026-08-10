package org.concurrency.basics;

public class ServerExample {

    public static void main(String[] args) throws InterruptedException {
        Server server1 = new Server();
        server1.start();
        Thread.sleep(2000);
        server1.stopServer();
    }

}

class Server extends Thread {

    /**
     * volatile example
     */
    private volatile boolean isActive = true;

    @Override
    public void run() {
        while (isActive) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Сервер работает");
        }
    }

    public void stopServer() {
        isActive = false;
        System.out.println("Сервер остановлен");
    }
}
